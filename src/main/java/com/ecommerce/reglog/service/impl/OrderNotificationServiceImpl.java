package com.ecommerce.reglog.service.impl;

import com.ecommerce.reglog.entity.PurchaseOrder;
import com.ecommerce.reglog.entity.User;
import com.ecommerce.reglog.enums.NotificationChannel;
import com.ecommerce.reglog.enums.NotificationType;
import com.ecommerce.reglog.enums.OrderStatus;
import com.ecommerce.reglog.enums.PaymentMethod;
import com.ecommerce.reglog.enums.PaymentStatus;
import com.ecommerce.reglog.event.NotificationDispatchEvent;
import com.ecommerce.reglog.service.NotificationService;
import com.ecommerce.reglog.service.OrderNotificationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

/**
 * Coordinates order lifecycle triggers (confirmation & cancellation) using transactional outbox records,
 * post-commit async execution, and scheduled retry recovery across restarts.
 */
@Service
public class OrderNotificationServiceImpl implements OrderNotificationService {

    private static final Logger logger = LoggerFactory.getLogger(OrderNotificationServiceImpl.class);

    private final NotificationOutboxWriter outboxWriter;
    private final NotificationService notificationService;
    private final CustomerNotificationService customerNotificationService;
    private final ApplicationEventPublisher eventPublisher;

    @Value("${notification.whatsapp.default-country-code:91}")
    private String defaultCountryCode;

    public OrderNotificationServiceImpl(
            NotificationOutboxWriter outboxWriter,
            NotificationService notificationService,
            ApplicationEventPublisher eventPublisher) {
        this(outboxWriter, notificationService, null, eventPublisher);
    }

    @org.springframework.beans.factory.annotation.Autowired
    public OrderNotificationServiceImpl(
            NotificationOutboxWriter outboxWriter,
            NotificationService notificationService,
            CustomerNotificationService customerNotificationService,
            ApplicationEventPublisher eventPublisher) {
        this.outboxWriter = outboxWriter;
        this.notificationService = notificationService;
        this.customerNotificationService = customerNotificationService;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public void triggerOrderConfirmation(PurchaseOrder order) {
        if (order == null || order.getId() == null || order.getUser() == null) return;
        if (order.getOrderStatus() == OrderStatus.CANCELLED) return;

        // Online PayU orders must only trigger confirmation after verified PAID/SUCCESS payment
        if (order.getPaymentMethod() != PaymentMethod.COD
                && order.getPaymentStatus() != PaymentStatus.PAID
                && order.getPaymentStatus() != PaymentStatus.SUCCESS) {
            logger.debug("Skipping confirmation notification for unpaid online Order #{}", order.getOrderNumber());
            return;
        }

        enqueuePair(order, NotificationType.ORDER_CONFIRMATION,
                "Your Order Has Been Confirmed – Order #" + order.getOrderNumber(),
                "WhatsApp: Order Confirmed #" + order.getOrderNumber());
    }

    @Override
    public void triggerOrderStatusUpdate(PurchaseOrder order, OrderStatus targetStatus) {
        if (order == null || order.getId() == null || order.getUser() == null || targetStatus == null) return;
        if (order.getOrderStatus() != targetStatus) {
            logger.debug("Skipping {} notification: Order #{} status is {}", targetStatus, order.getOrderNumber(), order.getOrderStatus());
            return;
        }

        String orderNum = order.getOrderNumber() != null ? order.getOrderNumber() : String.valueOf(order.getId());
        switch (targetStatus) {
            case SHIPPED -> enqueuePair(order, NotificationType.ORDER_SHIPPED,
                    "Your Order #" + orderNum + " Has Been Shipped",
                    "WhatsApp: Order Shipped #" + orderNum);
            case OUT_FOR_DELIVERY -> enqueuePair(order, NotificationType.ORDER_OUT_FOR_DELIVERY,
                    "Your Order #" + orderNum + " Is Out for Delivery",
                    "WhatsApp: Out for Delivery #" + orderNum);
            case DELIVERED -> enqueuePair(order, NotificationType.ORDER_DELIVERED,
                    "Your Order #" + orderNum + " Has Been Delivered",
                    "WhatsApp: Order Delivered #" + orderNum);
            case CONFIRMED -> triggerOrderConfirmation(order);
            case CANCELLED -> triggerOrderCancellation(order);
            default -> logger.debug("No automatic notification mapped for Order #{} status {}", orderNum, targetStatus);
        }
    }

    @Override
    public void triggerOrderCancellation(PurchaseOrder order) {
        if (order == null || order.getId() == null || order.getUser() == null) return;
        if (order.getOrderStatus() != OrderStatus.CANCELLED) {
            logger.debug("Skipping cancellation notification: Order #{} status is {}", order.getOrderNumber(), order.getOrderStatus());
            return;
        }

        enqueuePair(order, NotificationType.ORDER_CANCELLATION,
                "Your Order #" + order.getOrderNumber() + " Has Been Cancelled",
                "WhatsApp: Order Cancelled #" + order.getOrderNumber());
    }

    private void enqueuePair(PurchaseOrder order, NotificationType type, String emailSubject, String waSubject) {
        User customer = order.getUser();
        String orderNo = order.getOrderNumber() != null ? order.getOrderNumber() : String.valueOf(order.getId());
        String category = switch (type) {
            case ORDER_SHIPPED -> CustomerNotificationService.CAT_ORDER_SHIPPED;
            case ORDER_OUT_FOR_DELIVERY -> CustomerNotificationService.CAT_OUT_FOR_DELIVERY;
            case ORDER_DELIVERED -> CustomerNotificationService.CAT_ORDER_DELIVERED;
            case ORDER_CANCELLATION -> CustomerNotificationService.CAT_ORDER_CANCELLATION;
            default -> CustomerNotificationService.CAT_ORDER_CONFIRMATION;
        };
        if (customerNotificationService != null) {
            customerNotificationService.recordNotification(
                    customer,
                    category,
                    emailSubject,
                    "Order #" + orderNo + " update: " + emailSubject,
                    "IN_APP",
                    "LIVE_" + type.name() + "_" + order.getId(),
                    orderNo,
                    "/orders/" + order.getId()
            );
        }

        String emailRecipient = OrderNotificationFormatter.resolveRecipientEmail(order, customer);
        outboxWriter.createIdempotentRecord(order, customer, type, NotificationChannel.EMAIL, emailRecipient, emailSubject)
                .ifPresent(n -> eventPublisher.publishEvent(new NotificationDispatchEvent(n.getId())));

        String rawPhone = OrderNotificationFormatter.resolveRawMobile(order, customer);
        String digits = OrderNotificationFormatter.normalizeWhatsAppDigits(rawPhone, defaultCountryCode);
        String waRecipient = digits != null ? "+" + digits : (rawPhone != null && !rawPhone.isBlank() ? rawPhone : "MISSING_PHONE");
        outboxWriter.createIdempotentRecord(order, customer, type, NotificationChannel.WHATSAPP, waRecipient, waSubject)
                .ifPresent(n -> eventPublisher.publishEvent(new NotificationDispatchEvent(n.getId())));
    }

    @Async("notificationTaskExecutor")
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, fallbackExecution = true)
    public void onNotificationDispatch(NotificationDispatchEvent event) {
        if (event == null || event.notificationId() == null) return;
        try {
            notificationService.dispatchNotification(event.notificationId());
        } catch (Exception ex) {
            logger.error("Async dispatch failed for notification #{}: {}", event.notificationId(), ex.getMessage());
        }
    }

    @Scheduled(fixedDelayString = "${notification.retry.poll-interval-ms:30000}")
    public void runOutboxRecoverySweep() {
        notificationService.processDueNotifications();
    }
}
