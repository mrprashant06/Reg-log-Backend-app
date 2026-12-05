package com.ecommerce.reglog.service;

import com.ecommerce.reglog.dto.request.PayuVerifyRequest;
import com.ecommerce.reglog.dto.response.OrderResponse;
import com.ecommerce.reglog.dto.response.PaymentStatusResponse;
import com.ecommerce.reglog.dto.response.PayuInitiateResponse;

import java.util.Map;

public interface PaymentService {

    PayuInitiateResponse initiatePayuPayment(Long userId, Long orderId);

    OrderResponse verifyPayuPayment(Long userId, PayuVerifyRequest request);

    String processPayuCallback(Map<String, String> callbackParams);

    OrderResponse processCodPayment(Long userId, Long orderId);

    void handlePayuWebhook(Map<String, String> webhookPayload);

    PaymentStatusResponse getPaymentStatusByOrderId(Long userId, Long orderId);

    PaymentStatusResponse getPaymentStatusById(Long userId, Long paymentId);
}
