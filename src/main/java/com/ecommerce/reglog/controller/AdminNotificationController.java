package com.ecommerce.reglog.controller;

import com.ecommerce.reglog.dto.response.ApiResponse;
import com.ecommerce.reglog.dto.response.NotificationResponse;
import com.ecommerce.reglog.dto.response.OrderResponse;
import com.ecommerce.reglog.dto.response.PageResponse;
import com.ecommerce.reglog.entity.PurchaseOrder;
import com.ecommerce.reglog.enums.NotificationChannel;
import com.ecommerce.reglog.enums.NotificationStatus;
import com.ecommerce.reglog.enums.NotificationType;
import com.ecommerce.reglog.enums.PaymentStatus;
import com.ecommerce.reglog.exception.BadRequestException;
import com.ecommerce.reglog.exception.ResourceNotFoundException;
import com.ecommerce.reglog.repository.OrderRepository;
import com.ecommerce.reglog.service.NotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Administrator notification audit history and manual retry controller (ROLE_ADMIN only).
 */
@RestController
@RequestMapping("/api/v1/admin/notifications")
@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ADMIN') or hasRole('ADMIN')")
@CrossOrigin(origins = "*")
@Tag(name = "Admin Notification History", description = "Audit log, filter, summary, and safe idempotent retry for Email & WhatsApp order notifications")
public class AdminNotificationController {

    private final NotificationService notificationService;
    private final OrderRepository orderRepository;

    public AdminNotificationController(NotificationService notificationService, OrderRepository orderRepository) {
        this.notificationService = notificationService;
        this.orderRepository = orderRepository;
    }

    @GetMapping
    @Operation(summary = "List Notification History", description = "Filterable paginated audit log of order confirmation & cancellation notifications.")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getNotifications(
            @RequestParam(required = false) NotificationType type,
            @RequestParam(required = false) NotificationChannel channel,
            @RequestParam(required = false) NotificationStatus status,
            @RequestParam(required = false) String query,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        PageResponse<NotificationResponse> history =
                notificationService.getNotificationHistory(type, channel, status, query, page, size);
        Map<String, Object> summary = notificationService.getNotificationSummary();

        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("content", history.getContent());
        payload.put("page", history.getPageNumber());
        payload.put("size", history.getPageSize());
        payload.put("totalElements", history.getTotalElements());
        payload.put("totalPages", history.getTotalPages());
        payload.put("last", history.isLast());
        payload.put("summary", summary);
        payload.put("channelConfig", notificationService.getChannelConfigStatus());

        return ResponseEntity.ok(ApiResponse.success("Notification history retrieved", payload));
    }

    @GetMapping("/config-status")
    @Operation(summary = "Notification Channel Config Diagnostics", description = "Reports live Email SMTP and Meta WhatsApp Cloud API readiness without exposing credentials.")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getChannelConfigStatus() {
        return ResponseEntity.ok(ApiResponse.success(
                "Notification channel diagnostics retrieved",
                notificationService.getChannelConfigStatus()
        ));
    }

    @PostMapping("/retry-failed")
    @Operation(summary = "Retry All Failed Notifications", description = "Safely retries all currently FAILED notifications without duplicating already SENT records.")
    public ResponseEntity<ApiResponse<Map<String, Object>>> retryAllFailed() {
        Map<String, Object> result = notificationService.retryAllFailedNotifications();
        return ResponseEntity.ok(ApiResponse.success("Bulk retry executed", result));
    }

    @GetMapping("/order/{orderId}")
    @Operation(summary = "Get Order Notification Audit Trail")
    public ResponseEntity<ApiResponse<List<NotificationResponse>>> getNotificationsByOrder(@PathVariable Long orderId) {
        return ResponseEntity.ok(ApiResponse.success(
                "Order notifications retrieved",
                notificationService.getOrderNotifications(orderId)
        ));
    }

    @PostMapping("/{id}/retry")
    @Operation(summary = "Retry Failed Notification", description = "Retries a FAILED or PENDING notification safely without resending already SENT deliveries.")
    public ResponseEntity<ApiResponse<NotificationResponse>> retryNotification(@PathVariable Long id) {
        NotificationResponse result = notificationService.retryNotification(id);
        return ResponseEntity.ok(ApiResponse.success("Retry processed (" + result.getMessageStatus() + ")", result));
    }

    @PatchMapping("/orders/{orderId}/refund-status")
    @Transactional
    @Operation(summary = "Update Order Refund Status", description = "Updates verified refund status (NONE, INITIATED, PENDING, COMPLETED) for cancelled prepaid orders.")
    public ResponseEntity<ApiResponse<OrderResponse>> updateRefundStatus(
            @PathVariable Long orderId,
            @RequestParam String refundStatus,
            @RequestParam(required = false) BigDecimal refundAmount) {

        PurchaseOrder order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));

        String normalized = refundStatus != null ? refundStatus.trim().toUpperCase() : "";
        if (!List.of("NONE", "NOT_APPLICABLE", "INITIATED", "PENDING", "COMPLETED").contains(normalized)) {
            throw new BadRequestException("Unsupported refund status: " + refundStatus);
        }

        order.setRefundStatus(normalized);
        if (refundAmount != null) {
            order.setRefundAmount(refundAmount);
        } else if (List.of("INITIATED", "PENDING", "COMPLETED").contains(normalized) && order.getRefundAmount() == null) {
            order.setRefundAmount(order.getTotalAmount());
        }
        if ("COMPLETED".equals(normalized)) {
            order.setPaymentStatus(PaymentStatus.REFUNDED);
        }
        order.setUpdatedAt(Instant.now());
        PurchaseOrder saved = orderRepository.save(order);
        return ResponseEntity.ok(ApiResponse.success("Refund status updated to " + normalized, OrderResponse.fromEntity(saved)));
    }
}
