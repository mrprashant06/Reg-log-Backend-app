package com.ecommerce.reglog.service.chatbot;

import com.ecommerce.reglog.dto.response.ChatResponse.QuickAction;
import com.ecommerce.reglog.entity.User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Provides account, OTP, password recovery, and profile guidance while ensuring
 * credentials or OTP codes are never requested or forwarded externally.
 */
@Service
public class ChatbotAccountService {

    private static final Pattern OTP_OR_PIN_SENSITIVE = Pattern.compile("\\b\\d{6}\\b");

    public ChatbotDomainResult handleAccountQuery(User customer, String rawMessage) {
        String lower = rawMessage != null ? rawMessage.toLowerCase(Locale.ENGLISH) : "";
        boolean authenticated = customer != null;

        StringBuilder reply = new StringBuilder();
        if (lower.contains("otp") || lower.contains("not arriving") || lower.contains("not coming")) {
            reply.append("OTP Help (never share your OTP or password here):\n")
                    .append("• Email OTP: Check your Spam/Promotions folder and confirm your email address is typed accurately. After 60 seconds, tap Resend OTP on Login or Signup.\n")
                    .append("• WhatsApp OTP: Enter your 10-digit mobile number (+91) if WhatsApp OTP is enabled.");
        } else if (lower.contains("forgot") || lower.contains("reset")) {
            reply.append("To reset your password safely, open the Forgot Password page, request a 6-digit OTP via Email or WhatsApp, verify it, and set a new password (never type passwords or OTPs into chat).");
        } else if (lower.contains("profile") || lower.contains("update")) {
            reply.append("Open My Profile to update your Sartorial Size Passport, manage delivery addresses, change notification preferences, or update your password.");
        } else if (authenticated) {
            reply.append("You are signed in as ").append(customer.getFullName())
                    .append(". Open My Profile for addresses, notification settings, and password updates, or check your orders.");
        } else {
            reply.append("You can sign in on the Login page using Password, Email OTP, or WhatsApp OTP, create a new account on Sign Up, or reset your password on Forgot Password.");
        }

        List<QuickAction> actions = authenticated
                ? List.of(
                        new QuickAction("My Profile", "ROUTE", "/profile"),
                        new QuickAction("Show My Orders", "CHAT_ACTION", "SHOW_ORDERS"),
                        new QuickAction("Forgot Password", "ROUTE", "/forgot-password")
                )
                : List.of(
                        new QuickAction("Account Login", "ROUTE", "/login"),
                        new QuickAction("Sign Up", "ROUTE", "/signup"),
                        new QuickAction("Forgot Password", "ROUTE", "/forgot-password")
                );

        return ChatbotDomainResult.textOnly("ACCOUNT", reply.toString(), reply.toString(), actions);
    }

    /**
     * Strips accidental sensitive tokens or OTP codes before external model invocation
     * while preserving harmless 6-digit delivery PIN codes.
     */
    public String sanitizeUserTextForLlm(String text) {
        if (text == null) return "";
        String cleaned = text.replaceAll("(?i)(password|passphrase|otp|secret|token)\\s*[:=]?\\s*\\S+", "$1: [REDACTED]");
        if (cleaned.toLowerCase(Locale.ENGLISH).matches(".*\\b(otp|verification\\s+code|passcode)\\b.*")) {
            cleaned = OTP_OR_PIN_SENSITIVE.matcher(cleaned).replaceAll("[OTP_REDACTED]");
        }
        return cleaned;
    }
}
