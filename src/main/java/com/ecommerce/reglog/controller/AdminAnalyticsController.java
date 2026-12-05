package com.ecommerce.reglog.controller;

import com.ecommerce.reglog.dto.response.ApiResponse;
import com.ecommerce.reglog.entity.*;
import com.ecommerce.reglog.enums.OrderStatus;
import com.ecommerce.reglog.enums.PaymentMethod;
import com.ecommerce.reglog.enums.PaymentStatus;
import com.ecommerce.reglog.exception.ResourceNotFoundException;
import com.ecommerce.reglog.repository.*;
import com.ecommerce.reglog.service.AdminMetricsService;
import com.ecommerce.reglog.service.OrderNotificationService;
import com.ecommerce.reglog.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.*;

@RestController
@RequestMapping("/api/v1/admin")
@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ADMIN') or hasRole('ADMIN')")
@Tag(name = "Admin Business Analytics", description = "Endpoints for database-calculated sales, COGS, gross and net profit analytics")
public class AdminAnalyticsController {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final ProductImageRepository productImageRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final AdminExpenseRepository expenseRepository;
    private final AdminMetricsService metricsService;
    private final OrderService orderService;
    private final OrderNotificationService orderNotificationService;
    private final PaymentRepository paymentRepository;

    public AdminAnalyticsController(OrderRepository orderRepository,
                                    ProductRepository productRepository,
                                    ProductImageRepository productImageRepository,
                                    UserRepository userRepository,
                                    CategoryRepository categoryRepository,
                                    AdminExpenseRepository expenseRepository,
                                    AdminMetricsService metricsService,
                                    OrderService orderService,
                                    OrderNotificationService orderNotificationService,
                                    PaymentRepository paymentRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.productImageRepository = productImageRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.expenseRepository = expenseRepository;
        this.metricsService = metricsService;
        this.orderService = orderService;
        this.orderNotificationService = orderNotificationService;
        this.paymentRepository = paymentRepository;
    }

    @GetMapping("/analytics/overview")
    @Operation(summary = "Real-Time Sales & Profit Metrics", description = "Calculates exact database-backed revenue, COGS, gross and net profit arranged by real chronological data.")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getAnalyticsOverview(
            @RequestParam(defaultValue = "30d") String range) {

        List<PurchaseOrder> allOrders = orderRepository.findAll(Sort.by(Sort.Direction.ASC, "createdAt"));
        List<AdminExpense> allExpenses = expenseRepository.findAll();

        List<PurchaseOrder> filteredOrders = metricsService.filterOrdersByRange(allOrders, range);
        List<PurchaseOrder> prevOrders = metricsService.filterPreviousPeriodOrders(allOrders, range);

        AdminMetricsService.OrderFinancialSummary curr = metricsService.summarizeOrders(filteredOrders);
        AdminMetricsService.OrderFinancialSummary prev = metricsService.summarizeOrders(prevOrders);

        BigDecimal opEx = metricsService.sumExpensesInRange(allExpenses, range);
        BigDecimal netProfit = curr.grossProfit().subtract(opEx);

        double profitMarginPercent = curr.billedRevenue().compareTo(BigDecimal.ZERO) > 0
                ? netProfit.multiply(BigDecimal.valueOf(100)).divide(curr.billedRevenue(), 1, RoundingMode.HALF_UP).doubleValue()
                : 0.0;

        List<Map<String, Object>> trajectory = metricsService.buildChronologicalSeries(filteredOrders, allExpenses, range);

        // Real chronological sparklines extracted directly from trajectory buckets & user creation dates
        List<Number> revSpark = new ArrayList<>();
        List<Number> profitSpark = new ArrayList<>();
        List<Number> ordersSpark = new ArrayList<>();
        List<Number> aovSpark = new ArrayList<>();
        for (Map<String, Object> pt : trajectory) {
            BigDecimal r = (BigDecimal) pt.get("rev");
            BigDecimal p = (BigDecimal) pt.get("netProfit");
            int cnt = ((Number) pt.get("orders")).intValue();
            revSpark.add(r);
            profitSpark.add(p);
            ordersSpark.add(cnt);
            aovSpark.add(cnt > 0 ? r.divide(BigDecimal.valueOf(cnt), 0, RoundingMode.HALF_UP) : 0);
        }

        List<User> allUsers = userRepository.findAll(Sort.by(Sort.Direction.ASC, "createdAt"));
        List<Number> customerGrowthSpark = new ArrayList<>();
        for (int i = 0; i < allUsers.size(); i++) {
            customerGrowthSpark.add(i + 1);
        }

        Map<String, Object> sparklines = new LinkedHashMap<>();
        sparklines.put("revenue", revSpark);
        sparklines.put("profit", profitSpark);
        sparklines.put("orders", ordersSpark);
        sparklines.put("aov", aovSpark);
        sparklines.put("customers", customerGrowthSpark);

        Map<String, Object> data = new LinkedHashMap<>();
        data.put("range", metricsService.normalizeRange(range));
        data.put("totalRevenue", curr.billedRevenue());
        data.put("cogs", curr.cogs());
        data.put("grossProfit", curr.grossProfit());
        data.put("operatingExpenses", opEx);
        data.put("netProfit", netProfit);
        data.put("profitMarginPercent", profitMarginPercent);
        data.put("revenueChangePercent", metricsService.computeDeltaPercent(curr.billedRevenue(), prev.billedRevenue()));
        data.put("aovChangePercent", metricsService.computeDeltaPercent(curr.averageOrderValue(), prev.averageOrderValue()));
        data.put("totalOrders", curr.totalOrders());
        data.put("activeOrders", curr.activeOrders());
        data.put("completedOrders", curr.completedOrders());
        data.put("pendingOrders", curr.inDispatchOrders());
        data.put("cancelledOrders", curr.cancelledOrders());
        data.put("averageOrderValue", curr.averageOrderValue());
        data.put("totalProducts", productRepository.count());
        data.put("totalCategories", categoryRepository.count());
        data.put("totalCustomers", allUsers.size());
        data.put("trajectory", trajectory);
        data.put("fulfillmentBreakdown", metricsService.buildFulfillmentBreakdown(filteredOrders));
        data.put("paymentBreakdown", metricsService.buildPaymentBreakdown(filteredOrders));
        data.put("sparklines", sparklines);

        return ResponseEntity.ok(ApiResponse.success("Analytics calculated successfully", data));
    }

    @GetMapping("/analytics/sales-trend")
    @Operation(summary = "Chronological Sales & Profit Trend", description = "Returns actual database-aggregated progression of sales and profit margins.")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> getSalesTrend(
            @RequestParam(defaultValue = "30d") String range) {
        List<PurchaseOrder> allOrders = orderRepository.findAll(Sort.by(Sort.Direction.ASC, "createdAt"));
        List<AdminExpense> allExpenses = expenseRepository.findAll();
        List<PurchaseOrder> filtered = metricsService.filterOrdersByRange(allOrders, range);
        List<Map<String, Object>> trend = metricsService.buildChronologicalSeries(filtered, allExpenses, range);
        return ResponseEntity.ok(ApiResponse.success("Trend fetched", trend));
    }

    @GetMapping("/orders")
    @Operation(summary = "Admin View All Orders", description = "Returns paginated list of customer orders sorted newest-first.")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getAllOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "15") int size,
            @RequestParam(required = false) String status) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        Page<PurchaseOrder> orderPage;
        if (status != null && !status.isBlank() && !"ALL".equalsIgnoreCase(status)) {
            OrderStatus parsed = OrderStatus.valueOf(status.trim().toUpperCase(Locale.ROOT));
            orderPage = orderRepository.findByOrderStatus(parsed, pageable);
        } else {
            orderPage = orderRepository.findAll(pageable);
        }

        List<Map<String, Object>> orderList = new ArrayList<>();
        for (PurchaseOrder o : orderPage.getContent()) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("id", o.getId());
            row.put("orderNumber", o.getOrderNumber());
            row.put("customerName", o.getShippingFullName());
            row.put("customerEmail", o.getUser() != null ? o.getUser().getEmail() : null);
            row.put("shippingMobileNumber", o.getShippingMobileNumber());
            String addrSummary = String.join(", ",
                    Arrays.stream(new String[]{
                            o.getShippingApartmentSuite(),
                            o.getShippingStreetAddress(),
                            o.getShippingCity(),
                            o.getShippingState(),
                            o.getShippingPostalCode(),
                            o.getShippingCountry()
                    }).filter(s -> s != null && !s.isBlank()).toList());
            row.put("shippingAddress", addrSummary.isBlank() ? null : addrSummary);
            row.put("totalAmount", o.getTotalAmount());
            row.put("orderStatus", o.getOrderStatus().name());
            row.put("paymentMethod", o.getPaymentMethod().name());
            row.put("paymentStatus", o.getPaymentStatus().name());
            row.put("cancellationReason", o.getCancellationReason());
            row.put("refundStatus", o.getRefundStatus());
            row.put("createdAt", o.getCreatedAt());
            row.put("itemCount", o.getItems() != null ? o.getItems().size() : 0);
            orderList.add(row);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("content", orderList);
        result.put("totalElements", orderPage.getTotalElements());
        result.put("totalPages", orderPage.getTotalPages());
        result.put("page", orderPage.getNumber());

        return ResponseEntity.ok(ApiResponse.success("Orders fetched", result));
    }

    @PatchMapping("/orders/{id}/status")
    @Transactional
    @Operation(summary = "Update Order Status", description = "Admin lifecycle update (CONFIRMED, SHIPPED, DELIVERED, CANCELLED).")
    public ResponseEntity<ApiResponse<String>> updateOrderStatus(
            @PathVariable Long id,
            @RequestParam OrderStatus status) {

        PurchaseOrder order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", id));

        OrderStatus previousStatus = order.getOrderStatus();
        if (status == OrderStatus.CANCELLED) {
            if (previousStatus != OrderStatus.CANCELLED) {
                orderService.adminCancelOrder(id, "Cancelled by administrator");
            }
            return ResponseEntity.ok(ApiResponse.success("Order status updated to " + status, "SUCCESS"));
        }

        if (status == OrderStatus.DELIVERED
                && order.getPaymentMethod() == PaymentMethod.COD
                && (order.getPaymentStatus() == null || order.getPaymentStatus() == PaymentStatus.PENDING)) {
            order.setPaymentStatus(PaymentStatus.PAID);
        }
        order.setOrderStatus(status);
        order.setUpdatedAt(Instant.now());
        PurchaseOrder saved = orderRepository.save(order);
        if (status == OrderStatus.DELIVERED && saved.getPaymentMethod() == PaymentMethod.COD) {
            paymentRepository.findByOrderId(saved.getId()).ifPresent(payment -> {
                if (payment.getStatus() == null || payment.getStatus() == PaymentStatus.PENDING) {
                    payment.setStatus(PaymentStatus.SUCCESS);
                    payment.setUpdatedAt(Instant.now());
                    paymentRepository.save(payment);
                }
            });
        }

        if (previousStatus != status) {
            if (status == OrderStatus.CONFIRMED) {
                if (saved.getPaymentMethod() == PaymentMethod.COD
                        || saved.getPaymentStatus() == PaymentStatus.PAID
                        || saved.getPaymentStatus() == PaymentStatus.SUCCESS) {
                    orderNotificationService.triggerOrderConfirmation(saved);
                }
            } else if (status == OrderStatus.SHIPPED
                    || status == OrderStatus.OUT_FOR_DELIVERY
                    || status == OrderStatus.DELIVERED) {
                orderNotificationService.triggerOrderStatusUpdate(saved, status);
            }
        }

        return ResponseEntity.ok(ApiResponse.success("Order status updated to " + status, "SUCCESS"));
    }

    @DeleteMapping("/orders/{id}")
    @Operation(summary = "Admin Delete Order", description = "Permanently deletes an order and restores inventory if order was active.")
    public ResponseEntity<ApiResponse<Void>> deleteAdminOrder(@PathVariable Long id) {
        PurchaseOrder order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", id));

        if (order.getOrderStatus() != OrderStatus.CANCELLED && order.getOrderStatus() != OrderStatus.RETURNED) {
            if (order.getItems() != null) {
                for (OrderItem item : order.getItems()) {
                    if (item.getProduct() != null) {
                        Product p = item.getProduct();
                        p.setAvailableStock(p.getAvailableStock() + item.getQuantity());
                        productRepository.save(p);
                    }
                }
            }
        }

        orderRepository.delete(order);
        return ResponseEntity.ok(ApiResponse.success("Order deleted successfully", null));
    }

    @GetMapping("/products")
    @Operation(summary = "Admin Inventory Table", description = "View inventory stock levels, cost price, and selling margin.")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getAdminProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "500") int size) {

        Page<Product> productPage = productRepository.findAll(
                PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt", "id"))
        );

        Map<Long, List<String>> imagesByProduct = new HashMap<>();
        List<ProductImage> allImages = productImageRepository.findAll(Sort.by(Sort.Direction.ASC, "displayOrder", "id"));
        for (ProductImage img : allImages) {
            if (img.getProduct() != null && img.getImageUrl() != null) {
                imagesByProduct.computeIfAbsent(img.getProduct().getId(), k -> new ArrayList<>()).add(img.getImageUrl());
            }
        }

        List<Map<String, Object>> list = new ArrayList<>();
        for (Product p : productPage.getContent()) {
            Map<String, Object> m = new LinkedHashMap<>();
            List<String> imgs = imagesByProduct.getOrDefault(p.getId(), Collections.emptyList());
            m.put("id", p.getId());
            m.put("name", p.getName());
            m.put("brand", p.getBrand());
            m.put("description", p.getDescription());
            m.put("category", p.getCategory() != null ? p.getCategory().getName() : "Unassigned");
            m.put("categoryId", p.getCategory() != null ? p.getCategory().getId() : null);
            m.put("gender", p.getGender() != null ? p.getGender().name() : null);
            m.put("originalPrice", p.getOriginalPrice());
            m.put("sellingPrice", p.getSellingPrice());
            m.put("imageUrl", imgs.isEmpty() ? null : imgs.get(0));
            m.put("images", imgs);
            BigDecimal effectiveCost = p.getCostPrice() != null && p.getCostPrice().compareTo(BigDecimal.ZERO) > 0
                    ? p.getCostPrice()
                    : null;
            m.put("costPrice", effectiveCost);
            BigDecimal margin = (p.getSellingPrice() != null && effectiveCost != null
                    && p.getSellingPrice().compareTo(BigDecimal.ZERO) > 0)
                    ? p.getSellingPrice().subtract(effectiveCost).multiply(BigDecimal.valueOf(100))
                            .divide(p.getSellingPrice(), 1, RoundingMode.HALF_UP)
                    : BigDecimal.ZERO;
            m.put("marginPercent", margin);
            int stock = p.getAvailableStock() != null ? p.getAvailableStock() : 0;
            m.put("availableStock", stock);
            m.put("isActive", p.getIsActive());
            m.put("isFeatured", p.getIsFeatured());
            m.put("status", stock > 5 ? "IN_STOCK" : (stock > 0 ? "LOW_STOCK" : "OUT_OF_STOCK"));
            list.add(m);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("content", list);
        result.put("totalElements", productPage.getTotalElements());
        result.put("totalPages", productPage.getTotalPages());

        return ResponseEntity.ok(ApiResponse.success("Products fetched", result));
    }

    @PatchMapping("/products/{id}/stock")
    @Operation(summary = "Update Product Stock", description = "Quick adjustment of available inventory quantity.")
    public ResponseEntity<ApiResponse<String>> updateProductStock(
            @PathVariable Long id,
            @RequestParam Integer stock) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));

        product.setAvailableStock(stock);
        productRepository.save(product);

        return ResponseEntity.ok(ApiResponse.success("Stock updated", "SUCCESS"));
    }
}
