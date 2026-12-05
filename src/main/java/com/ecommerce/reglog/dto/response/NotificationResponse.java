package com.ecommerce.reglog.dto.response;

import com.ecommerce.reglog.entity.Notification;
import java.time.Instant;

/**
 * Audit-safe notification record DTO returned to authorized administrators (never exposes secrets).
 */
public class NotificationResponse {

    private Long id;
    private Long orderId;
    private String orderNumber;
    private Long customerId;
    private String customerName;
    private String eventKey;
    private String notificationType;
    private String channel;
    private String recipient;
    private String subject;
    private String messagePreview;
    private String messageStatus;
    private String providerMessageId;
    private String errorMessage;
    private Integer retryCount;
    private Integer maxRetries;
    private Instant nextRetryAt;
    private Instant createdAt;
    private Instant sentAt;

    public NotificationResponse() {}

    public static NotificationResponse fromEntity(Notification n) {
        NotificationResponse res = new NotificationResponse();
        res.setId(n.getId());
        if (n.getOrder() != null) {
            res.setOrderId(n.getOrder().getId());
            res.setOrderNumber(n.getOrder().getOrderNumber());
        }
        if (n.getCustomer() != null) {
            res.setCustomerId(n.getCustomer().getId());
            res.setCustomerName(n.getCustomer().getFullName());
        }
        res.setEventKey(n.getEventKey());
        res.setNotificationType(n.getNotificationType() != null ? n.getNotificationType().name() : null);
        res.setChannel(n.getChannel() != null ? n.getChannel().name() : null);
        res.setRecipient(n.getRecipient());
        res.setSubject(n.getSubject());
        res.setMessagePreview(n.getMessagePreview());
        res.setMessageStatus(n.getMessageStatus() != null ? n.getMessageStatus().name() : "PENDING");
        res.setProviderMessageId(n.getProviderMessageId());
        res.setErrorMessage(n.getErrorMessage());
        res.setRetryCount(n.getRetryCount());
        res.setMaxRetries(n.getMaxRetries());
        res.setNextRetryAt(n.getNextRetryAt());
        res.setCreatedAt(n.getCreatedAt());
        res.setSentAt(n.getSentAt());
        return res;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public String getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String orderNumber) { this.orderNumber = orderNumber; }

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getEventKey() { return eventKey; }
    public void setEventKey(String eventKey) { this.eventKey = eventKey; }

    public String getNotificationType() { return notificationType; }
    public void setNotificationType(String notificationType) { this.notificationType = notificationType; }

    public String getChannel() { return channel; }
    public void setChannel(String channel) { this.channel = channel; }

    public String getRecipient() { return recipient; }
    public void setRecipient(String recipient) { this.recipient = recipient; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getMessagePreview() { return messagePreview; }
    public void setMessagePreview(String messagePreview) { this.messagePreview = messagePreview; }

    public String getMessageStatus() { return messageStatus; }
    public void setMessageStatus(String messageStatus) { this.messageStatus = messageStatus; }

    public String getProviderMessageId() { return providerMessageId; }
    public void setProviderMessageId(String providerMessageId) { this.providerMessageId = providerMessageId; }

    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }

    public Integer getRetryCount() { return retryCount; }
    public void setRetryCount(Integer retryCount) { this.retryCount = retryCount; }

    public Integer getMaxRetries() { return maxRetries; }
    public void setMaxRetries(Integer maxRetries) { this.maxRetries = maxRetries; }

    public Instant getNextRetryAt() { return nextRetryAt; }
    public void setNextRetryAt(Instant nextRetryAt) { this.nextRetryAt = nextRetryAt; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

    public Instant getSentAt() { return sentAt; }
    public void setSentAt(Instant sentAt) { this.sentAt = sentAt; }
}
