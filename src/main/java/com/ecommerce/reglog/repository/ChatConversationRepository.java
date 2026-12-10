package com.ecommerce.reglog.repository;

import com.ecommerce.reglog.entity.ChatConversation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ChatConversationRepository extends JpaRepository<ChatConversation, Long> {
    Optional<ChatConversation> findFirstByUserIdOrderByUpdatedAtDesc(Long userId);
    Optional<ChatConversation> findFirstByGuestSessionIdAndUserIdIsNullOrderByUpdatedAtDesc(String guestSessionId);
}
