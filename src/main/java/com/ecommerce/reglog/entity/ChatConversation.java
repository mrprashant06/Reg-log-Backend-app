package com.ecommerce.reglog.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "chat_conversations", indexes = {
    @Index(name = "idx_chat_conv_user", columnList = "user_id"),
    @Index(name = "idx_chat_conv_guest", columnList = "guest_session_id")
})
public class ChatConversation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "guest_session_id", length = 80)
    private String guestSessionId;

    @Column(name = "last_product_ids", length = 255)
    private String lastProductIds;

    @Column(name = "last_gender", length = 20)
    private String lastGender;

    @Column(name = "last_query_term", length = 150)
    private String lastQueryTerm;

    @Column(name = "last_color", length = 50)
    private String lastColor;

    @Column(name = "last_size", length = 30)
    private String lastSize;

    @Column(name = "last_max_price", precision = 12, scale = 2)
    private BigDecimal lastMaxPrice;

    @Column(name = "pending_action_type", length = 40)
    private String pendingActionType;

    @Column(name = "pending_action_payload", length = 600)
    private String pendingActionPayload;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt = Instant.now();

    public ChatConversation() {}

    @PrePersist
    @PreUpdate
    protected void touch() {
        this.updatedAt = Instant.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getGuestSessionId() { return guestSessionId; }
    public void setGuestSessionId(String guestSessionId) { this.guestSessionId = guestSessionId; }

    public String getLastProductIds() { return lastProductIds; }
    public void setLastProductIds(String lastProductIds) { this.lastProductIds = lastProductIds; }

    public String getLastGender() { return lastGender; }
    public void setLastGender(String lastGender) { this.lastGender = lastGender; }

    public String getLastQueryTerm() { return lastQueryTerm; }
    public void setLastQueryTerm(String lastQueryTerm) { this.lastQueryTerm = lastQueryTerm; }

    public String getLastColor() { return lastColor; }
    public void setLastColor(String lastColor) { this.lastColor = lastColor; }

    public String getLastSize() { return lastSize; }
    public void setLastSize(String lastSize) { this.lastSize = lastSize; }

    public BigDecimal getLastMaxPrice() { return lastMaxPrice; }
    public void setLastMaxPrice(BigDecimal lastMaxPrice) { this.lastMaxPrice = lastMaxPrice; }

    public String getPendingActionType() { return pendingActionType; }
    public void setPendingActionType(String pendingActionType) { this.pendingActionType = pendingActionType; }

    public String getPendingActionPayload() { return pendingActionPayload; }
    public void setPendingActionPayload(String pendingActionPayload) { this.pendingActionPayload = pendingActionPayload; }

    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}
