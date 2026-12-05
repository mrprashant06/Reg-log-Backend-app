package com.ecommerce.reglog.service;

import com.ecommerce.reglog.entity.PurchaseOrder;
import com.ecommerce.reglog.entity.User;
import com.ecommerce.reglog.enums.NotificationType;

import java.util.Collections;
import java.util.Map;

public interface WhatsAppNotificationService {

    NotificationDeliveryResult sendOrderNotificationWhatsApp(PurchaseOrder order, User customer, NotificationType type);

    default void sendOtpWhatsApp(String rawPhone, String recipientName, String otpCode, String purpose, int expiryMinutes) {
        throw new IllegalStateException("WhatsApp OTP service is not configured.");
    }

    default Map<String, Object> getChannelDiagnostics() {
        return Collections.emptyMap();
    }
}
