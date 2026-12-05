package com.ecommerce.reglog.event;

/**
 * Domain event published inside order/payment transactions and dispatched after DB commit.
 */
public record NotificationDispatchEvent(Long notificationId) {}
