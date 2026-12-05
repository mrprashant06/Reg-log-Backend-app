package com.ecommerce.reglog;

import com.ecommerce.reglog.entity.AdminExpense;
import com.ecommerce.reglog.entity.OrderItem;
import com.ecommerce.reglog.entity.Product;
import com.ecommerce.reglog.entity.PurchaseOrder;
import com.ecommerce.reglog.enums.OrderStatus;
import com.ecommerce.reglog.enums.PaymentMethod;
import com.ecommerce.reglog.enums.PaymentStatus;
import com.ecommerce.reglog.service.AdminMetricsService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class AdminMetricsServiceTest {

    private final AdminMetricsService service = new AdminMetricsService();

    @Test
    @DisplayName("Empty database returns zero metrics and null period delta (never dummy baseline values)")
    void emptyDatabaseReturnsZeroMetrics() {
        AdminMetricsService.OrderFinancialSummary sum = service.summarizeOrders(Collections.emptyList());

        assertEquals(BigDecimal.ZERO, sum.billedRevenue());
        assertEquals(BigDecimal.ZERO, sum.cogs());
        assertEquals(BigDecimal.ZERO, sum.grossProfit());
        assertEquals(BigDecimal.ZERO, sum.averageOrderValue());
        assertEquals(0.0, sum.grossMarginPercent());
        assertEquals(0, sum.totalOrders());
        assertEquals(0, sum.activeOrders());
        assertNull(service.computeDeltaPercent(new BigDecimal("5000"), BigDecimal.ZERO));
    }

    @Test
    @DisplayName("Real order revenue excludes cancelled orders and computes positive margin without double-counting MRP discounts")
    void realOrderSummaryAndChronologicalBuckets() {
        ZoneId ist = AdminMetricsService.STORE_ZONE;
        LocalDate today = service.todayIst();
        Instant day1 = today.minusDays(2).atTime(11, 0).atZone(ist).toInstant();
        Instant day2 = today.minusDays(1).atTime(15, 30).atZone(ist).toInstant();

        Product p = new Product();
        p.setId(10L);
        p.setName("Linen Trousers");
        p.setCostPrice(new BigDecimal("1100.00"));

        PurchaseOrder delivered = new PurchaseOrder();
        delivered.setId(1L);
        delivered.setOrderStatus(OrderStatus.DELIVERED);
        delivered.setPaymentMethod(PaymentMethod.PAYU);
        delivered.setPaymentStatus(PaymentStatus.PAID);
        delivered.setTotalAmount(new BigDecimal("2499.00"));
        delivered.setDiscountAmount(new BigDecimal("1500.00"));
        delivered.setCreatedAt(day1);
        delivered.setItems(List.of(new OrderItem(delivered, p, "Linen Trousers", "VASTRA", null, "M", "Sand", new BigDecimal("2499.00"), 1)));

        PurchaseOrder placed = new PurchaseOrder();
        placed.setId(2L);
        placed.setOrderStatus(OrderStatus.ORDER_PLACED);
        placed.setPaymentMethod(PaymentMethod.COD);
        placed.setPaymentStatus(PaymentStatus.PENDING);
        placed.setTotalAmount(new BigDecimal("1999.00"));
        placed.setDiscountAmount(new BigDecimal("1000.00"));
        placed.setCreatedAt(day2);
        OrderItem itemWithoutCost = new OrderItem(placed, p, "Silk Top", "VASTRA", null, "S", "Ivory", new BigDecimal("1999.00"), 1);
        itemWithoutCost.setUnitCostPrice(new BigDecimal("1000.00"));
        placed.setItems(List.of(itemWithoutCost));

        PurchaseOrder cancelled = new PurchaseOrder();
        cancelled.setId(3L);
        cancelled.setOrderStatus(OrderStatus.CANCELLED);
        cancelled.setPaymentMethod(PaymentMethod.PAYU);
        cancelled.setPaymentStatus(PaymentStatus.PENDING);
        cancelled.setTotalAmount(new BigDecimal("9999.00"));
        cancelled.setCreatedAt(day2);

        List<PurchaseOrder> orders = List.of(delivered, placed, cancelled);
        AdminMetricsService.OrderFinancialSummary sum = service.summarizeOrders(orders);

        assertEquals(new BigDecimal("4498.00"), sum.billedRevenue());
        assertEquals(new BigDecimal("2100.00"), sum.cogs());
        assertEquals(new BigDecimal("2398.00"), sum.grossProfit());
        assertEquals(3, sum.totalOrders());
        assertEquals(2, sum.activeOrders());
        assertEquals(1, sum.completedOrders());
        assertEquals(1, sum.inDispatchOrders());
        assertEquals(1, sum.cancelledOrders());
        assertEquals(2, sum.unitsSold());

        List<Map<String, Object>> series = service.buildChronologicalSeries(orders, Collections.emptyList(), "7d");
        assertEquals(7, series.size());
        assertEquals(new BigDecimal("2499.00"), series.get(4).get("rev"));
        assertEquals(new BigDecimal("1999.00"), series.get(5).get("rev"));
        assertEquals(new BigDecimal("0.00"), series.get(6).get("rev"));

        List<Map<String, Object>> payments = service.buildPaymentBreakdown(orders);
        assertEquals(2, payments.size());
    }
}
