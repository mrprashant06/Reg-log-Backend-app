package com.ecommerce.reglog.repository;

import com.ecommerce.reglog.entity.CustomerNotification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerNotificationRepository extends JpaRepository<CustomerNotification, Long> {

    List<CustomerNotification> findByUserIdOrderByCreatedAtDesc(Long userId);

    List<CustomerNotification> findByUserIdAndCategoryOrderByCreatedAtDesc(Long userId, String category);

    Optional<CustomerNotification> findByIdAndUserId(Long id, Long userId);

    boolean existsByUserIdAndReferenceKey(Long userId, String referenceKey);

    long countByUserIdAndIsReadFalse(Long userId);

    @Modifying
    @Query("UPDATE CustomerNotification n SET n.isRead = true, n.readAt = :readAt WHERE n.user.id = :userId AND n.isRead = false")
    int markAllAsReadByUserId(@Param("userId") Long userId, @Param("readAt") Instant readAt);
}
