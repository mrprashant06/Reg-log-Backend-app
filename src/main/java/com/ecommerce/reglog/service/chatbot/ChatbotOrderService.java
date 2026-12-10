package com.ecommerce.reglog.service.chatbot;

import com.ecommerce.reglog.dto.response.ChatResponse.QuickAction;
import com.ecommerce.reglog.entity.Payment;
import com.ecommerce.reglog.entity.PurchaseOrder;
import com.ecommerce.reglog.entity.User;
import com.ecommerce.reglog.enums.OrderStatus;
import com.ecommerce.reglog.repository.OrderRepository;
import org.hibernate.Hibernate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Retrieves verified order status, tracking progress, and cancellation/return eligibility
 * strictly for the authenticated customer from OrderRepository.
 */
@Service
public class ChatbotOrderService {

    private static final Pattern ORDER_REF_PATTERN = Pattern.compile("(?:VASTRA-\\d{6,8}-\\d+|#?\\d{3,})", Pattern.CASE_INSENSITIVE);

    private final OrderRepository orderRepository;

    public ChatbotOrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public ChatbotDomainResult handleOrderOrCancellationQuery(User customer, String rawMessage, boolean searchMode, int returnWindowDays) {
        if (customer == null) {
            String msg = "Please sign in to your VASTRA account so I can securely check your orders, delivery updates, or cancellation eligibility.";
            return ChatbotDomainResult.textOnly(
                    "ORDERS",
                    msg,
                    msg,
                    List.of(
                            new QuickAction("Account Login", "ROUTE", "/login"),
                            new QuickAction("Sign Up", "ROUTE", "/signup"),
                            new QuickAction("Browse Catalog", "ROUTE", "/products")
                    )
            );
        }

        String lower = rawMessage != null ? rawMessage.toLowerCase(Locale.ENGLISH) : "";
        boolean asksCancel = lower.contains("cancel");
        boolean asksReturn = lower.contains("return") || lower.contains("exchange");
        String orderQuery = extractOrderQuery(rawMessage);

        List<PurchaseOrder> matchedOrders = !orderQuery.isBlank()
                ? safeList(orderRepository.findTop8ByUserIdAndOrderNumberContainingIgnoreCaseOrderByCreatedAtDesc(customer.getId(), orderQuery))
                : safeList(orderRepository.findTop8ByUserIdOrderByCreatedAtDesc(customer.getId()));

        if (matchedOrders.isEmpty() && !orderQuery.isBlank()) {
            matchedOrders = safeList(orderRepository.findTop8ByUserIdOrderByCreatedAtDesc(customer.getId()));
        }

        for (PurchaseOrder o : matchedOrders) {
            try {
                Hibernate.initialize(o.getItems());
                if (o.getPayment() != null) Hibernate.initialize(o.getPayment());
            } catch (Exception ignored) {}
        }

        StringBuilder reply = new StringBuilder();
        if (matchedOrders.isEmpty()) {
            reply.append("You haven't placed any orders yet, ").append(firstName(customer)).append(".");
            if (asksCancel) {
                reply.append(" Orders in ORDER_PLACED or CONFIRMED stage can be cancelled from My Orders before dispatch.");
            }
        } else if (searchMode && orderQuery.isBlank()) {
            reply.append("Enter an order number (e.g. VASTRA-...) or pick one of your recent ")
                    .append(matchedOrders.size()).append(" order(s) below:");
        } else {
            if (!orderQuery.isBlank()) {
                reply.append("Found ").append(matchedOrders.size()).append(" order(s) matching #").append(orderQuery).append(":\n");
            } else {
                reply.append("Here are your latest ").append(Math.min(matchedOrders.size(), 4)).append(" order(s):\n");
            }
            for (PurchaseOrder o : matchedOrders.stream().limit(4).toList()) {
                reply.append("• #").append(o.getOrderNumber())
                        .append(" — ").append(o.getOrderStatus().name().replace('_', ' '))
                        .append(" | ₹").append(formatAmount(o.getTotalAmount()))
                        .append(" (").append(o.getPaymentMethod()).append(": ").append(o.getPaymentStatus()).append(")");
                if (asksCancel || asksReturn) {
                    reply.append("\n  ").append(describeEligibility(o, returnWindowDays));
                } else if (o.getEstimatedDeliveryInfo() != null && !o.getEstimatedDeliveryInfo().isBlank()) {
                    reply.append(" | ").append(o.getEstimatedDeliveryInfo());
                }
                reply.append("\n");
            }
        }

        Map<String, String> paymentRefs = new LinkedHashMap<>();
        for (PurchaseOrder o : matchedOrders.stream().limit(5).toList()) {
            Payment p = o.getPayment();
            if (p != null) {
                String ref = p.getPayuMihpayid() != null && !p.getPayuMihpayid().isBlank()
                        ? p.getPayuMihpayid()
                        : p.getTransactionId();
                if (ref != null && !ref.isBlank()) {
                    paymentRefs.put(o.getOrderNumber(), ref);
                }
            }
        }

        List<QuickAction> actions = new ArrayList<>();
        if (!matchedOrders.isEmpty()) {
            actions.add(new QuickAction("Open Latest Order", "ROUTE", "/orders/" + matchedOrders.get(0).getId()));
        }
        actions.add(new QuickAction("All My Orders", "ROUTE", "/orders"));
        actions.add(new QuickAction("Payment Status", "CHAT_ACTION", "PAYMENT_STATUS"));

        return new ChatbotDomainResult(
                "ORDERS",
                buildOrdersContext(matchedOrders, returnWindowDays),
                reply.toString().trim(),
                Collections.emptyList(),
                matchedOrders.stream().limit(5).toList(),
                paymentRefs,
                actions,
                false
        );
    }

    public String describeEligibility(PurchaseOrder o, int returnWindowDays) {
        if (o == null || o.getOrderStatus() == null) return "";
        OrderStatus st = o.getOrderStatus();
        return switch (st) {
            case ORDER_PLACED, CONFIRMED -> "Eligible to cancel directly from your Order Details page before shipping.";
            case SHIPPED, OUT_FOR_DELIVERY -> "Already dispatched, so instant cancellation is closed. Once delivered, you can request a return within " + returnWindowDays + " days.";
            case DELIVERED -> "Delivered order is eligible for a " + returnWindowDays + "-day return/exchange from Order Details.";
            case CANCELLED -> "Already cancelled" + (o.getRefundStatus() != null ? " (Refund: " + o.getRefundStatus() + ")." : ".");
            default -> "Status: " + st.name().replace('_', ' ') + ".";
        };
    }

    public String buildOrdersContext(List<PurchaseOrder> orders, int returnWindowDays) {
        if (orders == null || orders.isEmpty()) return "Customer Orders: None placed yet.\n";
        StringBuilder sb = new StringBuilder("Customer Orders (returnWindowDays=" + returnWindowDays + "):\n");
        for (PurchaseOrder o : orders.stream().limit(5).toList()) {
            sb.append("- #").append(o.getOrderNumber())
                    .append(" | Status=").append(o.getOrderStatus())
                    .append(" | Payment=").append(o.getPaymentMethod()).append("/").append(o.getPaymentStatus())
                    .append(" | Total=₹").append(formatAmount(o.getTotalAmount()))
                    .append(" | DestCity=").append(o.getShippingCity() != null ? o.getShippingCity() : "N/A")
                    .append(" | ETA=").append(o.getEstimatedDeliveryInfo() != null ? o.getEstimatedDeliveryInfo() : "2-4 business days")
                    .append(" | Eligibility=").append(describeEligibility(o, returnWindowDays));
            if (o.getRefundStatus() != null) {
                sb.append(" | RefundStatus=").append(o.getRefundStatus());
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public String extractOrderQuery(String raw) {
        if (raw == null || raw.isBlank()) return "";
        Matcher m = ORDER_REF_PATTERN.matcher(raw);
        if (m.find()) {
            return m.group().replace("#", "").trim();
        }
        return "";
    }

    private <T> List<T> safeList(List<T> raw) {
        return raw != null ? raw : Collections.emptyList();
    }

    private String firstName(User user) {
        if (user == null || user.getFullName() == null || user.getFullName().isBlank()) return "there";
        return user.getFullName().trim().split("\\s+")[0];
    }

    private String formatAmount(BigDecimal value) {
        if (value == null) return "0";
        return value.stripTrailingZeros().scale() <= 0
                ? String.valueOf(value.longValue())
                : value.toPlainString();
    }
}
