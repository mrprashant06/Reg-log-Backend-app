package com.ecommerce.reglog.service.impl;

import com.ecommerce.reglog.dto.response.NotificationResponse;
import com.ecommerce.reglog.dto.response.PageResponse;
import com.ecommerce.reglog.entity.Notification;
import com.ecommerce.reglog.entity.PurchaseOrder;
import com.ecommerce.reglog.entity.User;
import com.ecommerce.reglog.enums.NotificationChannel;
import com.ecommerce.reglog.enums.NotificationStatus;
import com.ecommerce.reglog.enums.NotificationType;
import com.ecommerce.reglog.exception.BadRequestException;
import com.ecommerce.reglog.exception.ResourceNotFoundException;
import com.ecommerce.reglog.repository.NotificationRepository;
import com.ecommerce.reglog.repository.OrderRepository;
import com.ecommerce.reglog.repository.spec.NotificationSpecification;
import com.ecommerce.reglog.service.EmailNotificationService;
import com.ecommerce.reglog.service.NotificationDeliveryResult;
import com.ecommerce.reglog.service.NotificationService;
import com.ecommerce.reglog.service.WhatsAppNotificationService;
import org.hibernate.Hibernate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Orchestrates notification dispatch, backoff retry tracking, duplicate prevention, and admin audit queries.
 */
@Service
public class NotificationServiceImpl implements NotificationService {

    private static final Logger logger = LoggerFactory.getLogger(NotificationServiceImpl.class);

    private final NotificationRepository notificationRepository;
    private final OrderRepository orderRepository;
    private final EmailNotificationService emailNotificationService;
    private final WhatsAppNotificationService whatsAppNotificationService;

    @Value("${notification.retry.initial-delay-seconds:15}")
    private long initialRetryDelaySeconds;

    public NotificationServiceImpl(
            NotificationRepository notificationRepository,
            OrderRepository orderRepository,
            EmailNotificationService emailNotificationService,
            WhatsAppNotificationService whatsAppNotificationService) {
        this.notificationRepository = notificationRepository;
        this.orderRepository = orderRepository;
        this.emailNotificationService = emailNotificationService;
        this.whatsAppNotificationService = whatsAppNotificationService;
    }

    @Override
    @Transactional
    public NotificationResponse dispatchNotification(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new ResourceNotFoundException("Notification", "id", notificationId));

        // Strict idempotency check: never re-send a notification already delivered
        if (notification.getMessageStatus() == NotificationStatus.SENT) {
            logger.debug("Skipping dispatch for notification #{}: already SENT", notificationId);
            return NotificationResponse.fromEntity(notification);
        }

        PurchaseOrder order = orderRepository.findById(notification.getOrder().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", notification.getOrder().getId()));
        Hibernate.initialize(order.getItems());
        Hibernate.initialize(order.getPayment());
        User customer = order.getUser();
        Hibernate.initialize(customer);

        NotificationDeliveryResult result = (notification.getChannel() == NotificationChannel.EMAIL)
                ? emailNotificationService.sendOrderNotificationEmail(order, customer, notification.getNotificationType())
                : whatsAppNotificationService.sendOrderNotificationWhatsApp(order, customer, notification.getNotificationType());

        Instant now = Instant.now();
        notification.setSubject(result.subject());
        notification.setMessagePreview(result.previewText());
        notification.setUpdatedAt(now);

        if (result.success()) {
            notification.setMessageStatus(NotificationStatus.SENT);
            notification.setProviderMessageId(result.providerMessageId());
            notification.setErrorMessage(null);
            notification.setNextRetryAt(null);
            notification.setSentAt(now);
        } else {
            int nextAttempt = (notification.getRetryCount() != null ? notification.getRetryCount() : 0) + 1;
            notification.setRetryCount(nextAttempt);
            notification.setMessageStatus(NotificationStatus.FAILED);
            notification.setErrorMessage(result.errorMessage());

            int maxRetries = notification.getMaxRetries() != null ? notification.getMaxRetries() : 3;
            if (result.retryable() && nextAttempt < maxRetries) {
                long backoffSeconds = initialRetryDelaySeconds * (1L << Math.min(4, nextAttempt - 1));
                notification.setNextRetryAt(now.plusSeconds(backoffSeconds));
            } else {
                notification.setNextRetryAt(null);
            }
        }

        Notification saved = notificationRepository.save(notification);
        return NotificationResponse.fromEntity(saved);
    }

    @Override
    @Transactional
    public void processDueNotifications() {
        List<Notification> due = notificationRepository.findDueForDispatch(Instant.now());
        if (due.isEmpty()) return;

        logger.debug("Persistent notification outbox sweeping {} due records", due.size());
        for (Notification n : due) {
            try {
                dispatchNotification(n.getId());
            } catch (Exception ex) {
                logger.error("Unexpected error dispatching notification #{}: {}", n.getId(), ex.getMessage());
            }
        }
    }

    @Override
    @Transactional
    public NotificationResponse retryNotification(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new ResourceNotFoundException("Notification", "id", notificationId));

        if (notification.getMessageStatus() == NotificationStatus.SENT) {
            throw new BadRequestException("Notification #" + notificationId + " has already been delivered successfully and cannot be resent.");
        }

        // Grant one additional attempt if max retries were previously exhausted
        int currentRetries = notification.getRetryCount() != null ? notification.getRetryCount() : 0;
        int currentMax = notification.getMaxRetries() != null ? notification.getMaxRetries() : 3;
        if (currentRetries >= currentMax) {
            notification.setMaxRetries(currentRetries + 1);
        }
        notification.setMessageStatus(NotificationStatus.PENDING);
        notification.setNextRetryAt(null);
        notificationRepository.saveAndFlush(notification);

        return dispatchNotification(notificationId);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<NotificationResponse> getNotificationHistory(
            NotificationType type,
            NotificationChannel channel,
            NotificationStatus status,
            String query,
            int page,
            int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        Specification<Notification> spec = NotificationSpecification.filter(type, channel, status, query);
        Page<Notification> result = notificationRepository.findAll(spec, pageable);

        List<NotificationResponse> items = result.getContent().stream()
                .map(NotificationResponse::fromEntity)
                .collect(Collectors.toList());

        return new PageResponse<>(
                items,
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages(),
                result.isLast()
        );
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Object> getNotificationSummary() {
        Map<String, Object> summary = new LinkedHashMap<>();
        summary.put("totalCount", notificationRepository.count());
        summary.put("sentCount", notificationRepository.countByMessageStatus(NotificationStatus.SENT));
        summary.put("failedCount", notificationRepository.countByMessageStatus(NotificationStatus.FAILED));
        summary.put("pendingCount", notificationRepository.countByMessageStatus(NotificationStatus.PENDING));
        return summary;
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Object> getChannelConfigStatus() {
        Map<String, Object> status = new LinkedHashMap<>();
        status.put("email", emailNotificationService.getChannelDiagnostics());
        status.put("whatsapp", whatsAppNotificationService.getChannelDiagnostics());
        return status;
    }

    @Override
    @Transactional
    public Map<String, Object> retryAllFailedNotifications() {
        List<Notification> failedList = notificationRepository.findByMessageStatusOrderByCreatedAtDesc(NotificationStatus.FAILED);
        int sentCount = 0;
        int failedCount = 0;
        for (Notification n : failedList) {
            try {
                NotificationResponse res = retryNotification(n.getId());
                if ("SENT".equalsIgnoreCase(res.getMessageStatus())) {
                    sentCount++;
                } else {
                    failedCount++;
                }
            } catch (Exception ex) {
                failedCount++;
                logger.warn("Bulk retry skipped/failed for notification #{}: {}", n.getId(), ex.getMessage());
            }
        }
        Map<String, Object> summary = new LinkedHashMap<>();
        summary.put("totalAttempted", failedList.size());
        summary.put("sentCount", sentCount);
        summary.put("failedCount", failedCount);
        return summary;
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getOrderNotifications(Long orderId) {
        return notificationRepository.findByOrderIdOrderByCreatedAtDesc(orderId).stream()
                .map(NotificationResponse::fromEntity)
                .collect(Collectors.toList());
    }
}
