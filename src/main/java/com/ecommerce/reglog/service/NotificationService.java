package com.ecommerce.reglog.service;

import com.ecommerce.reglog.dto.response.NotificationResponse;
import com.ecommerce.reglog.dto.response.PageResponse;
import com.ecommerce.reglog.enums.NotificationChannel;
import com.ecommerce.reglog.enums.NotificationStatus;
import com.ecommerce.reglog.enums.NotificationType;

import java.util.List;
import java.util.Map;

public interface NotificationService {

    NotificationResponse dispatchNotification(Long notificationId);

    void processDueNotifications();

    NotificationResponse retryNotification(Long notificationId);

    PageResponse<NotificationResponse> getNotificationHistory(
            NotificationType type,
            NotificationChannel channel,
            NotificationStatus status,
            String query,
            int page,
            int size);

    Map<String, Object> getNotificationSummary();

    Map<String, Object> getChannelConfigStatus();

    Map<String, Object> retryAllFailedNotifications();

    List<NotificationResponse> getOrderNotifications(Long orderId);
}
