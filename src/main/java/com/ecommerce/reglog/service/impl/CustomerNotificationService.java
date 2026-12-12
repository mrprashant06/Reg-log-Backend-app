package com.ecommerce.reglog.service.impl;

import com.ecommerce.reglog.entity.AdminPromotion;
import com.ecommerce.reglog.entity.CustomerNotification;
import com.ecommerce.reglog.entity.PurchaseOrder;
import com.ecommerce.reglog.entity.User;
import com.ecommerce.reglog.enums.OrderStatus;
import com.ecommerce.reglog.enums.PaymentMethod;
import com.ecommerce.reglog.enums.PaymentStatus;
import com.ecommerce.reglog.exception.ResourceNotFoundException;
import com.ecommerce.reglog.repository.AdminPromotionRepository;
import com.ecommerce.reglog.repository.CustomerNotificationRepository;
import com.ecommerce.reglog.repository.OrderRepository;
import com.ecommerce.reglog.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.Instant;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages customer-facing notifications across all store categories:
 * ORDER_CONFIRMATION, PAYMENT_CONFIRMATION, ORDER_SHIPPED, OUT_FOR_DELIVERY,
 * ORDER_DELIVERED, ORDER_CANCELLATION, REFUND_UPDATE, PROMOTIONAL_OFFER, ACCOUNT_SECURITY.
 */
@Service
public class CustomerNotificationService {

    public static final String CAT_ORDER_CONFIRMATION = "ORDER_CONFIRMATION";
    public static final String CAT_PAYMENT_CONFIRMATION = "PAYMENT_CONFIRMATION";
    public static final String CAT_ORDER_SHIPPED = "ORDER_SHIPPED";
    public static final String CAT_OUT_FOR_DELIVERY = "OUT_FOR_DELIVERY";
    public static final String CAT_ORDER_DELIVERED = "ORDER_DELIVERED";
    public static final String CAT_ORDER_CANCELLATION = "ORDER_CANCELLATION";
    public static final String CAT_REFUND_UPDATE = "REFUND_UPDATE";
    public static final String CAT_PROMOTIONAL_OFFER = "PROMOTIONAL_OFFER";
    public static final String CAT_ACCOUNT_SECURITY = "ACCOUNT_SECURITY";

    private final CustomerNotificationRepository notificationRepository;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final AdminPromotionRepository promotionRepository;

    public CustomerNotificationService(CustomerNotificationRepository notificationRepository,
                                       UserRepository userRepository,
                                       OrderRepository orderRepository,
                                       AdminPromotionRepository promotionRepository) {
        this.notificationRepository = notificationRepository;
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
        this.promotionRepository = promotionRepository;
    }

    @Transactional
    public void recordNotification(User user,
                                   String category,
                                   String title,
                                   String message,
                                   String channel,
                                   String referenceKey,
                                   String orderNumber,
                                   String actionUrl) {
        if (user == null || user.getId() == null) return;
        if (StringUtils.hasText(referenceKey)
                && notificationRepository.existsByUserIdAndReferenceKey(user.getId(), referenceKey)) {
            return;
        }
        CustomerNotification item = new CustomerNotification();
        item.setUser(user);
        item.setCategory(category);
        item.setTitle(title);
        item.setMessage(message);
        item.setChannel(StringUtils.hasText(channel) ? channel : "IN_APP");
        item.setReferenceKey(referenceKey);
        item.setReferenceOrderNumber(orderNumber);
        item.setActionUrl(actionUrl);
        item.setIsRead(false);
        item.setCreatedAt(Instant.now());
        notificationRepository.save(item);
    }

    @Transactional
    public void syncCustomerNotifications(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        List<PurchaseOrder> orders = orderRepository.findByUserIdOrderByCreatedAtDesc(userId);
        for (PurchaseOrder order : orders) {
            String orderNo = order.getOrderNumber();
            String orderRoute = "/orders/" + order.getId();

            if (order.getOrderStatus() != OrderStatus.CANCELLED) {
                recordNotification(
                        user,
                        CAT_ORDER_CONFIRMATION,
                        "Order Placed — " + orderNo,
                        "Your VASTRA order " + orderNo + " (Total ₹" + order.getTotalAmount() + ") is recorded.",
                        "EMAIL",
                        "ORD_CONF_" + order.getId(),
                        orderNo,
                        orderRoute
                );
            }

            if (order.getPaymentMethod() != PaymentMethod.COD
                    && (order.getPaymentStatus() == PaymentStatus.PAID || order.getPaymentStatus() == PaymentStatus.SUCCESS)) {
                recordNotification(
                        user,
                        CAT_PAYMENT_CONFIRMATION,
                        "Payment Confirmed — " + orderNo,
                        "PayU payment of ₹" + order.getTotalAmount() + " succeeded for order " + orderNo + ".",
                        "IN_APP",
                        "PAY_CONF_" + order.getId(),
                        orderNo,
                        orderRoute
                );
            }

            if (order.getOrderStatus() == OrderStatus.SHIPPED) {
                recordNotification(
                        user,
                        CAT_ORDER_SHIPPED,
                        "Order Shipped — " + orderNo,
                        "Your garments for " + orderNo + " have left the VASTRA Atelier and are on the way.",
                        "WHATSAPP",
                        "ORD_SHIP_" + order.getId(),
                        orderNo,
                        orderRoute
                );
            } else if (order.getOrderStatus() == OrderStatus.OUT_FOR_DELIVERY) {
                recordNotification(
                        user,
                        CAT_OUT_FOR_DELIVERY,
                        "Out for Delivery — " + orderNo,
                        "Our courier partner is arriving today with order " + orderNo + ".",
                        "WHATSAPP",
                        "ORD_OFD_" + order.getId(),
                        orderNo,
                        orderRoute
                );
            } else if (order.getOrderStatus() == OrderStatus.DELIVERED) {
                recordNotification(
                        user,
                        CAT_ORDER_DELIVERED,
                        "Order Delivered — " + orderNo,
                        "Order " + orderNo + " was delivered. You can download your invoice or review purchased garments.",
                        "EMAIL",
                        "ORD_DELIV_" + order.getId(),
                        orderNo,
                        orderRoute
                );
            } else if (order.getOrderStatus() == OrderStatus.CANCELLED) {
                recordNotification(
                        user,
                        CAT_ORDER_CANCELLATION,
                        "Order Cancelled — " + orderNo,
                        "Order " + orderNo + " has been cancelled."
                                + (StringUtils.hasText(order.getCancellationReason()) ? " Reason: " + order.getCancellationReason() : ""),
                        "EMAIL",
                        "ORD_CANC_" + order.getId(),
                        orderNo,
                        orderRoute
                );
            }

            if (StringUtils.hasText(order.getRefundStatus())
                    && !"NONE".equalsIgnoreCase(order.getRefundStatus())
                    && !"NOT_APPLICABLE".equalsIgnoreCase(order.getRefundStatus())) {
                recordNotification(
                        user,
                        CAT_REFUND_UPDATE,
                        "Refund Update (" + order.getRefundStatus() + ") — " + orderNo,
                        "Refund status for order " + orderNo + " is currently " + order.getRefundStatus()
                                + (order.getRefundAmount() != null ? " (₹" + order.getRefundAmount() + ")." : "."),
                        "IN_APP",
                        "ORD_REFUND_" + order.getId() + "_" + order.getRefundStatus(),
                        orderNo,
                        orderRoute
                );
            }
        }

        // Active Promotional Offers if promotional preferences allow
        if (Boolean.TRUE.equals(user.getWhatsappMarketingOptIn()) || Boolean.TRUE.equals(user.getMarketingEmailOptIn())) {
            LocalDate today = LocalDate.now();
            List<AdminPromotion> activePromos = promotionRepository.findAllByOrderByCreatedAtDesc().stream()
                    .filter(p -> Boolean.TRUE.equals(p.getIsActive()))
                    .filter(p -> p.getExpiresAt() == null || !p.getExpiresAt().isBefore(today))
                    .limit(2)
                    .toList();
            for (AdminPromotion promo : activePromos) {
                String valueText = "PERCENT".equalsIgnoreCase(promo.getDiscountType())
                        ? promo.getDiscountValue() + "% off"
                        : "₹" + promo.getDiscountValue() + " off";
                recordNotification(
                        user,
                        CAT_PROMOTIONAL_OFFER,
                        "Atelier Offer: " + promo.getCode() + " (" + valueText + ")",
                        "Enjoy " + valueText + " on qualifying orders above ₹" + promo.getMinOrder() + ". Copy code from Saved Coupons.",
                        "IN_APP",
                        "PROMO_" + promo.getId(),
                        null,
                        "/account/coupons"
                );
            }
        }

        // Security welcome baseline so brand new accounts still have an informative security notice
        recordNotification(
                user,
                CAT_ACCOUNT_SECURITY,
                "Account Security Protection Enabled",
                "Your VASTRA Atelier account is protected with JWT session tracking and OTP contact verification.",
                "IN_APP",
                "SEC_INIT_" + user.getId(),
                null,
                "/account/security"
        );
    }

    @Transactional
    public Map<String, Object> getNotificationsFeed(Long userId, String category) {
        syncCustomerNotifications(userId);
        List<CustomerNotification> items = (StringUtils.hasText(category) && !"ALL".equalsIgnoreCase(category))
                ? notificationRepository.findByUserIdAndCategoryOrderByCreatedAtDesc(userId, category.trim().toUpperCase())
                : notificationRepository.findByUserIdOrderByCreatedAtDesc(userId);
        long unreadCount = notificationRepository.countByUserIdAndIsReadFalse(userId);

        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("notifications", items);
        payload.put("unreadCount", unreadCount);
        return payload;
    }

    @Transactional
    public CustomerNotification markAsRead(Long userId, Long notificationId) {
        CustomerNotification item = notificationRepository.findByIdAndUserId(notificationId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Notification", "id", notificationId));
        if (!Boolean.TRUE.equals(item.getIsRead())) {
            item.setIsRead(true);
            item.setReadAt(Instant.now());
            item = notificationRepository.save(item);
        }
        return item;
    }

    @Transactional
    public long markAllAsRead(Long userId) {
        notificationRepository.markAllAsReadByUserId(userId, Instant.now());
        return notificationRepository.countByUserIdAndIsReadFalse(userId);
    }
}
