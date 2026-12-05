package com.ecommerce.reglog.service.impl;

import com.ecommerce.reglog.entity.OrderItem;
import com.ecommerce.reglog.entity.Payment;
import com.ecommerce.reglog.entity.PurchaseOrder;
import com.ecommerce.reglog.entity.User;
import com.ecommerce.reglog.enums.NotificationType;
import com.ecommerce.reglog.enums.PaymentMethod;
import com.ecommerce.reglog.enums.PaymentStatus;
import com.ecommerce.reglog.util.ValidationUtils;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Shared formatting and refund-resolution helper for Email & WhatsApp order notifications.
 */
final class OrderNotificationFormatter {

    private static final ZoneId IST_ZONE = ZoneId.of("Asia/Kolkata");
    private static final DateTimeFormatter DATE_FMT =
            DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a 'IST'", Locale.ENGLISH).withZone(IST_ZONE);

    private OrderNotificationFormatter() {}

    record EmailItemView(
            String name,
            Integer quantity,
            String size,
            String color,
            String unitPriceFormatted,
            String lineTotalFormatted,
            String safeImageUrl
    ) {}

    record RefundView(
            boolean applicable,
            String statusLabel,
            String amountFormatted,
            String timeline,
            String leadNotice
    ) {}

    static String formatCurrency(BigDecimal amount) {
        if (amount == null) return "₹0";
        NumberFormat fmt = NumberFormat.getNumberInstance(new Locale("en", "IN"));
        fmt.setMaximumFractionDigits(0);
        return "₹" + fmt.format(amount);
    }

    static String formatDate(Instant instant) {
        return instant != null ? DATE_FMT.format(instant) : DATE_FMT.format(Instant.now());
    }

    static String resolveCustomerName(PurchaseOrder order, User customer) {
        if (order.getShippingFullName() != null && !order.getShippingFullName().isBlank()) {
            return order.getShippingFullName().trim();
        }
        if (customer != null && customer.getFullName() != null && !customer.getFullName().isBlank()) {
            return customer.getFullName().trim();
        }
        return "Valued Customer";
    }

    static String resolveRecipientEmail(PurchaseOrder order, User customer) {
        if (customer != null && customer.getEmail() != null && !customer.getEmail().isBlank()) {
            return customer.getEmail().trim();
        }
        return "";
    }

    static String resolveRawMobile(PurchaseOrder order, User customer) {
        if (customer != null && customer.getPhone() != null && !customer.getPhone().isBlank()) {
            return customer.getPhone().trim();
        }
        if (order.getShippingMobileNumber() != null && !order.getShippingMobileNumber().isBlank()) {
            return order.getShippingMobileNumber().trim();
        }
        return "";
    }

    /**
     * Normalizes a customer phone number into E.164 digits (without leading '+') required by Meta WhatsApp Cloud API.
     */
    static String normalizeWhatsAppDigits(String rawPhone, String defaultCountryCode) {
        if (rawPhone == null || rawPhone.isBlank()) return null;
        String cleaned = ValidationUtils.cleanPhone(rawPhone);
        if (cleaned == null || !ValidationUtils.isValidPhone(cleaned)) {
            return null;
        }
        String digits = cleaned.startsWith("+") ? cleaned.substring(1) : cleaned;
        String cc = (defaultCountryCode != null && !defaultCountryCode.isBlank())
                ? defaultCountryCode.replaceAll("[^0-9]", "")
                : "91";
        if (digits.length() == 10) {
            return cc + digits;
        }
        if (digits.length() == 11 && digits.startsWith("0")) {
            return cc + digits.substring(1);
        }
        return digits;
    }

    static String formatAddress(PurchaseOrder order) {
        List<String> parts = new ArrayList<>();
        if (notBlank(order.getShippingApartmentSuite())) parts.add(order.getShippingApartmentSuite().trim());
        if (notBlank(order.getShippingStreetAddress())) parts.add(order.getShippingStreetAddress().trim());
        if (notBlank(order.getShippingLandmark())) parts.add("Landmark: " + order.getShippingLandmark().trim());
        String cityState = StreamUtils.joinNonEmpty(", ", order.getShippingCity(), order.getShippingState());
        if (!cityState.isEmpty()) parts.add(cityState);
        String countryPin = StreamUtils.joinNonEmpty(" - ", order.getShippingCountry(), order.getShippingPostalCode());
        if (!countryPin.isEmpty()) parts.add(countryPin);
        return String.join(", ", parts);
    }

    static String formatPaymentMethodLabel(PaymentMethod method) {
        if (method == null) return "Online Payment";
        return switch (method) {
            case COD -> "Cash on Delivery";
            case PAYU -> "Online Payment (PayU)";
            default -> method.name();
        };
    }

    static String formatPaymentStatusLabel(PurchaseOrder order) {
        PaymentStatus status = order.getPaymentStatus();
        if (status == null) return "Pending";
        if (order.getPaymentMethod() == PaymentMethod.COD && status == PaymentStatus.PENDING) {
            return "Pending (Pay on Delivery)";
        }
        return switch (status) {
            case PAID, SUCCESS -> "Paid";
            case PENDING -> "Pending";
            case FAILED -> "Failed";
            case REFUNDED -> "Refunded";
        };
    }

    static String formatItemsSummary(PurchaseOrder order) {
        if (order.getItems() == null || order.getItems().isEmpty()) {
            return "Order items";
        }
        return order.getItems().stream()
                .map(i -> i.getProductName() + " (x" + (i.getQuantity() != null ? i.getQuantity() : 1) + ")")
                .collect(Collectors.joining(", "));
    }

    static List<EmailItemView> buildEmailItems(PurchaseOrder order) {
        if (order.getItems() == null) return Collections.emptyList();
        List<EmailItemView> out = new ArrayList<>();
        for (OrderItem item : order.getItems()) {
            BigDecimal lineTotal = item.getTotalPrice() != null
                    ? item.getTotalPrice()
                    : (item.getUnitPrice() != null
                        ? item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity() != null ? item.getQuantity() : 1))
                        : BigDecimal.ZERO);
            String img = item.getProductImageUrl();
            String safeImg = (img != null && (img.startsWith("https://") || img.startsWith("http://"))) ? img : null;
            out.add(new EmailItemView(
                    item.getProductName(),
                    item.getQuantity() != null ? item.getQuantity() : 1,
                    item.getSelectedSize(),
                    item.getSelectedColor(),
                    formatCurrency(item.getUnitPrice()),
                    formatCurrency(lineTotal),
                    safeImg
            ));
        }
        return out;
    }

    static RefundView resolveRefundView(PurchaseOrder order, String configuredTimelinePolicy) {
        boolean isCod = order.getPaymentMethod() == PaymentMethod.COD;
        Payment payment = order.getPayment();
        PaymentStatus pStatus = payment != null && payment.getStatus() != null
                ? payment.getStatus()
                : order.getPaymentStatus();
        boolean wasPaid = (order.getPaymentStatus() == PaymentStatus.PAID
                || order.getPaymentStatus() == PaymentStatus.SUCCESS
                || order.getPaymentStatus() == PaymentStatus.REFUNDED
                || pStatus == PaymentStatus.PAID
                || pStatus == PaymentStatus.SUCCESS
                || pStatus == PaymentStatus.REFUNDED);

        if (isCod) {
            return new RefundView(
                    false,
                    "Not Applicable (Cash on Delivery)",
                    null,
                    null,
                    "Your Cash on Delivery order #" + order.getOrderNumber() + " has been cancelled. Since no payment was collected, no refund applies."
            );
        }

        if (!wasPaid && (order.getRefundStatus() == null || "NONE".equalsIgnoreCase(order.getRefundStatus()) || "NOT_APPLICABLE".equalsIgnoreCase(order.getRefundStatus()))) {
            return new RefundView(
                    false,
                    "No Refund Required (Payment Not Collected)",
                    null,
                    null,
                    "Your online order #" + order.getOrderNumber() + " has been cancelled. Since payment was not captured, no refund was required."
            );
        }

        String rawRefundStatus = order.getRefundStatus();
        if (order.getPaymentStatus() == PaymentStatus.REFUNDED || pStatus == PaymentStatus.REFUNDED
                || "COMPLETED".equalsIgnoreCase(rawRefundStatus)) {
            BigDecimal amt = order.getRefundAmount() != null ? order.getRefundAmount() : order.getTotalAmount();
            return new RefundView(
                    true,
                    "Refund Completed",
                    formatCurrency(amt),
                    notBlank(configuredTimelinePolicy) ? configuredTimelinePolicy.trim() : null,
                    "Your prepaid PayU order #" + order.getOrderNumber() + " has been cancelled and your refund has been completed."
            );
        }

        if ("PENDING".equalsIgnoreCase(rawRefundStatus)) {
            BigDecimal amt = order.getRefundAmount() != null ? order.getRefundAmount() : order.getTotalAmount();
            return new RefundView(
                    true,
                    "Refund Pending",
                    formatCurrency(amt),
                    notBlank(configuredTimelinePolicy) ? configuredTimelinePolicy.trim() : null,
                    "Your prepaid PayU order #" + order.getOrderNumber() + " has been cancelled. Refund processing is currently pending verification."
            );
        }

        if ("NONE".equalsIgnoreCase(rawRefundStatus)) {
            return new RefundView(
                    true,
                    "No Refund Initiated Yet",
                    formatCurrency(order.getTotalAmount()),
                    null,
                    "Your prepaid PayU order #" + order.getOrderNumber() + " has been cancelled. No refund has been initiated yet."
            );
        }

        // Default when prepaid PayU order is cancelled
        BigDecimal amt = order.getRefundAmount() != null ? order.getRefundAmount() : order.getTotalAmount();
        return new RefundView(
                true,
                "Refund Initiated",
                formatCurrency(amt),
                notBlank(configuredTimelinePolicy) ? configuredTimelinePolicy.trim() : null,
                "Your prepaid PayU order #" + order.getOrderNumber() + " has been cancelled and a refund has been initiated to your original payment source."
        );
    }

    static String buildTrackingUrl(String trackingBaseUrl, PurchaseOrder order) {
        if (!notBlank(trackingBaseUrl)) return "";
        String base = trackingBaseUrl.endsWith("/") ? trackingBaseUrl.substring(0, trackingBaseUrl.length() - 1) : trackingBaseUrl;
        return base + "/orders/" + order.getId();
    }

    static Map<String, Object> buildConfirmationTemplateVars(
            PurchaseOrder order,
            User customer,
            String storeName,
            String supportEmail,
            String supportPhone,
            String trackingBaseUrl) {

        Map<String, Object> vars = new HashMap<>();
        String orderNum = order.getOrderNumber() != null ? order.getOrderNumber() : String.valueOf(order.getId());
        vars.put("storeName", storeName);
        vars.put("subject", "Your Order Has Been Confirmed – Order #" + orderNum);
        vars.put("customerName", resolveCustomerName(order, customer));
        vars.put("orderNumber", orderNum);
        vars.put("orderDate", formatDate(order.getCreatedAt()));
        vars.put("items", buildEmailItems(order));
        vars.put("subtotalFormatted", formatCurrency(order.getSubtotal()));
        vars.put("discountFormatted", (order.getDiscountAmount() != null && order.getDiscountAmount().compareTo(BigDecimal.ZERO) > 0)
                ? formatCurrency(order.getDiscountAmount()) : null);
        vars.put("shippingFormatted", (order.getDeliveryCharge() == null || order.getDeliveryCharge().compareTo(BigDecimal.ZERO) == 0)
                ? "FREE" : formatCurrency(order.getDeliveryCharge()));
        vars.put("totalFormatted", formatCurrency(order.getTotalAmount()));
        vars.put("paymentMethodLabel", formatPaymentMethodLabel(order.getPaymentMethod()));
        vars.put("paymentStatus", formatPaymentStatusLabel(order));
        vars.put("deliveryAddress", formatAddress(order));
        vars.put("estimatedDelivery", order.getEstimatedDeliveryInfo());
        vars.put("supportEmail", supportEmail);
        vars.put("supportPhone", supportPhone);
        vars.put("trackingUrl", buildTrackingUrl(trackingBaseUrl, order));
        return vars;
    }

    static Map<String, Object> buildCancellationTemplateVars(
            PurchaseOrder order,
            User customer,
            String storeName,
            String supportEmail,
            String supportPhone,
            String trackingBaseUrl,
            String refundTimelinePolicy) {

        Map<String, Object> vars = new HashMap<>();
        String orderNum = order.getOrderNumber() != null ? order.getOrderNumber() : String.valueOf(order.getId());
        RefundView refund = resolveRefundView(order, refundTimelinePolicy);
        vars.put("storeName", storeName);
        vars.put("subject", "Your Order #" + orderNum + " Has Been Cancelled");
        vars.put("customerName", resolveCustomerName(order, customer));
        vars.put("orderNumber", orderNum);
        vars.put("cancellationDate", formatDate(order.getCancelledAt() != null ? order.getCancelledAt() : order.getUpdatedAt()));
        vars.put("items", buildEmailItems(order));
        vars.put("totalFormatted", formatCurrency(order.getTotalAmount()));
        vars.put("paymentMethodLabel", formatPaymentMethodLabel(order.getPaymentMethod()));
        vars.put("cancellationReason", order.getCancellationReason());
        vars.put("refundApplicable", refund.applicable());
        vars.put("refundStatusLabel", refund.statusLabel());
        vars.put("refundAmountFormatted", refund.amountFormatted());
        vars.put("refundTimeline", refund.timeline());
        vars.put("cancellationLeadText", refund.leadNotice());
        vars.put("noRefundNotice", refund.leadNotice());
        vars.put("supportEmail", supportEmail);
        vars.put("supportPhone", supportPhone);
        vars.put("trackingUrl", buildTrackingUrl(trackingBaseUrl, order));
        return vars;
    }

    static String buildConfirmationTextMessage(PurchaseOrder order, User customer, String storeName, String trackingUrl) {
        String orderNum = order.getOrderNumber() != null ? order.getOrderNumber() : String.valueOf(order.getId());
        StringBuilder sb = new StringBuilder();
        sb.append("Hello ").append(resolveCustomerName(order, customer)).append("!\n\n");
        sb.append("Thank you for shopping with ").append(storeName).append(".\n\n");
        sb.append("Your order has been successfully confirmed!\n\n");
        sb.append("Order Details:\n");
        sb.append("- Order ID: #").append(orderNum).append("\n");
        sb.append("- Order Date: ").append(formatDate(order.getCreatedAt())).append("\n");
        sb.append("- Items: ").append(formatItemsSummary(order)).append("\n");
        sb.append("- Total Amount: ").append(formatCurrency(order.getTotalAmount())).append("\n");
        sb.append("- Payment Method: ").append(formatPaymentMethodLabel(order.getPaymentMethod())).append("\n");
        sb.append("- Payment Status: ").append(formatPaymentStatusLabel(order)).append("\n\n");
        sb.append("Delivery Address:\n").append(formatAddress(order)).append("\n");
        if (notBlank(order.getEstimatedDeliveryInfo())) {
            sb.append("\nExpected Delivery: ").append(order.getEstimatedDeliveryInfo().trim()).append("\n");
        }
        if (notBlank(trackingUrl)) {
            sb.append("\nYou can track your order here:\n").append(trackingUrl).append("\n");
        }
        sb.append("\nThank you for shopping with us!\n").append(storeName);
        return sb.toString();
    }

    private record StatusStageMeta(
            String statusLabel,
            String badgeText,
            String badgeBgColor,
            String badgeTextColor,
            String subject,
            String leadMessage,
            String whatsappIntro,
            String ctaLabel
    ) {}

    private static StatusStageMeta resolveStatusMeta(NotificationType type, String orderNum, String storeName) {
        return switch (type) {
            case ORDER_SHIPPED -> new StatusStageMeta(
                    "Shipped",
                    "ORDER SHIPPED",
                    "#FEF3C7",
                    "#92400E",
                    "Your Order #" + orderNum + " Has Been Shipped",
                    "Great news! Your " + storeName + " order has been handed over to our courier partner and is now on its way to you.",
                    "Great news! Your order #" + orderNum + " has been shipped and is on its way!",
                    "Track Your Order"
            );
            case ORDER_OUT_FOR_DELIVERY -> new StatusStageMeta(
                    "Out for Delivery",
                    "OUT FOR DELIVERY",
                    "#DBEAFE",
                    "#1E40AF",
                    "Your Order #" + orderNum + " Is Out for Delivery",
                    "Your " + storeName + " order is out for delivery today. Please keep your phone accessible so our delivery partner can reach you.",
                    "Your order #" + orderNum + " is out for delivery today! Please keep your phone accessible.",
                    "Track Live Delivery"
            );
            case ORDER_DELIVERED -> new StatusStageMeta(
                    "Delivered",
                    "ORDER DELIVERED",
                    "#ECFDF5",
                    "#065F46",
                    "Your Order #" + orderNum + " Has Been Delivered",
                    "Your " + storeName + " order has been delivered. We hope your garments delight you!",
                    "Your order #" + orderNum + " has been delivered. We hope you love your purchase!",
                    "View Order & Invoice"
            );
            default -> throw new IllegalArgumentException("Unsupported status update notification type: " + type);
        };
    }

    static Map<String, Object> buildStatusUpdateTemplateVars(
            NotificationType type,
            PurchaseOrder order,
            User customer,
            String storeName,
            String supportEmail,
            String supportPhone,
            String trackingBaseUrl) {

        String orderNum = order.getOrderNumber() != null ? order.getOrderNumber() : String.valueOf(order.getId());
        StatusStageMeta meta = resolveStatusMeta(type, orderNum, storeName);
        Map<String, Object> vars = new HashMap<>();
        vars.put("storeName", storeName);
        vars.put("subject", meta.subject());
        vars.put("statusLabel", meta.statusLabel());
        vars.put("statusBadgeText", meta.badgeText());
        vars.put("badgeBgColor", meta.badgeBgColor());
        vars.put("badgeTextColor", meta.badgeTextColor());
        vars.put("leadMessage", meta.leadMessage());
        vars.put("ctaLabel", meta.ctaLabel());
        vars.put("customerName", resolveCustomerName(order, customer));
        vars.put("orderNumber", orderNum);
        vars.put("statusUpdatedAt", formatDate(order.getUpdatedAt() != null ? order.getUpdatedAt() : Instant.now()));
        vars.put("items", buildEmailItems(order));
        vars.put("totalFormatted", formatCurrency(order.getTotalAmount()));
        vars.put("paymentMethodLabel", formatPaymentMethodLabel(order.getPaymentMethod()));
        vars.put("paymentStatus", formatPaymentStatusLabel(order));
        vars.put("estimatedDelivery", order.getEstimatedDeliveryInfo());
        vars.put("deliveryAddress", formatAddress(order));
        vars.put("supportEmail", supportEmail);
        vars.put("supportPhone", supportPhone);
        vars.put("trackingUrl", buildTrackingUrl(trackingBaseUrl, order));
        return vars;
    }

    static String buildStatusUpdateTextMessage(
            NotificationType type,
            PurchaseOrder order,
            User customer,
            String storeName,
            String trackingUrl) {

        String orderNum = order.getOrderNumber() != null ? order.getOrderNumber() : String.valueOf(order.getId());
        StatusStageMeta meta = resolveStatusMeta(type, orderNum, storeName);
        StringBuilder sb = new StringBuilder();
        sb.append("Hello ").append(resolveCustomerName(order, customer)).append("!\n\n");
        sb.append(meta.whatsappIntro()).append("\n\n");
        sb.append("Order Update Details:\n");
        sb.append("- Order ID: #").append(orderNum).append("\n");
        sb.append("- Status: ").append(meta.statusLabel()).append("\n");
        sb.append("- Items: ").append(formatItemsSummary(order)).append("\n");
        sb.append("- Total Amount: ").append(formatCurrency(order.getTotalAmount())).append("\n");
        sb.append("- Payment Method: ").append(formatPaymentMethodLabel(order.getPaymentMethod())).append("\n");
        sb.append("- Payment Status: ").append(formatPaymentStatusLabel(order)).append("\n\n");
        sb.append("Delivery Address:\n").append(formatAddress(order)).append("\n");
        if (notBlank(trackingUrl)) {
            sb.append("\nView order details:\n").append(trackingUrl).append("\n");
        }
        sb.append("\nThank you for shopping with us!\n").append(storeName);
        return sb.toString();
    }

    static String buildCancellationTextMessage(
            PurchaseOrder order,
            User customer,
            String storeName,
            String supportEmail,
            String refundTimelinePolicy) {
        String orderNum = order.getOrderNumber() != null ? order.getOrderNumber() : String.valueOf(order.getId());
        RefundView refund = resolveRefundView(order, refundTimelinePolicy);
        StringBuilder sb = new StringBuilder();
        sb.append("Hello ").append(resolveCustomerName(order, customer)).append(",\n\n");
        sb.append("Your order #").append(orderNum).append(" has been successfully cancelled.\n\n");
        sb.append("Cancellation Details:\n");
        sb.append("- Order ID: #").append(orderNum).append("\n");
        sb.append("- Cancellation Date: ").append(formatDate(order.getCancelledAt() != null ? order.getCancelledAt() : order.getUpdatedAt())).append("\n");
        sb.append("- Products: ").append(formatItemsSummary(order)).append("\n");
        sb.append("- Total Amount: ").append(formatCurrency(order.getTotalAmount())).append("\n");
        if (notBlank(order.getCancellationReason())) {
            sb.append("- Cancellation Reason: ").append(order.getCancellationReason().trim()).append("\n");
        }
        sb.append("\nPayment Method: ").append(formatPaymentMethodLabel(order.getPaymentMethod())).append("\n");
        sb.append("Refund Status: ").append(refund.statusLabel());
        if (refund.applicable() && notBlank(refund.amountFormatted())) {
            sb.append(" (").append(refund.amountFormatted()).append(")");
        }
        if (notBlank(refund.timeline())) {
            sb.append("\nExpected Refund Timeline: ").append(refund.timeline());
        }
        sb.append("\n\nFor further assistance, please contact our support team");
        if (notBlank(supportEmail)) sb.append(" at ").append(supportEmail);
        sb.append(".\n\nThank you,\n").append(storeName);
        return sb.toString();
    }

    private static boolean notBlank(String s) {
        return s != null && !s.isBlank();
    }

    private static final class StreamUtils {
        static String joinNonEmpty(String delimiter, String... vals) {
            return Arrays.stream(vals)
                    .filter(v -> v != null && !v.isBlank())
                    .map(String::trim)
                    .collect(Collectors.joining(delimiter));
        }
    }
}
