package com.ecommerce.reglog.controller;

import com.ecommerce.reglog.dto.request.OrderCancelRequest;
import com.ecommerce.reglog.dto.request.OrderFilterRequest;
import com.ecommerce.reglog.dto.request.OrderReturnRequest;
import com.ecommerce.reglog.dto.response.ApiResponse;
import com.ecommerce.reglog.dto.response.OrderResponse;
import com.ecommerce.reglog.dto.response.PageResponse;
import com.ecommerce.reglog.enums.OrderStatus;
import com.ecommerce.reglog.enums.PaymentMethod;
import com.ecommerce.reglog.security.UserPrincipal;
import com.ecommerce.reglog.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
@Tag(name = "Order History & Tracking", description = "Endpoints for user order management, status tracking, cancellations, and returns")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    @Operation(summary = "Get User Orders", description = "Retrieves user orders with flexible search, status filtering, date range, and sorting.")
    public ResponseEntity<ApiResponse<PageResponse<OrderResponse>>> getUserOrders(
            @AuthenticationPrincipal UserPrincipal principal,
            @RequestParam(required = false) String query,
            @RequestParam(required = false) OrderStatus status,
            @RequestParam(required = false) java.util.List<OrderStatus> statuses,
            @RequestParam(required = false) PaymentMethod paymentMethod,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            @RequestParam(defaultValue = "newest") String sortBy,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        OrderFilterRequest req = new OrderFilterRequest();
        req.setQuery(query);
        req.setOrderStatus(status);
        req.setOrderStatuses(statuses);
        req.setPaymentMethod(paymentMethod);
        req.setStartDate(startDate);
        req.setEndDate(endDate);
        req.setSortBy(sortBy);
        req.setPage(page);
        req.setSize(size);

        Page<OrderResponse> result = orderService.getUserOrders(principal.getId(), req);
        PageResponse<OrderResponse> pageResponse = new PageResponse<>(
                result.getContent(),
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages(),
                result.isLast()
        );

        return ResponseEntity.ok(ApiResponse.success("Orders retrieved", pageResponse));
    }

    @GetMapping("/{orderId}")
    @Operation(summary = "Get Order Details by ID")
    public ResponseEntity<ApiResponse<OrderResponse>> getOrderById(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable Long orderId) {
        OrderResponse order = orderService.getOrderById(principal.getId(), orderId);
        return ResponseEntity.ok(ApiResponse.success("Order details retrieved", order));
    }

    @GetMapping("/number/{orderNumber}")
    @Operation(summary = "Get Order Details by Order Number")
    public ResponseEntity<ApiResponse<OrderResponse>> getOrderByOrderNumber(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable String orderNumber) {
        OrderResponse order = orderService.getOrderByOrderNumber(principal.getId(), orderNumber);
        return ResponseEntity.ok(ApiResponse.success("Order details retrieved", order));
    }

    @PutMapping("/{orderId}/cancel")
    @Operation(summary = "Cancel Eligible Order", description = "Cancels order if not yet shipped and restores inventory.")
    public ResponseEntity<ApiResponse<OrderResponse>> cancelOrder(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable Long orderId,
            @RequestBody(required = false) OrderCancelRequest request) {
        OrderCancelRequest cancelReq = (request != null) ? request : new OrderCancelRequest("Customer requested cancellation");
        OrderResponse order = orderService.cancelOrder(principal.getId(), orderId, cancelReq);
        return ResponseEntity.ok(ApiResponse.success("Order cancelled successfully", order));
    }

    @PostMapping("/{orderId}/return")
    @Operation(summary = "Request Return for Delivered Order")
    public ResponseEntity<ApiResponse<OrderResponse>> requestReturn(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable Long orderId,
            @RequestBody(required = false) OrderReturnRequest request) {
        OrderReturnRequest returnReq = (request != null) ? request : new OrderReturnRequest();
        OrderResponse order = orderService.requestReturn(principal.getId(), orderId, returnReq);
        return ResponseEntity.ok(ApiResponse.success("Return request submitted successfully", order));
    }

    @PostMapping("/{orderId}/exchange")
    @Operation(summary = "Request Exchange for Delivered Order")
    public ResponseEntity<ApiResponse<OrderResponse>> requestExchange(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable Long orderId,
            @RequestBody(required = false) OrderReturnRequest request) {
        OrderReturnRequest exchangeReq = (request != null) ? request : new OrderReturnRequest();
        OrderResponse order = orderService.requestExchange(principal.getId(), orderId, exchangeReq);
        return ResponseEntity.ok(ApiResponse.success("Exchange request submitted successfully", order));
    }

    @GetMapping("/{orderId}/invoice")
    @Operation(summary = "Download Order Invoice", description = "Returns a formatted HTML invoice document for an owned order.")
    public ResponseEntity<String> downloadInvoice(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable Long orderId) {
        OrderResponse order = orderService.getOrderById(principal.getId(), orderId);
        String html = orderService.generateInvoiceHtml(principal.getId(), orderId);
        String safeFileName = "VASTRA-Invoice-" + (order.getOrderNumber() != null ? order.getOrderNumber() : orderId) + ".html";
        return ResponseEntity.ok()
                .header(org.springframework.http.HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + safeFileName + "\"")
                .contentType(org.springframework.http.MediaType.TEXT_HTML)
                .body(html);
    }

    @DeleteMapping("/{orderId}")
    @Operation(summary = "Delete Order (Disabled for Customers)", description = "Customers cannot permanently delete order history or alter placed quantities; use cancel instead.")
    public ResponseEntity<ApiResponse<Void>> deleteOrder(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable Long orderId) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(ApiResponse.error("Customers cannot delete orders. Please use the Cancel Order option instead."));
    }

    @DeleteMapping("/{orderId}/items/{itemId}")
    @Operation(summary = "Remove Order Item (Disabled for Customers)", description = "Customers cannot delete items or alter placed order quantities; use cancel instead.")
    public ResponseEntity<ApiResponse<OrderResponse>> deleteOrderItem(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable Long orderId,
            @PathVariable Long itemId) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(ApiResponse.error("Customers cannot modify order items or quantities. Please use the Cancel Order option instead."));
    }
}
