package com.ecommerce.reglog.service.impl;

import com.ecommerce.reglog.entity.Notification;
import com.ecommerce.reglog.entity.PurchaseOrder;
import com.ecommerce.reglog.entity.User;
import com.ecommerce.reglog.enums.NotificationChannel;
import com.ecommerce.reglog.enums.NotificationStatus;
import com.ecommerce.reglog.enums.NotificationType;
import com.ecommerce.reglog.repository.NotificationRepository;
import jakarta.persistence.EntityManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.Optional;

/**
 * Persists idempotent notification outbox records inside the caller's transaction
 * using INSERT IGNORE so uncommitted newly-created orders satisfy foreign keys atomically
 * and concurrent webhook/callback races never duplicate or fail the transaction.
 */
@Component
public class NotificationOutboxWriter {

    private static final Logger logger = LoggerFactory.getLogger(NotificationOutboxWriter.class);

    private final NotificationRepository notificationRepository;
    private final EntityManager entityManager;

    @Value("${notification.retry.max-attempts:3}")
    private int defaultMaxRetries;

    public NotificationOutboxWriter(NotificationRepository notificationRepository, EntityManager entityManager) {
        this.notificationRepository = notificationRepository;
        this.entityManager = entityManager;
    }

    @Transactional(propagation = Propagation.REQUIRED)
    public Optional<Notification> createIdempotentRecord(
            PurchaseOrder order,
            User customer,
            NotificationType type,
            NotificationChannel channel,
            String recipient,
            String subject) {

        String eventKey = buildEventKey(type, order.getId(), channel);
        if (notificationRepository.existsByEventKey(eventKey)) {
            logger.debug("Skipping duplicate notification outbox insert for eventKey={}", eventKey);
            return Optional.empty();
        }

        entityManager.flush();
        Instant now = Instant.now();
        int maxRetries = defaultMaxRetries > 0 ? defaultMaxRetries : 3;
        String safeRecipient = (recipient != null && !recipient.isBlank()) ? recipient.trim() : "UNAVAILABLE";
        String safeSubject = (subject != null && subject.length() > 255) ? subject.substring(0, 255) : subject;

        int inserted = entityManager.createNativeQuery("""
                INSERT IGNORE INTO notifications
                    (order_id, customer_id, event_key, notification_type, channel, recipient,
                     subject, message_status, retry_count, max_retries, created_at, updated_at)
                VALUES
                    (:orderId, :customerId, :eventKey, :type, :channel, :recipient,
                     :subject, :status, 0, :maxRetries, :createdAt, :updatedAt)
                """)
                .setParameter("orderId", order.getId())
                .setParameter("customerId", customer.getId())
                .setParameter("eventKey", eventKey)
                .setParameter("type", type.name())
                .setParameter("channel", channel.name())
                .setParameter("recipient", safeRecipient)
                .setParameter("subject", safeSubject)
                .setParameter("status", NotificationStatus.PENDING.name())
                .setParameter("maxRetries", maxRetries)
                .setParameter("createdAt", Timestamp.from(now))
                .setParameter("updatedAt", Timestamp.from(now))
                .executeUpdate();

        if (inserted <= 0) {
            logger.debug("Concurrent notification insert ignored for eventKey={}", eventKey);
            return Optional.empty();
        }

        return notificationRepository.findByEventKey(eventKey);
    }

    public static String buildEventKey(NotificationType type, Long orderId, NotificationChannel channel) {
        String prefix = switch (type) {
            case ORDER_CANCELLATION -> "ORDER_CANCELLED";
            case ORDER_CONFIRMATION -> "ORDER_CONFIRMED";
            case ORDER_SHIPPED -> "ORDER_SHIPPED";
            case ORDER_OUT_FOR_DELIVERY -> "ORDER_OUT_FOR_DELIVERY";
            case ORDER_DELIVERED -> "ORDER_DELIVERED";
        };
        return prefix + ":" + orderId + ":" + channel.name();
    }
}
