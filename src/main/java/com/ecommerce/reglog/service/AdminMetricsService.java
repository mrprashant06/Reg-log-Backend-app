package com.ecommerce.reglog.service;

import com.ecommerce.reglog.entity.*;
import com.ecommerce.reglog.enums.OrderStatus;
import com.ecommerce.reglog.enums.PaymentMethod;
import com.ecommerce.reglog.enums.PaymentStatus;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Shared real-time database metrics calculator used across Admin Dashboard,
 * Sales Analytics, P&L Statements, Payment Settlements, Inventory, and BI Reports.
 */
@Service
public class AdminMetricsService {

    public static final ZoneId STORE_ZONE = ZoneId.of("Asia/Kolkata");
    private static final DateTimeFormatter DAY_FMT = DateTimeFormatter.ofPattern("dd MMM", Locale.ENGLISH);
    private static final DateTimeFormatter MONTH_FMT = DateTimeFormatter.ofPattern("MMM yyyy", Locale.ENGLISH);

    public record OrderFinancialSummary(
            BigDecimal billedRevenue,
            BigDecimal catalogSavings,
            BigDecimal cogs,
            BigDecimal grossProfit,
            BigDecimal averageOrderValue,
            double grossMarginPercent,
            long totalOrders,
            long activeOrders,
            long completedOrders,
            long inDispatchOrders,
            long cancelledOrders,
            long unitsSold
    ) {}

    public LocalDate todayIst() {
        return LocalDate.now(STORE_ZONE);
    }

    public LocalDate toIstDate(Instant instant) {
        return instant != null ? instant.atZone(STORE_ZONE).toLocalDate() : todayIst();
    }

    public List<PurchaseOrder> filterOrdersByRange(List<PurchaseOrder> allOrders, String range) {
        String r = normalizeRange(range);
        if ("all".equals(r)) return new ArrayList<>(allOrders);

        LocalDate today = todayIst();
        List<PurchaseOrder> out = new ArrayList<>();
        for (PurchaseOrder o : allOrders) {
            if (o.getCreatedAt() == null) continue;
            LocalDate d = toIstDate(o.getCreatedAt());
            boolean match = switch (r) {
                case "today" -> d.equals(today);
                case "7d" -> !d.isBefore(today.minusDays(6)) && !d.isAfter(today);
                case "30d" -> !d.isBefore(today.minusDays(29)) && !d.isAfter(today);
                case "this_month" -> YearMonth.from(d).equals(YearMonth.from(today));
                case "ytd", "this_year" -> d.getYear() == today.getYear();
                default -> true;
            };
            if (match) out.add(o);
        }
        return out;
    }

    public List<PurchaseOrder> filterPreviousPeriodOrders(List<PurchaseOrder> allOrders, String range) {
        String r = normalizeRange(range);
        if ("all".equals(r)) return Collections.emptyList();

        LocalDate today = todayIst();
        YearMonth prevMonth = YearMonth.from(today).minusMonths(1);
        int prevYear = today.getYear() - 1;

        List<PurchaseOrder> out = new ArrayList<>();
        for (PurchaseOrder o : allOrders) {
            if (o.getCreatedAt() == null) continue;
            LocalDate d = toIstDate(o.getCreatedAt());
            boolean match = switch (r) {
                case "today" -> d.equals(today.minusDays(1));
                case "7d" -> !d.isBefore(today.minusDays(13)) && !d.isAfter(today.minusDays(7));
                case "30d" -> !d.isBefore(today.minusDays(59)) && !d.isAfter(today.minusDays(30));
                case "this_month" -> YearMonth.from(d).equals(prevMonth);
                case "ytd", "this_year" -> d.getYear() == prevYear;
                default -> false;
            };
            if (match) out.add(o);
        }
        return out;
    }

    public Double computeDeltaPercent(BigDecimal current, BigDecimal previous) {
        if (previous == null || previous.compareTo(BigDecimal.ZERO) <= 0) {
            return null;
        }
        return current.subtract(previous)
                .multiply(BigDecimal.valueOf(100))
                .divide(previous, 1, RoundingMode.HALF_UP)
                .doubleValue();
    }

    public OrderFinancialSummary summarizeOrders(List<PurchaseOrder> orders) {
        BigDecimal billedRevenue = BigDecimal.ZERO;
        BigDecimal catalogSavings = BigDecimal.ZERO;
        BigDecimal cogs = BigDecimal.ZERO;
        long totalOrders = orders.size();
        long activeOrders = 0;
        long completedOrders = 0;
        long inDispatchOrders = 0;
        long cancelledOrders = 0;
        long unitsSold = 0;

        for (PurchaseOrder o : orders) {
            if (o.getOrderStatus() == OrderStatus.CANCELLED || o.getOrderStatus() == OrderStatus.RETURNED) {
                cancelledOrders++;
                continue;
            }
            activeOrders++;
            billedRevenue = billedRevenue.add(o.getTotalAmount() != null ? o.getTotalAmount() : BigDecimal.ZERO);
            catalogSavings = catalogSavings.add(o.getDiscountAmount() != null ? o.getDiscountAmount() : BigDecimal.ZERO);
            cogs = cogs.add(computeOrderCogs(o));

            if (o.getOrderStatus() == OrderStatus.DELIVERED) {
                completedOrders++;
            } else {
                inDispatchOrders++;
            }

            if (o.getItems() != null) {
                for (OrderItem item : o.getItems()) {
                    unitsSold += item.getQuantity() != null ? item.getQuantity() : 1;
                }
            }
        }

        BigDecimal grossProfit = billedRevenue.subtract(cogs);
        BigDecimal aov = activeOrders > 0
                ? billedRevenue.divide(BigDecimal.valueOf(activeOrders), 2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;
        double grossMarginPercent = billedRevenue.compareTo(BigDecimal.ZERO) > 0
                ? grossProfit.multiply(BigDecimal.valueOf(100)).divide(billedRevenue, 1, RoundingMode.HALF_UP).doubleValue()
                : 0.0;

        return new OrderFinancialSummary(
                billedRevenue,
                catalogSavings,
                cogs,
                grossProfit,
                aov,
                grossMarginPercent,
                totalOrders,
                activeOrders,
                completedOrders,
                inDispatchOrders,
                cancelledOrders,
                unitsSold
        );
    }

    public BigDecimal computeOrderCogs(PurchaseOrder order) {
        BigDecimal cogs = BigDecimal.ZERO;
        if (order == null || order.getItems() == null) return cogs;
        for (OrderItem item : order.getItems()) {
            BigDecimal unitCost = item.getUnitCostPrice();
            if (unitCost == null || unitCost.compareTo(BigDecimal.ZERO) <= 0) {
                if (item.getProduct() != null && item.getProduct().getCostPrice() != null
                        && item.getProduct().getCostPrice().compareTo(BigDecimal.ZERO) > 0) {
                    unitCost = item.getProduct().getCostPrice();
                } else if (item.getUnitPrice() != null) {
                    unitCost = item.getUnitPrice().multiply(new BigDecimal("0.55"));
                } else {
                    unitCost = BigDecimal.ZERO;
                }
            }
            int qty = item.getQuantity() != null ? item.getQuantity() : 1;
            cogs = cogs.add(unitCost.multiply(BigDecimal.valueOf(qty)));
        }
        return cogs;
    }

    /**
     * Groups real database orders chronologically based on the selected period filter.
     */
    public List<Map<String, Object>> buildChronologicalSeries(
            List<PurchaseOrder> filteredOrders,
            List<AdminExpense> allExpenses,
            String range) {

        String r = normalizeRange(range);
        LocalDate today = todayIst();
        List<PurchaseOrder> active = filteredOrders.stream()
                .filter(o -> o.getOrderStatus() != OrderStatus.CANCELLED && o.getOrderStatus() != OrderStatus.RETURNED)
                .toList();

        if ("today".equals(r)) {
            int maxSlotHour = Math.max(ZonedDateTime.now(STORE_ZONE).getHour(), 0);
            Map<Integer, List<PurchaseOrder>> byHour = new TreeMap<>();
            for (int h = 0; h <= maxSlotHour; h += 3) {
                byHour.put(h, new ArrayList<>());
            }
            for (PurchaseOrder o : active) {
                if (o.getCreatedAt() == null) continue;
                int h = (o.getCreatedAt().atZone(STORE_ZONE).getHour() / 3) * 3;
                byHour.computeIfAbsent(h, k -> new ArrayList<>()).add(o);
            }
            List<Map<String, Object>> out = new ArrayList<>();
            for (Map.Entry<Integer, List<PurchaseOrder>> e : byHour.entrySet()) {
                out.add(toChartPoint(String.format("%02d:00", e.getKey()), e.getValue(), BigDecimal.ZERO));
            }
            return out;
        }

        if ("ytd".equals(r) || "this_year".equals(r) || "all".equals(r)) {
            Set<YearMonth> monthsSet = new TreeSet<>();
            for (PurchaseOrder o : active) {
                if (o.getCreatedAt() != null) monthsSet.add(YearMonth.from(toIstDate(o.getCreatedAt())));
            }
            if (monthsSet.isEmpty()) {
                monthsSet.add(YearMonth.from(today));
            }
            YearMonth earliest = monthsSet.iterator().next();
            YearMonth current = YearMonth.from(today);
            if (!monthsSet.contains(current)) current = ((TreeSet<YearMonth>) monthsSet).last();

            Map<YearMonth, List<PurchaseOrder>> byMonth = new LinkedHashMap<>();
            for (YearMonth m = earliest; !m.isAfter(current); m = m.plusMonths(1)) {
                byMonth.put(m, new ArrayList<>());
            }
            for (PurchaseOrder o : active) {
                if (o.getCreatedAt() == null) continue;
                YearMonth ym = YearMonth.from(toIstDate(o.getCreatedAt()));
                byMonth.computeIfAbsent(ym, k -> new ArrayList<>()).add(o);
            }

            List<Map<String, Object>> out = new ArrayList<>();
            for (Map.Entry<YearMonth, List<PurchaseOrder>> entry : byMonth.entrySet()) {
                BigDecimal monthExp = sumExpensesForMonth(allExpenses, entry.getKey());
                out.add(toChartPoint(entry.getKey().format(MONTH_FMT), entry.getValue(), monthExp));
            }
            return out;
        }

        // 7d / 30d / this_month -> daily chronological buckets
        LocalDate start = switch (r) {
            case "7d" -> today.minusDays(6);
            case "this_month" -> today.withDayOfMonth(1);
            default -> {
                LocalDate minOrder = active.stream()
                        .map(o -> toIstDate(o.getCreatedAt()))
                        .min(LocalDate::compareTo)
                        .orElse(today.minusDays(6));
                LocalDate floor = today.minusDays(29);
                yield minOrder.isAfter(floor) ? minOrder : floor;
            }
        };

        Map<LocalDate, List<PurchaseOrder>> byDay = new LinkedHashMap<>();
        for (LocalDate d = start; !d.isAfter(today); d = d.plusDays(1)) {
            byDay.put(d, new ArrayList<>());
        }
        for (PurchaseOrder o : active) {
            if (o.getCreatedAt() == null) continue;
            LocalDate d = toIstDate(o.getCreatedAt());
            if (!d.isBefore(start) && !d.isAfter(today)) {
                byDay.computeIfAbsent(d, k -> new ArrayList<>()).add(o);
            }
        }

        List<Map<String, Object>> out = new ArrayList<>();
        for (Map.Entry<LocalDate, List<PurchaseOrder>> entry : byDay.entrySet()) {
            BigDecimal dayExp = sumExpensesForDate(allExpenses, entry.getKey());
            out.add(toChartPoint(entry.getKey().format(DAY_FMT), entry.getValue(), dayExp));
        }
        return out;
    }

    private Map<String, Object> toChartPoint(String label, List<PurchaseOrder> orders, BigDecimal periodOpEx) {
        BigDecimal rev = BigDecimal.ZERO;
        BigDecimal cogs = BigDecimal.ZERO;
        for (PurchaseOrder o : orders) {
            rev = rev.add(o.getTotalAmount() != null ? o.getTotalAmount() : BigDecimal.ZERO);
            cogs = cogs.add(computeOrderCogs(o));
        }
        BigDecimal profit = rev.subtract(cogs).subtract(periodOpEx);
        Map<String, Object> pt = new LinkedHashMap<>();
        pt.put("period", label);
        pt.put("month", label);
        pt.put("rev", rev.setScale(2, RoundingMode.HALF_UP));
        pt.put("revenue", rev.setScale(2, RoundingMode.HALF_UP));
        pt.put("sales", rev.setScale(2, RoundingMode.HALF_UP));
        pt.put("cogs", cogs.setScale(2, RoundingMode.HALF_UP));
        pt.put("grossProfit", rev.subtract(cogs).setScale(2, RoundingMode.HALF_UP));
        pt.put("netProfit", profit.setScale(2, RoundingMode.HALF_UP));
        pt.put("profit", profit.setScale(2, RoundingMode.HALF_UP));
        pt.put("orders", orders.size());
        return pt;
    }

    public BigDecimal sumExpensesInRange(List<AdminExpense> allExpenses, String range) {
        String r = normalizeRange(range);
        if ("all".equals(r)) {
            return allExpenses.stream()
                    .map(e -> e.getAmount() != null ? e.getAmount() : BigDecimal.ZERO)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        }
        LocalDate today = todayIst();
        BigDecimal total = BigDecimal.ZERO;
        for (AdminExpense e : allExpenses) {
            if (e.getExpenseDate() == null || e.getAmount() == null) continue;
            LocalDate d = e.getExpenseDate();
            boolean match = switch (r) {
                case "today" -> d.equals(today);
                case "7d" -> !d.isBefore(today.minusDays(6)) && !d.isAfter(today);
                case "30d" -> !d.isBefore(today.minusDays(29)) && !d.isAfter(today);
                case "this_month" -> YearMonth.from(d).equals(YearMonth.from(today));
                case "ytd", "this_year" -> d.getYear() == today.getYear();
                default -> true;
            };
            if (match) total = total.add(e.getAmount());
        }
        return total;
    }

    public BigDecimal sumExpensesForMonth(List<AdminExpense> expenses, YearMonth ym) {
        if (expenses == null || ym == null) return BigDecimal.ZERO;
        BigDecimal sum = BigDecimal.ZERO;
        for (AdminExpense e : expenses) {
            if (e.getExpenseDate() != null && e.getAmount() != null && YearMonth.from(e.getExpenseDate()).equals(ym)) {
                sum = sum.add(e.getAmount());
            }
        }
        return sum;
    }

    public BigDecimal sumExpensesForDate(List<AdminExpense> expenses, LocalDate date) {
        if (expenses == null || date == null) return BigDecimal.ZERO;
        BigDecimal sum = BigDecimal.ZERO;
        for (AdminExpense e : expenses) {
            if (date.equals(e.getExpenseDate()) && e.getAmount() != null) {
                sum = sum.add(e.getAmount());
            }
        }
        return sum;
    }

    public List<Map<String, Object>> buildFulfillmentBreakdown(List<PurchaseOrder> orders) {
        long delivered = 0, inDispatch = 0, confirmed = 0, placed = 0, cancelled = 0;
        BigDecimal deliveredVal = BigDecimal.ZERO, inDispatchVal = BigDecimal.ZERO,
                confirmedVal = BigDecimal.ZERO, placedVal = BigDecimal.ZERO, cancelledVal = BigDecimal.ZERO;

        for (PurchaseOrder o : orders) {
            BigDecimal amt = o.getTotalAmount() != null ? o.getTotalAmount() : BigDecimal.ZERO;
            OrderStatus st = o.getOrderStatus() != null ? o.getOrderStatus() : OrderStatus.ORDER_PLACED;
            switch (st) {
                case DELIVERED -> { delivered++; deliveredVal = deliveredVal.add(amt); }
                case SHIPPED, OUT_FOR_DELIVERY, PROCESSING -> { inDispatch++; inDispatchVal = inDispatchVal.add(amt); }
                case CONFIRMED -> { confirmed++; confirmedVal = confirmedVal.add(amt); }
                case CANCELLED, RETURNED -> { cancelled++; cancelledVal = cancelledVal.add(amt); }
                default -> { placed++; placedVal = placedVal.add(amt); }
            }
        }

        List<Map<String, Object>> list = new ArrayList<>();
        addSeg(list, "Delivered", delivered, deliveredVal, "#059669");
        addSeg(list, "In Dispatch / Shipped", inDispatch, inDispatchVal, "#D97706");
        addSeg(list, "Confirmed", confirmed, confirmedVal, "#0F172A");
        addSeg(list, "Order Placed", placed, placedVal, "#6366F1");
        if (cancelled > 0) {
            addSeg(list, "Cancelled / Returned", cancelled, cancelledVal, "#DC2626");
        }
        return list;
    }

    private void addSeg(List<Map<String, Object>> list, String label, long count, BigDecimal val, String color) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("label", label);
        m.put("count", count);
        m.put("value", val.setScale(0, RoundingMode.HALF_UP));
        m.put("color", color);
        list.add(m);
    }

    public List<Map<String, Object>> buildPaymentBreakdown(List<PurchaseOrder> orders) {
        Map<String, long[]> counts = new LinkedHashMap<>();
        Map<String, BigDecimal> values = new LinkedHashMap<>();

        for (PurchaseOrder o : orders) {
            PaymentMethod method = o.getPaymentMethod() != null ? o.getPaymentMethod() : PaymentMethod.PAYU;
            String key = method.name();
            counts.computeIfAbsent(key, k -> new long[1])[0]++;
            values.put(key, values.getOrDefault(key, BigDecimal.ZERO)
                    .add(o.getTotalAmount() != null ? o.getTotalAmount() : BigDecimal.ZERO));
        }

        List<Map<String, Object>> rows = new ArrayList<>();
        for (Map.Entry<String, BigDecimal> e : values.entrySet()) {
            String key = e.getKey();
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("methodCode", key);
            row.put("method", switch (key) {
                case "PAYU" -> "PayU Payment Gateway";
                case "COD" -> "Cash on Delivery (COD)";
                case "RAZORPAY" -> "Razorpay (Historical)";
                case "CARD" -> "Direct Card Settlement";
                default -> key;
            });
            row.put("count", counts.get(key)[0]);
            row.put("value", e.getValue().setScale(0, RoundingMode.HALF_UP));
            row.put("color", switch (key) {
                case "PAYU" -> "#0F172A";
                case "COD" -> "#059669";
                case "CARD" -> "#6366F1";
                default -> "#94A3B8";
            });
            row.put("tag", switch (key) {
                case "PAYU" -> "PRIMARY ONLINE CHECKOUT";
                case "COD" -> "DOORSTEP CASH SETTLEMENT";
                case "RAZORPAY" -> "HISTORICAL GATEWAY";
                default -> "SETTLED CHANNEL";
            });
            rows.add(row);
        }
        rows.sort((a, b) -> ((BigDecimal) b.get("value")).compareTo((BigDecimal) a.get("value")));
        return rows;
    }

    public String normalizeRange(String range) {
        if (range == null || range.isBlank()) return "30d";
        return range.trim().toLowerCase(Locale.ROOT);
    }
}
