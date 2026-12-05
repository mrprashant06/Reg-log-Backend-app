package com.ecommerce.reglog.service;

import com.ecommerce.reglog.entity.PurchaseOrder;
import com.ecommerce.reglog.enums.OrderStatus;

public interface OrderNotificationService {

    void triggerOrderConfirmation(PurchaseOrder order);

    void triggerOrderStatusUpdate(PurchaseOrder order, OrderStatus targetStatus);

    void triggerOrderCancellation(PurchaseOrder order);
}
