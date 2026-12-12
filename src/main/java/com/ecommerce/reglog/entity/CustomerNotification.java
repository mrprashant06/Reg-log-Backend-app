package com.ecommerce.reglog.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.Instant;

/**
 * Customer-facing notification feed supporting read/unread tracking across order,
 * payment, refund, security, and promotional updates.
 */
@Entity
@Table(name = "customer_notifications", indexes = {
    @Index(name = "idx_cust_notif_user", columnList = "user_id"),
    @Index(name = "idx_cust_notif_read", columnList = "is_read"),
    @Index(name = "idx_cust_notif_category", columnList = "category"),
    @Index(name = "idx_cust_notif_ref", columnList = "reference_key")
})
public class CustomerNotification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore
    private User user;

    @Column(nullable = false, length = 50)
    private String category;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    @Column(length = 24)
    private String channel = "IN_APP";

    @Column(name = "reference_key", length = 140)
    private String referenceKey;

    @Column(name = "reference_order_number", length = 64)
    private String referenceOrderNumber;

    @Column(name = "action_url", length = 160)
    private String actionUrl;

    @Column(name = "is_read", nullable = false)
    private Boolean isRead = false;

    @Column(name = "read_at")
    private Instant readAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    public CustomerNotification() {}

    @PrePersist
    protected void onCreate() {
        if (this.createdAt == null) this.createdAt = Instant.now();
        if (this.isRead == null) this.isRead = false;
        if (this.channel == null) this.channel = "IN_APP";
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getChannel() { return channel; }
    public void setChannel(String channel) { this.channel = channel; }

    public String getReferenceKey() { return referenceKey; }
    public void setReferenceKey(String referenceKey) { this.referenceKey = referenceKey; }

    public String getReferenceOrderNumber() { return referenceOrderNumber; }
    public void setReferenceOrderNumber(String referenceOrderNumber) { this.referenceOrderNumber = referenceOrderNumber; }

    public String getActionUrl() { return actionUrl; }
    public void setActionUrl(String actionUrl) { this.actionUrl = actionUrl; }

    public Boolean getIsRead() { return Boolean.TRUE.equals(isRead); }
    public void setIsRead(Boolean isRead) { this.isRead = Boolean.TRUE.equals(isRead); }

    public Instant getReadAt() { return readAt; }
    public void setReadAt(Instant readAt) { this.readAt = readAt; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
