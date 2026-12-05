package com.ecommerce.reglog.service.impl;

import com.ecommerce.reglog.entity.PurchaseOrder;
import com.ecommerce.reglog.entity.User;
import com.ecommerce.reglog.enums.NotificationType;
import com.ecommerce.reglog.service.NotificationDeliveryResult;
import com.ecommerce.reglog.service.WhatsAppNotificationService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.*;

/**
 * Sends official WhatsApp Business Cloud API template notifications via Meta Graph API.
 * Strictly honors customer opt-in preferences, validates country-coded phone numbers, and logs real provider IDs/errors.
 */
@Service
public class WhatsAppNotificationServiceImpl implements WhatsAppNotificationService {

    private static final Logger logger = LoggerFactory.getLogger(WhatsAppNotificationServiceImpl.class);

    private final ObjectMapper objectMapper;
    private final HttpClient httpClient;

    @Value("${notification.whatsapp.enabled:false}")
    private boolean whatsappEnabled;

    @Value("${notification.whatsapp.api-version:v20.0}")
    private String apiVersion;

    @Value("${notification.whatsapp.base-url:https://graph.facebook.com}")
    private String baseUrl;

    @Value("${notification.whatsapp.phone-number-id:}")
    private String phoneNumberId;

    @Value("${notification.whatsapp.access-token:}")
    private String accessToken;

    @Value("${notification.whatsapp.default-country-code:91}")
    private String defaultCountryCode;

    @Value("${notification.whatsapp.template-order-confirm:order_confirmation}")
    private String confirmTemplateName;

    @Value("${notification.whatsapp.template-order-shipped:order_shipped}")
    private String shippedTemplateName;

    @Value("${notification.whatsapp.template-order-out-for-delivery:order_out_for_delivery}")
    private String outForDeliveryTemplateName;

    @Value("${notification.whatsapp.template-order-delivered:order_delivered}")
    private String deliveredTemplateName;

    @Value("${notification.whatsapp.template-order-cancel:order_cancellation}")
    private String cancelTemplateName;

    @Value("${notification.whatsapp.template-otp:otp_verification}")
    private String otpTemplateName;

    @Value("${notification.whatsapp.otp-mode:template}")
    private String otpMode;

    @Value("${notification.whatsapp.template-language:en}")
    private String templateLanguage;

    @Value("${notification.store-name:VASTRA}")
    private String storeName;

    @Value("${notification.support-email:concierge@vastra-atelier.com}")
    private String supportEmail;

    @Value("${notification.tracking-base-url:http://localhost:5173}")
    private String trackingBaseUrl;

    @Value("${notification.refund-timeline-policy:}")
    private String refundTimelinePolicy;

    public WhatsAppNotificationServiceImpl(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
    }

    @Override
    public NotificationDeliveryResult sendOrderNotificationWhatsApp(PurchaseOrder order, User customer, NotificationType type) {
        String trackingUrl = OrderNotificationFormatter.buildTrackingUrl(trackingBaseUrl, order);
        String messagePreview = resolvePreviewMessage(type, order, customer, trackingUrl);
        String subject = resolveSubjectPrefix(type) + (order.getOrderNumber() != null ? order.getOrderNumber() : order.getId());

        if (!whatsappEnabled) {
            return NotificationDeliveryResult.failed("WhatsApp notifications disabled (WHATSAPP_ENABLED=false)", subject, messagePreview, false);
        }

        if (customer != null && Boolean.FALSE.equals(customer.getWhatsappOrderUpdatesOptIn())) {
            return NotificationDeliveryResult.failed("Customer opted out of WhatsApp order notifications", subject, messagePreview, false);
        }

        String rawPhone = OrderNotificationFormatter.resolveRawMobile(order, customer);
        String e164Digits = OrderNotificationFormatter.normalizeWhatsAppDigits(rawPhone, defaultCountryCode);
        if (e164Digits == null) {
            return NotificationDeliveryResult.failed("Invalid or missing customer mobile/WhatsApp number: '" + rawPhone + "'", subject, messagePreview, false);
        }

        if (phoneNumberId == null || phoneNumberId.isBlank() || accessToken == null || accessToken.isBlank()) {
            return NotificationDeliveryResult.failed("WhatsApp Cloud API credentials missing (WHATSAPP_PHONE_NUMBER_ID / WHATSAPP_ACCESS_TOKEN)", subject, messagePreview, true);
        }

        Map<String, Object> payload = buildTemplatePayload(e164Digits, order, customer, type, trackingUrl);
        GraphSendOutcome outcome = postGraphApiMessage(payload);
        if (outcome.success()) {
            logger.info("Sent {} WhatsApp template for Order #{} to +{} (wamid: {})", type, order.getOrderNumber(), e164Digits, outcome.messageId());
            return NotificationDeliveryResult.sent(
                    !outcome.messageId().isBlank() ? outcome.messageId() : "whatsapp-accepted-" + order.getId(),
                    subject,
                    messagePreview
            );
        }
        logger.error("WhatsApp delivery failed for {} Order #{}: {}", type, order.getOrderNumber(), outcome.errorMessage());
        return NotificationDeliveryResult.failed(truncate(outcome.errorMessage(), 550), subject, messagePreview, outcome.retryable());
    }

    @Override
    public void sendOtpWhatsApp(String rawPhone, String recipientName, String otpCode, String purpose, int expiryMinutes) {
        String e164Digits = OrderNotificationFormatter.normalizeWhatsAppDigits(rawPhone, defaultCountryCode);
        if (e164Digits == null) {
            throw new IllegalArgumentException("Please enter a valid 10-digit mobile or WhatsApp number.");
        }

        if (!whatsappEnabled || phoneNumberId == null || phoneNumberId.isBlank() || accessToken == null || accessToken.isBlank()) {
            throw new IllegalStateException(
                    "WhatsApp OTP service is not configured (set WHATSAPP_ENABLED=true, WHATSAPP_PHONE_NUMBER_ID, and WHATSAPP_ACCESS_TOKEN in backend .env)."
            );
        }

        String safeName = (recipientName != null && !recipientName.isBlank()) ? recipientName.trim() : "Member";
        int validMinutes = expiryMinutes > 0 ? expiryMinutes : 5;
        String normalizedPurpose = purpose != null ? purpose.trim().toUpperCase() : "VERIFICATION";
        String actionLabel = switch (normalizedPurpose) {
            case "PASSWORD_RESET", "RESET_PASSWORD" -> "password reset";
            case "LOGIN" -> "sign-in";
            default -> "account verification";
        };

        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("messaging_product", "whatsapp");
        payload.put("recipient_type", "individual");
        payload.put("to", e164Digits);

        if ("text".equalsIgnoreCase(otpMode) || otpTemplateName == null || otpTemplateName.isBlank()) {
            String bodyText = """
                    Hello %s,

                    Your %s %s OTP code is: *%s*
                    This code expires in %d minutes.

                    Never share this verification code with anyone.
                    """.formatted(safeName, storeName, actionLabel, otpCode, validMinutes);
            payload.put("type", "text");
            payload.put("text", Map.of("preview_url", false, "body", bodyText));
        } else {
            Map<String, Object> bodyComponent = new LinkedHashMap<>();
            bodyComponent.put("type", "body");
            bodyComponent.put("parameters", List.of(textParam(otpCode)));

            Map<String, Object> template = new LinkedHashMap<>();
            template.put("name", otpTemplateName.trim());
            template.put("language", Map.of("code", templateLanguage != null && !templateLanguage.isBlank() ? templateLanguage : "en"));
            template.put("components", List.of(bodyComponent));

            payload.put("type", "template");
            payload.put("template", template);
        }

        GraphSendOutcome outcome = postGraphApiMessage(payload);
        if (!outcome.success()) {
            logger.error("WhatsApp OTP delivery failed for +{}: {}", e164Digits, outcome.errorMessage());
            throw new IllegalStateException("Unable to deliver WhatsApp OTP to +" + e164Digits + ": " + outcome.errorMessage());
        }
        logger.info("Sent {} WhatsApp OTP to +{} (wamid: {})", normalizedPurpose, e164Digits, outcome.messageId());
    }

    private record GraphSendOutcome(boolean success, String messageId, String errorMessage, boolean retryable) {}

    private GraphSendOutcome postGraphApiMessage(Map<String, Object> payload) {
        try {
            String endpoint = cleanBaseUrl(baseUrl) + "/" + apiVersion + "/" + phoneNumberId.trim() + "/messages";
            String jsonBody = objectMapper.writeValueAsString(payload);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(endpoint))
                    .timeout(Duration.ofSeconds(15))
                    .header("Authorization", "Bearer " + accessToken.trim())
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            int status = response.statusCode();
            JsonNode json = objectMapper.readTree(response.body() != null ? response.body() : "{}");

            if (status >= 200 && status < 300) {
                String wamid = json.path("messages").isArray() && !json.path("messages").isEmpty()
                        ? json.path("messages").get(0).path("id").asText("")
                        : "";
                return new GraphSendOutcome(true, wamid != null ? wamid : "", null, false);
            }

            String errMsg = json.path("error").path("message").asText();
            if (errMsg == null || errMsg.isBlank()) {
                errMsg = "WhatsApp Graph API HTTP " + status + ": " + response.body();
            }
            boolean retryable = status >= 500 || status == 429;
            return new GraphSendOutcome(false, "", errMsg, retryable);
        } catch (Exception ex) {
            String errMsg = ex.getMessage() != null ? ex.getMessage() : ex.getClass().getSimpleName();
            return new GraphSendOutcome(false, "", errMsg, true);
        }
    }

    private String resolvePreviewMessage(NotificationType type, PurchaseOrder order, User customer, String trackingUrl) {
        return switch (type) {
            case ORDER_CANCELLATION -> OrderNotificationFormatter.buildCancellationTextMessage(order, customer, storeName, supportEmail, refundTimelinePolicy);
            case ORDER_SHIPPED, ORDER_OUT_FOR_DELIVERY, ORDER_DELIVERED -> OrderNotificationFormatter.buildStatusUpdateTextMessage(type, order, customer, storeName, trackingUrl);
            default -> OrderNotificationFormatter.buildConfirmationTextMessage(order, customer, storeName, trackingUrl);
        };
    }

    private String resolveSubjectPrefix(NotificationType type) {
        return switch (type) {
            case ORDER_CANCELLATION -> "WhatsApp: Order Cancelled #";
            case ORDER_SHIPPED -> "WhatsApp: Order Shipped #";
            case ORDER_OUT_FOR_DELIVERY -> "WhatsApp: Out for Delivery #";
            case ORDER_DELIVERED -> "WhatsApp: Order Delivered #";
            default -> "WhatsApp: Order Confirmed #";
        };
    }

    private String resolveTemplateName(NotificationType type) {
        return switch (type) {
            case ORDER_CANCELLATION -> cancelTemplateName;
            case ORDER_SHIPPED -> shippedTemplateName;
            case ORDER_OUT_FOR_DELIVERY -> outForDeliveryTemplateName;
            case ORDER_DELIVERED -> deliveredTemplateName;
            default -> confirmTemplateName;
        };
    }

    private Map<String, Object> buildTemplatePayload(
            String toDigits,
            PurchaseOrder order,
            User customer,
            NotificationType type,
            String trackingUrl) {

        String customerName = OrderNotificationFormatter.resolveCustomerName(order, customer);
        String orderNum = order.getOrderNumber() != null ? order.getOrderNumber() : String.valueOf(order.getId());
        String items = OrderNotificationFormatter.formatItemsSummary(order);
        String amount = OrderNotificationFormatter.formatCurrency(order.getTotalAmount());
        String paymentMethod = OrderNotificationFormatter.formatPaymentMethodLabel(order.getPaymentMethod());
        String safeTrackUrl = (trackingUrl != null && !trackingUrl.isBlank()) ? trackingUrl : storeName;

        List<Map<String, String>> bodyParams = new ArrayList<>();
        switch (type) {
            case ORDER_CANCELLATION -> {
                // Template params: {{1}} customerName, {{2}} orderId, {{3}} cancellationDate,
                // {{4}} items, {{5}} totalAmount, {{6}} paymentMethod, {{7}} refundStatus
                OrderNotificationFormatter.RefundView refund = OrderNotificationFormatter.resolveRefundView(order, refundTimelinePolicy);
                bodyParams.add(textParam(customerName));
                bodyParams.add(textParam("#" + orderNum));
                bodyParams.add(textParam(OrderNotificationFormatter.formatDate(order.getCancelledAt() != null ? order.getCancelledAt() : order.getUpdatedAt())));
                bodyParams.add(textParam(truncate(items, 200)));
                bodyParams.add(textParam(amount));
                bodyParams.add(textParam(paymentMethod));
                bodyParams.add(textParam(refund.statusLabel()));
            }
            case ORDER_SHIPPED, ORDER_OUT_FOR_DELIVERY, ORDER_DELIVERED -> {
                // Template params: {{1}} customerName, {{2}} orderId, {{3}} statusLabel,
                // {{4}} items, {{5}} totalAmount, {{6}} paymentSummary, {{7}} trackingUrl
                String statusLabel = switch (type) {
                    case ORDER_SHIPPED -> "Shipped";
                    case ORDER_OUT_FOR_DELIVERY -> "Out for Delivery";
                    case ORDER_DELIVERED -> "Delivered";
                    default -> "Updated";
                };
                String paymentSummary = paymentMethod + " (" + OrderNotificationFormatter.formatPaymentStatusLabel(order) + ")";
                bodyParams.add(textParam(customerName));
                bodyParams.add(textParam("#" + orderNum));
                bodyParams.add(textParam(statusLabel));
                bodyParams.add(textParam(truncate(items, 200)));
                bodyParams.add(textParam(amount));
                bodyParams.add(textParam(paymentSummary));
                bodyParams.add(textParam(safeTrackUrl));
            }
            default -> {
                // Template params: {{1}} customerName, {{2}} orderId, {{3}} orderDate, {{4}} items,
                // {{5}} totalAmount, {{6}} paymentMethod, {{7}} paymentStatus, {{8}} trackingUrl
                bodyParams.add(textParam(customerName));
                bodyParams.add(textParam("#" + orderNum));
                bodyParams.add(textParam(OrderNotificationFormatter.formatDate(order.getCreatedAt())));
                bodyParams.add(textParam(truncate(items, 200)));
                bodyParams.add(textParam(amount));
                bodyParams.add(textParam(paymentMethod));
                bodyParams.add(textParam(OrderNotificationFormatter.formatPaymentStatusLabel(order)));
                bodyParams.add(textParam(safeTrackUrl));
            }
        }

        Map<String, Object> bodyComponent = new LinkedHashMap<>();
        bodyComponent.put("type", "body");
        bodyComponent.put("parameters", bodyParams);

        Map<String, Object> template = new LinkedHashMap<>();
        template.put("name", resolveTemplateName(type));
        template.put("language", Map.of("code", templateLanguage != null && !templateLanguage.isBlank() ? templateLanguage : "en"));
        template.put("components", List.of(bodyComponent));

        Map<String, Object> root = new LinkedHashMap<>();
        root.put("messaging_product", "whatsapp");
        root.put("recipient_type", "individual");
        root.put("to", toDigits);
        root.put("type", "template");
        root.put("template", template);
        return root;
    }

    private Map<String, String> textParam(String value) {
        return Map.of("type", "text", "text", value != null && !value.isBlank() ? value : "-");
    }

    @Override
    public Map<String, Object> getChannelDiagnostics() {
        List<String> missing = new ArrayList<>();
        if (!whatsappEnabled) missing.add("WHATSAPP_ENABLED=true");
        if (phoneNumberId == null || phoneNumberId.isBlank()) missing.add("WHATSAPP_PHONE_NUMBER_ID");
        if (accessToken == null || accessToken.isBlank()) missing.add("WHATSAPP_ACCESS_TOKEN");
        boolean configured = whatsappEnabled && phoneNumberId != null && !phoneNumberId.isBlank()
                && accessToken != null && !accessToken.isBlank();

        Map<String, Object> out = new LinkedHashMap<>();
        out.put("enabled", whatsappEnabled);
        out.put("configured", configured);
        out.put("apiVersion", apiVersion);
        out.put("missingFields", missing);
        out.put("templates", List.of(
                confirmTemplateName,
                shippedTemplateName,
                outForDeliveryTemplateName,
                deliveredTemplateName,
                cancelTemplateName
        ));
        return out;
    }

    private String cleanBaseUrl(String raw) {
        if (raw == null || raw.isBlank()) return "https://graph.facebook.com";
        return raw.endsWith("/") ? raw.substring(0, raw.length() - 1) : raw;
    }

    private String truncate(String s, int max) {
        return (s != null && s.length() > max) ? s.substring(0, max) : s;
    }
}
