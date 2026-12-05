package com.ecommerce.reglog.service;

import com.ecommerce.reglog.entity.PurchaseOrder;
import com.ecommerce.reglog.entity.User;
import com.ecommerce.reglog.enums.NotificationType;

import java.util.Collections;
import java.util.Map;

public interface EmailNotificationService {

    NotificationDeliveryResult sendOrderNotificationEmail(PurchaseOrder order, User customer, NotificationType type);

    default Map<String, Object> getChannelDiagnostics() {
        return Collections.emptyMap();
    }
}
