package com.ecommerce.reglog.service;

/**
 * Normalized outcome returned by outbound email or WhatsApp channel adapters.
 */
public record NotificationDeliveryResult(
        boolean success,
        String providerMessageId,
        String errorMessage,
        String subject,
        String previewText,
        boolean retryable
) {
    public static NotificationDeliveryResult sent(String providerMessageId, String subject, String previewText) {
        return new NotificationDeliveryResult(true, providerMessageId, null, subject, previewText, false);
    }

    public static NotificationDeliveryResult failed(String errorMessage, String subject, String previewText, boolean retryable) {
        return new NotificationDeliveryResult(false, null, errorMessage, subject, previewText, retryable);
    }
}
