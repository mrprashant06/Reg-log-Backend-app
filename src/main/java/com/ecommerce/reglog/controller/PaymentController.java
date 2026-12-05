package com.ecommerce.reglog.controller;

import com.ecommerce.reglog.dto.request.PayuVerifyRequest;
import com.ecommerce.reglog.dto.response.ApiResponse;
import com.ecommerce.reglog.dto.response.OrderResponse;
import com.ecommerce.reglog.dto.response.PaymentStatusResponse;
import com.ecommerce.reglog.dto.response.PayuInitiateResponse;
import com.ecommerce.reglog.security.UserPrincipal;
import com.ecommerce.reglog.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.net.URI;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*")
@Tag(name = "Payment Processing", description = "Endpoints for PayU Payment Gateway and Cash on Delivery (COD)")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/payu/initiate")
    @Operation(summary = "Initiate PayU Payment", description = "Prepares PayU transaction parameters and SHA-512 hash for hosted checkout submission.")
    public ResponseEntity<ApiResponse<PayuInitiateResponse>> initiatePayuPayment(
            @AuthenticationPrincipal UserPrincipal principal,
            @RequestParam Long orderId) {
        PayuInitiateResponse response = paymentService.initiatePayuPayment(principal.getId(), orderId);
        return ResponseEntity.ok(ApiResponse.success("PayU payment transaction initiated", response));
    }

    @PostMapping("/payu/verify")
    @Operation(summary = "Verify PayU Payment", description = "Direct verification of PayU transaction status and hash.")
    public ResponseEntity<ApiResponse<OrderResponse>> verifyPayuPayment(
            @AuthenticationPrincipal UserPrincipal principal,
            @Valid @RequestBody PayuVerifyRequest request) {
        OrderResponse order = paymentService.verifyPayuPayment(principal.getId(), request);
        return ResponseEntity.ok(ApiResponse.success("Payment verified successfully", order));
    }

    @RequestMapping(value = "/payu/response", method = {RequestMethod.POST, RequestMethod.GET})
    @Operation(summary = "PayU Browser Callback Response Handler", description = "Receives browser HTTP POST/GET return from PayU (surl/furl), verifies hash, and redirects customer to React frontend.")
    public ResponseEntity<Void> handlePayuCallback(
            @RequestParam Map<String, String> formParams,
            HttpServletResponse servletResponse) throws IOException {
        String redirectUrl = paymentService.processPayuCallback(formParams);
        return ResponseEntity.status(HttpStatus.SEE_OTHER).location(URI.create(redirectUrl)).build();
    }

    @PostMapping("/cod")
    @Operation(summary = "Process Cash on Delivery Payment", description = "Confirms order placement with Cash on Delivery.")
    public ResponseEntity<ApiResponse<OrderResponse>> processCodPayment(
            @AuthenticationPrincipal UserPrincipal principal,
            @RequestParam Long orderId) {
        OrderResponse order = paymentService.processCodPayment(principal.getId(), orderId);
        return ResponseEntity.ok(ApiResponse.success("Cash on Delivery confirmed", order));
    }

    @PostMapping("/payu/webhook")
    @Operation(summary = "PayU Asynchronous Webhook Notification", description = "Server-to-server webhook endpoint for PayU payment status synchronization.")
    public ResponseEntity<ApiResponse<String>> handlePayuWebhook(@RequestBody Map<String, String> payload) {
        paymentService.handlePayuWebhook(payload);
        return ResponseEntity.ok(ApiResponse.success("PayU webhook processed successfully", "SUCCESS"));
    }

    @GetMapping("/order/{orderId}/status")
    @Operation(summary = "Get Payment Status by Order ID")
    public ResponseEntity<ApiResponse<PaymentStatusResponse>> getPaymentStatusByOrderId(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable Long orderId) {
        PaymentStatusResponse status = paymentService.getPaymentStatusByOrderId(principal.getId(), orderId);
        return ResponseEntity.ok(ApiResponse.success("Payment status fetched", status));
    }

    @GetMapping("/{paymentId}/status")
    @Operation(summary = "Get Payment Status by Payment ID")
    public ResponseEntity<ApiResponse<PaymentStatusResponse>> getPaymentStatusById(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable Long paymentId) {
        PaymentStatusResponse status = paymentService.getPaymentStatusById(principal.getId(), paymentId);
        return ResponseEntity.ok(ApiResponse.success("Payment status fetched", status));
    }
}
