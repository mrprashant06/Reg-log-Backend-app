package com.ecommerce.reglog.service.impl;

import com.ecommerce.reglog.entity.PurchaseOrder;
import com.ecommerce.reglog.entity.User;
import com.ecommerce.reglog.enums.NotificationType;
import com.ecommerce.reglog.service.EmailNotificationService;
import com.ecommerce.reglog.service.NotificationDeliveryResult;
import com.ecommerce.reglog.util.ValidationUtils;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.nio.charset.StandardCharsets;
import java.util.Map;

/**
 * Sends responsive HTML + plain-text transactional order emails via Spring Boot SMTP & Thymeleaf.
 * Uses real SMTP responses and never fabricates successful delivery statuses.
 */
@Service
public class EmailNotificationServiceImpl implements EmailNotificationService {

    private static final Logger logger = LoggerFactory.getLogger(EmailNotificationServiceImpl.class);

    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;
    private HttpsEmailRelay httpsEmailRelay;

    @Autowired(required = false)
    public void setHttpsEmailRelay(HttpsEmailRelay httpsEmailRelay) {
        this.httpsEmailRelay = httpsEmailRelay;
    }

    @Value("${notification.email.enabled:true}")
    private boolean emailEnabled;

    @Value("${spring.mail.host:}")
    private String mailHost;

    @Value("${spring.mail.username:}")
    private String mailUsername;

    @Value("${spring.mail.password:}")
    private String mailPassword;

    @Value("${notification.email.from-address:concierge@vastra-atelier.com}")
    private String fromAddress;

    @Value("${notification.email.from-name:VASTRA Atelier}")
    private String fromName;

    @Value("${notification.store-name:VASTRA}")
    private String storeName;

    @Value("${notification.support-email:concierge@vastra-atelier.com}")
    private String supportEmail;

    @Value("${notification.support-phone:+91 80 4920 1800}")
    private String supportPhone;

    @Value("${notification.tracking-base-url:http://localhost:5173}")
    private String trackingBaseUrl;

    @Value("${notification.refund-timeline-policy:}")
    private String refundTimelinePolicy;

    public EmailNotificationServiceImpl(
            @Autowired(required = false) JavaMailSender mailSender,
            TemplateEngine templateEngine) {
        this.mailSender = mailSender;
        this.templateEngine = templateEngine;
    }

    @Override
    public NotificationDeliveryResult sendOrderNotificationEmail(PurchaseOrder order, User customer, NotificationType type) {
        String templateName;
        Map<String, Object> vars;
        String plainText;
        String trackingUrl = OrderNotificationFormatter.buildTrackingUrl(trackingBaseUrl, order);

        switch (type) {
            case ORDER_CANCELLATION -> {
                templateName = "email/order-cancellation";
                vars = OrderNotificationFormatter.buildCancellationTemplateVars(order, customer, storeName, supportEmail, supportPhone, trackingBaseUrl, refundTimelinePolicy);
                plainText = OrderNotificationFormatter.buildCancellationTextMessage(order, customer, storeName, supportEmail, refundTimelinePolicy);
            }
            case ORDER_SHIPPED, ORDER_OUT_FOR_DELIVERY, ORDER_DELIVERED -> {
                templateName = "email/order-status-update";
                vars = OrderNotificationFormatter.buildStatusUpdateTemplateVars(type, order, customer, storeName, supportEmail, supportPhone, trackingBaseUrl);
                plainText = OrderNotificationFormatter.buildStatusUpdateTextMessage(type, order, customer, storeName, trackingUrl);
            }
            default -> {
                templateName = "email/order-confirmation";
                vars = OrderNotificationFormatter.buildConfirmationTemplateVars(order, customer, storeName, supportEmail, supportPhone, trackingBaseUrl);
                plainText = OrderNotificationFormatter.buildConfirmationTextMessage(order, customer, storeName, trackingUrl);
            }
        }

        String subject = (String) vars.get("subject");

        if (!emailEnabled) {
            return NotificationDeliveryResult.failed("Email notifications are disabled (notification.email.enabled=false)", subject, plainText, false);
        }

        String recipientEmail = OrderNotificationFormatter.resolveRecipientEmail(order, customer);
        if (!ValidationUtils.isValidEmail(recipientEmail)) {
            return NotificationDeliveryResult.failed("Invalid or missing customer email address: '" + recipientEmail + "'", subject, plainText, false);
        }

        boolean usingRelay = httpsEmailRelay != null && httpsEmailRelay.isActive();
        if (!usingRelay && (mailSender == null || mailHost == null || mailHost.isBlank())) {
            return NotificationDeliveryResult.failed("SMTP mail server is not configured (MAIL_HOST missing)", subject, plainText, true);
        }

        try {
            Context ctx = new Context();
            ctx.setVariables(vars);
            String htmlBody = templateEngine.process(templateName, ctx);

            if (usingRelay) {
                HttpsEmailRelay.RelayResult relay = httpsEmailRelay.send(fromAddress, fromName, recipientEmail, subject, plainText, htmlBody);
                return relay.success()
                        ? NotificationDeliveryResult.sent(relay.messageId(), subject, plainText)
                        : NotificationDeliveryResult.failed(truncate(relay.errorMessage(), 550), subject, plainText, relay.retryable());
            }

            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, StandardCharsets.UTF_8.name());

            if (ValidationUtils.isValidEmail(fromAddress)) {
                helper.setFrom(new InternetAddress(fromAddress, fromName != null ? fromName : storeName, StandardCharsets.UTF_8.name()));
            }
            helper.setTo(recipientEmail);
            helper.setSubject(subject);
            helper.setText(plainText, htmlBody);

            mailSender.send(mimeMessage);
            String providerMsgId = mimeMessage.getMessageID();
            logger.info("Sent {} email for Order #{} to {} (Message-ID: {})", type, order.getOrderNumber(), recipientEmail, providerMsgId);

            return NotificationDeliveryResult.sent(
                    providerMsgId != null ? providerMsgId : "smtp-accepted-" + order.getId(),
                    subject,
                    plainText
            );
        } catch (Exception ex) {
            String errMsg = ex.getMessage() != null ? ex.getMessage() : ex.getClass().getSimpleName();
            logger.error("SMTP delivery failed for Order #{} to {}: {}", order.getOrderNumber(), recipientEmail, errMsg);
            return NotificationDeliveryResult.failed(truncate(errMsg, 550), subject, plainText, true);
        }
    }

    @Override
    public Map<String, Object> getChannelDiagnostics() {
        boolean usingRelay = httpsEmailRelay != null && httpsEmailRelay.isActive();
        java.util.List<String> missing = new java.util.ArrayList<>();
        if (!usingRelay) {
            if (mailHost == null || mailHost.isBlank()) missing.add("MAIL_HOST");
            if (mailUsername == null || mailUsername.isBlank()) missing.add("MAIL_USERNAME");
            if (mailPassword == null || mailPassword.isBlank()) missing.add("MAIL_PASSWORD");
            if (mailSender == null) missing.add("JavaMailSender");
        }
        boolean configured = emailEnabled && (usingRelay || (mailSender != null && mailHost != null && !mailHost.isBlank()));

        Map<String, Object> out = new java.util.LinkedHashMap<>();
        out.put("enabled", emailEnabled);
        out.put("configured", configured);
        out.put("provider", usingRelay ? httpsEmailRelay.getProviderName() : "smtp");
        out.put("host", mailHost != null && !mailHost.isBlank() ? mailHost : null);
        out.put("fromAddress", fromAddress);
        out.put("missingFields", missing);
        return out;
    }

    private String truncate(String s, int max) {
        return (s != null && s.length() > max) ? s.substring(0, max) : s;
    }
}
