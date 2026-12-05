package com.ecommerce.reglog.repository;

import com.ecommerce.reglog.entity.Notification;
import com.ecommerce.reglog.enums.NotificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface NotificationRepository extends JpaRepository<Notification, Long>, JpaSpecificationExecutor<Notification> {

    boolean existsByEventKey(String eventKey);

    Optional<Notification> findByEventKey(String eventKey);

    List<Notification> findByOrderIdOrderByCreatedAtDesc(Long orderId);

    List<Notification> findByMessageStatusOrderByCreatedAtDesc(NotificationStatus status);

    long countByMessageStatus(NotificationStatus status);

    @Query("""
        SELECT n FROM Notification n
        WHERE n.messageStatus = com.ecommerce.reglog.enums.NotificationStatus.PENDING
           OR (n.messageStatus = com.ecommerce.reglog.enums.NotificationStatus.FAILED
               AND n.retryCount < n.maxRetries
               AND (n.nextRetryAt IS NULL OR n.nextRetryAt <= :now))
        ORDER BY n.createdAt ASC
        """)
    List<Notification> findDueForDispatch(@Param("now") Instant now);
}
