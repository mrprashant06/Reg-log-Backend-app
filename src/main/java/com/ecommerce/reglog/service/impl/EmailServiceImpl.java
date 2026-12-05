package com.ecommerce.reglog.service.impl;

import com.ecommerce.reglog.service.EmailService;
import com.ecommerce.reglog.util.ValidationUtils;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.nio.charset.StandardCharsets;
import java.util.Map;

@Service
public class EmailServiceImpl implements EmailService {

    private static final Logger logger = LoggerFactory.getLogger(EmailServiceImpl.class);

    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;
    private HttpsEmailRelay httpsEmailRelay;

    @Autowired(required = false)
    public void setHttpsEmailRelay(HttpsEmailRelay httpsEmailRelay) {
        this.httpsEmailRelay = httpsEmailRelay;
    }

    @Value("${app.client.frontend-url:http://localhost:5173}")
    private String frontendUrl;

    @Value("${spring.mail.host:}")
    private String mailHost;

    @Value("${spring.mail.username:}")
    private String mailUsername;

    @Value("${spring.mail.password:}")
    private String mailPassword;

    @Value("${notification.email.from-address:${MAIL_USERNAME:concierge@vastra-atelier.com}}")
    private String fromEmail;

    @Value("${notification.email.from-name:VASTRA Atelier}")
    private String fromName;

    @Value("${notification.store-name:VASTRA}")
    private String storeName;

    @Value("${notification.support-email:concierge@vastra-atelier.com}")
    private String supportEmail;

    @Value("${notification.support-phone:+91 80 4920 1800}")
    private String supportPhone;

    // Optional JavaMailSender: if mail properties are not provided, Spring won't fail startup
    @Autowired
    public EmailServiceImpl(
            @Autowired(required = false) JavaMailSender mailSender,
            @Autowired(required = false) TemplateEngine templateEngine) {
        this.mailSender = mailSender;
        this.templateEngine = templateEngine;
    }

    @Override
    public void sendOtpEmail(String toEmail, String recipientName, String otpCode, String purpose, int expiryMinutes) {
        if (!ValidationUtils.isValidEmail(toEmail)) {
            throw new IllegalArgumentException("Please enter a valid email address to receive your OTP code.");
        }

        boolean usingRelay = httpsEmailRelay != null && httpsEmailRelay.isActive();
        if (!usingRelay && (mailSender == null || mailHost == null || mailHost.isBlank()
                || mailUsername == null || mailUsername.isBlank()
                || "your-email@gmail.com".equalsIgnoreCase(mailUsername.trim())
                || (mailPassword != null && ("your-app-password".equalsIgnoreCase(mailPassword.trim()) || "abcdefghijklmnop".equalsIgnoreCase(mailPassword.trim()))))) {
            throw new IllegalStateException(
                    "SMTP email server is not configured (set MAIL_USERNAME & MAIL_PASSWORD, or EMAIL_PROVIDER=resend/brevo with EMAIL_API_KEY)."
            );
        }

        String normalizedPurpose = purpose != null ? purpose.trim().toUpperCase() : "VERIFICATION";
        String safeName = (recipientName != null && !recipientName.isBlank()) ? recipientName.trim() : "Member";
        int validMinutes = expiryMinutes > 0 ? expiryMinutes : 5;

        String badgeText;
        String badgeBgColor;
        String badgeTextColor;
        String subject;
        String leadText;

        switch (normalizedPurpose) {
            case "PASSWORD_RESET", "RESET_PASSWORD" -> {
                badgeText = "PASSWORD RESET CODE";
                badgeBgColor = "#FEF3C7";
                badgeTextColor = "#92400E";
                subject = storeName + " Password Reset Verification Code";
                leadText = "We received a request to reset your " + storeName + " account password. Use the 6-digit code below to proceed.";
            }
            case "LOGIN" -> {
                badgeText = "SIGN-IN VERIFICATION CODE";
                badgeBgColor = "#EEF2FF";
                badgeTextColor = "#3730A3";
                subject = storeName + " Sign-In Verification Code";
                leadText = "Use the 6-digit one-time passcode below to sign in securely to your " + storeName + " account.";
            }
            default -> {
                badgeText = "ACCOUNT VERIFICATION CODE";
                badgeBgColor = "#ECFDF5";
                badgeTextColor = "#065F46";
                subject = storeName + " Registration Verification Code";
                leadText = "Welcome to " + storeName + ". Enter the 6-digit verification code below to verify your email address.";
            }
        }

        String plainText = """
                Hello %s,

                %s

                Your 6-digit OTP code: %s
                This code expires in %d minutes.

                For your account safety, never share this code with anyone. If you did not request this, you can safely ignore this email.

                %s Concierge (%s)
                """.formatted(safeName, leadText, otpCode, validMinutes, storeName, supportEmail);

        String htmlBody;
        if (templateEngine != null) {
            Context ctx = new Context();
            ctx.setVariables(Map.ofEntries(
                    Map.entry("storeName", storeName),
                    Map.entry("subject", subject),
                    Map.entry("badgeText", badgeText),
                    Map.entry("badgeBgColor", badgeBgColor),
                    Map.entry("badgeTextColor", badgeTextColor),
                    Map.entry("recipientName", safeName),
                    Map.entry("leadText", leadText),
                    Map.entry("otpCode", otpCode),
                    Map.entry("expiryMinutes", validMinutes),
                    Map.entry("supportEmail", supportEmail),
                    Map.entry("supportPhone", supportPhone != null ? supportPhone : "")
            ));
            htmlBody = templateEngine.process("email/otp-verification", ctx);
        } else {
            htmlBody = "<p>Hello " + safeName + ",</p><p>" + leadText + "</p><h2>" + otpCode + "</h2><p>Valid for " + validMinutes + " minutes.</p>";
        }

        if (usingRelay) {
            HttpsEmailRelay.RelayResult res = httpsEmailRelay.send(
                    resolveSenderAddress(),
                    fromName,
                    toEmail.trim(),
                    subject,
                    plainText,
                    htmlBody
            );
            if (!res.success()) {
                throw new IllegalStateException("Unable to deliver OTP email to " + toEmail + ": " + res.errorMessage());
            }
            return;
        }

        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, StandardCharsets.UTF_8.name());

            String resolvedFrom = resolveSenderAddress();
            if (ValidationUtils.isValidEmail(resolvedFrom)) {
                helper.setFrom(new InternetAddress(resolvedFrom, fromName != null ? fromName : storeName, StandardCharsets.UTF_8.name()));
            }
            helper.setTo(toEmail.trim());
            helper.setSubject(subject);
            helper.setText(plainText, htmlBody);

            mailSender.send(mimeMessage);
            logger.info("Sent {} OTP email successfully to {}", normalizedPurpose, toEmail);
        } catch (Exception ex) {
            String errMsg = ex.getMessage() != null ? ex.getMessage() : ex.getClass().getSimpleName();
            logger.error("Failed to send {} OTP email to {}: {}", normalizedPurpose, toEmail, errMsg);
            throw new IllegalStateException("Unable to deliver OTP email to " + toEmail + ": " + errMsg, ex);
        }
    }

    @Override
    public void sendPasswordResetEmail(String toEmail, String resetToken) {
        String resetUrl = frontendUrl + "/reset-password?token=" + resetToken;
        String subject = "Password Reset Request - " + storeName;
        String messageBody = """
                Hello,
                
                You have requested to reset your password for your %s account.
                Please click the link below to set a new password (valid for 15 minutes):
                
                %s
                
                If you did not request this password reset, please ignore this email or contact support immediately.
                
                Warm regards,
                %s Security Team
                """.formatted(storeName, resetUrl, storeName);

        if (mailSender != null && mailHost != null && !mailHost.isBlank()) {
            try {
                SimpleMailMessage message = new SimpleMailMessage();
                String resolvedFrom = resolveSenderAddress();
                if (ValidationUtils.isValidEmail(resolvedFrom)) {
                    message.setFrom(resolvedFrom);
                }
                message.setTo(toEmail);
                message.setSubject(subject);
                message.setText(messageBody);
                mailSender.send(message);
                logger.info("Password reset email successfully dispatched to: {}", toEmail);
                return;
            } catch (Exception ex) {
                logger.warn("Could not dispatch password reset email via SMTP: {}", ex.getMessage());
            }
        }

        logger.info("Password reset email skipped (SMTP unconfigured or failed) for {}", toEmail);
    }

    @Override
    public void sendWelcomeEmail(String toEmail, String firstName) {
        String subject = "Welcome to " + storeName + "!";
        String messageBody = """
                Hello %s,
                
                Thank you for registering an account with %s!
                You can now log in, browse our catalog, and track your orders.
                
                Warm regards,
                %s Concierge Team
                """.formatted(firstName, storeName, storeName);

        if (mailSender != null && mailHost != null && !mailHost.isBlank()) {
            try {
                SimpleMailMessage message = new SimpleMailMessage();
                String resolvedFrom = resolveSenderAddress();
                if (ValidationUtils.isValidEmail(resolvedFrom)) {
                    message.setFrom(resolvedFrom);
                }
                message.setTo(toEmail);
                message.setSubject(subject);
                message.setText(messageBody);
                mailSender.send(message);
                logger.info("Welcome email sent to: {}", toEmail);
                return;
            } catch (Exception ex) {
                logger.warn("Could not dispatch welcome email via SMTP: {}", ex.getMessage());
            }
        }

        logger.info("Welcome email skipped (SMTP unconfigured or failed) for {}", toEmail);
    }

    private String resolveSenderAddress() {
        if (ValidationUtils.isValidEmail(mailUsername)) {
            return mailUsername.trim();
        }
        return ValidationUtils.isValidEmail(fromEmail) ? fromEmail.trim() : supportEmail;
    }
}
