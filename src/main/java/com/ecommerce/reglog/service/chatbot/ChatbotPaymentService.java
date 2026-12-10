package com.ecommerce.reglog.service.chatbot;

import com.ecommerce.reglog.dto.response.ChatResponse.QuickAction;
import com.ecommerce.reglog.entity.Payment;
import com.ecommerce.reglog.entity.PurchaseOrder;
import com.ecommerce.reglog.entity.User;
import com.ecommerce.reglog.repository.OrderRepository;
import org.hibernate.Hibernate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

/**
 * Grounds payment, retry, Cash-on-Delivery, and refund queries strictly in verified
 * database payment & order records. Never asserts payment success or refund completion
 * without backend record confirmation.
 */
@Service
public class ChatbotPaymentService {

    private final OrderRepository orderRepository;
    private final ChatbotOrderService orderService;

    public ChatbotPaymentService(OrderRepository orderRepository, ChatbotOrderService orderService) {
        this.orderRepository = orderRepository;
        this.orderService = orderService;
    }

    public ChatbotDomainResult handlePaymentOrRefundQuery(User customer, String rawMessage, String refundTimelinePolicy) {
        String lower = rawMessage != null ? rawMessage.toLowerCase(Locale.ENGLISH) : "";
        boolean asksGeneralPayu = lower.contains("how can i pay") || lower.contains("is cash on delivery")
                || lower.contains("cod available") || lower.contains("payment method");
        boolean asksFailedRetry = lower.contains("failed") || lower.contains("retry") || lower.contains("pending");
        boolean asksRefund = lower.contains("refund");

        StringBuilder context = new StringBuilder();
        context.append("Supported Payment Methods: PayU Online (Cards, UPI, NetBanking, Wallets) and Cash on Delivery (COD).\n");
        context.append("PayU Refund Timeline Policy: ").append(refundTimelinePolicy).append(".\n");

        if (customer == null) {
            StringBuilder guestReply = new StringBuilder();
            if (asksGeneralPayu || !asksFailedRetry) {
                guestReply.append("VASTRA supports both **PayU Online** (Cards, UPI, NetBanking, Wallets) and **Cash on Delivery (COD)**. ");
            }
            if (asksRefund) {
                guestReply.append("Prepaid refunds are processed within ").append(refundTimelinePolicy).append(". ");
            }
            guestReply.append("Please sign in so I can securely check your exact payment or refund status.");

            return ChatbotDomainResult.textOnly(
                    "PAYMENT",
                    context.toString(),
                    guestReply.toString().trim(),
                    List.of(
                            new QuickAction("Account Login", "ROUTE", "/login"),
                            new QuickAction("Sign Up", "ROUTE", "/signup"),
                            new QuickAction("Check Sale", "CHAT_ACTION", "CHECK_SALE")
                    )
            );
        }

        String orderQuery = orderService.extractOrderQuery(rawMessage);
        List<PurchaseOrder> orders = !orderQuery.isBlank()
                ? safeList(orderRepository.findTop8ByUserIdAndOrderNumberContainingIgnoreCaseOrderByCreatedAtDesc(customer.getId(), orderQuery))
                : safeList(orderRepository.findTop8ByUserIdOrderByCreatedAtDesc(customer.getId()));

        for (PurchaseOrder o : orders) {
            try {
                if (o.getPayment() != null) Hibernate.initialize(o.getPayment());
            } catch (Exception ignored) {}
        }

        Map<String, String> refs = new LinkedHashMap<>();
        StringBuilder reply = new StringBuilder();

        if (asksGeneralPayu) {
            reply.append("VASTRA accepts PayU Online (UPI, Cards, NetBanking) and Cash on Delivery (COD) at Checkout Step 4.\n");
        }

        if (orders.isEmpty()) {
            reply.append("No payment transactions were found on your account yet.");
            context.append("Customer Payments: None recorded.\n");
        } else {
            reply.append("Payment status across your recent order(s):\n");
            context.append("Verified Customer Payment Records:\n");
            for (PurchaseOrder o : orders.stream().limit(4).toList()) {
                Payment p = o.getPayment();
                String txn = (p != null && p.getTransactionId() != null) ? p.getTransactionId() : null;
                String mih = (p != null && p.getPayuMihpayid() != null) ? p.getPayuMihpayid() : null;
                if (mih != null && !mih.isBlank()) refs.put(o.getOrderNumber(), mih);
                else if (txn != null && !txn.isBlank()) refs.put(o.getOrderNumber(), txn);

                reply.append("• #").append(o.getOrderNumber())
                        .append(": ").append(o.getPaymentMethod())
                        .append(" — ").append(o.getPaymentStatus())
                        .append(" (₹").append(formatAmount(o.getTotalAmount())).append(")");
                if (o.getRefundStatus() != null && !o.getRefundStatus().isBlank()) {
                    reply.append(" | Refund: ").append(o.getRefundStatus());
                }
                if (txn != null && !txn.isBlank()) {
                    reply.append(" | Txn: ").append(txn);
                }
                reply.append("\n");

                context.append("- #").append(o.getOrderNumber())
                        .append(" | Method=").append(o.getPaymentMethod())
                        .append(" | Status=").append(o.getPaymentStatus())
                        .append(" | Amount=₹").append(formatAmount(o.getTotalAmount()))
                        .append(" | RefundStatus=").append(o.getRefundStatus() != null ? o.getRefundStatus() : "NONE")
                        .append("\n");
            }
            if (asksFailedRetry) {
                reply.append("If a PayU payment is PENDING or FAILED, open Order Details to click PAY NOW or switch to Cash on Delivery (COD).");
            }
            if (asksRefund) {
                reply.append("Verified prepaid refunds settle in ").append(refundTimelinePolicy).append(".");
            }
        }

        List<QuickAction> actions = new ArrayList<>();
        if (!orders.isEmpty()) {
            actions.add(new QuickAction("Open Latest Order", "ROUTE", "/orders/" + orders.get(0).getId()));
        }
        actions.add(new QuickAction("All My Orders", "ROUTE", "/orders"));

        return new ChatbotDomainResult(
                "PAYMENT",
                context.toString(),
                reply.toString().trim(),
                Collections.emptyList(),
                orders.stream().limit(5).toList(),
                refs,
                actions,
                false
        );
    }

    private <T> List<T> safeList(List<T> raw) {
        return raw != null ? raw : Collections.emptyList();
    }

    private String formatAmount(BigDecimal value) {
        if (value == null) return "0";
        return value.stripTrailingZeros().scale() <= 0
                ? String.valueOf(value.longValue())
                : value.toPlainString();
    }
}
