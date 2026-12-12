package com.ecommerce.reglog.repository;

import com.ecommerce.reglog.entity.UserSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserSessionRepository extends JpaRepository<UserSession, Long> {

    List<UserSession> findByUserIdOrderByLastActiveAtDesc(Long userId);

    Optional<UserSession> findBySessionId(String sessionId);

    Optional<UserSession> findByIdAndUserId(Long id, Long userId);

    boolean existsBySessionIdAndActiveTrue(String sessionId);

    @Modifying
    @Query("UPDATE UserSession s SET s.active = false, s.revokedAt = :now WHERE s.user.id = :userId AND s.active = true AND (:keepSid IS NULL OR s.sessionId <> :keepSid)")
    int deactivateOtherSessions(@Param("userId") Long userId, @Param("keepSid") String keepSid, @Param("now") Instant now);
}
