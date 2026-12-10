package com.ecommerce.reglog.repository;

import com.ecommerce.reglog.entity.ChatMessageLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChatMessageLogRepository extends JpaRepository<ChatMessageLog, Long> {
    List<ChatMessageLog> findTop20ByConversationIdOrderByIdDesc(Long conversationId);
    void deleteByConversationId(Long conversationId);
}
