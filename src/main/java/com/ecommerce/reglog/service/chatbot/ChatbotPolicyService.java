package com.ecommerce.reglog.service.chatbot;

import com.ecommerce.reglog.dto.response.ChatResponse.QuickAction;
import com.ecommerce.reglog.entity.AdminPromotion;
import com.ecommerce.reglog.entity.AdminSetting;
import com.ecommerce.reglog.repository.AdminPromotionRepository;
import com.ecommerce.reglog.repository.AdminSettingRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Grounds shipping, return/exchange, refund, garment care, size guidance,
 * and legal/support answers in live AdminSetting and AdminPromotion store data.
 */
@Service
public class ChatbotPolicyService {

    private final AdminSettingRepository settingRepository;
    private final AdminPromotionRepository promotionRepository;

    public ChatbotPolicyService(AdminSettingRepository settingRepository, AdminPromotionRepository promotionRepository) {
        this.settingRepository = settingRepository;
        this.promotionRepository = promotionRepository;
    }

    public Map<String, String> loadSettingsMap() {
        Map<String, String> map = new LinkedHashMap<>();
        try {
            List<AdminSetting> all = settingRepository.findAll();
            if (all != null) {
                for (AdminSetting s : all) {
                    if (s.getSettingKey() != null && s.getSettingValue() != null) {
                        map.put(s.getSettingKey(), s.getSettingValue());
                    }
                }
            }
        } catch (Exception ignored) {}
        return map;
    }

    public List<AdminPromotion> loadActivePromotions() {
        try {
            LocalDate today = LocalDate.now();
            List<AdminPromotion> all = promotionRepository.findAllByOrderByCreatedAtDesc();
            if (all == null) return Collections.emptyList();
            return all.stream()
                    .filter(p -> Boolean.TRUE.equals(p.getIsActive()))
                    .filter(p -> p.getExpiresAt() == null || !p.getExpiresAt().isBefore(today))
                    .collect(Collectors.toList());
        } catch (Exception ignored) {
            return Collections.emptyList();
        }
    }

    public ChatbotDomainResult handlePolicyQuery(
            String rawMessage,
            Map<String, String> settings,
            List<AdminPromotion> promos,
            String defaultSupportEmail,
            String supportPhone,
            String refundTimelinePolicy,
            boolean authenticated) {

        String lower = rawMessage != null ? rawMessage.toLowerCase(Locale.ENGLISH) : "";
        String freeShip = settings.getOrDefault("freeShippingThreshold", "999");
        String shipFee = settings.getOrDefault("standardShippingFee", "99");
        String returnDays = settings.getOrDefault("returnWindowDays", "15");
        String mail = settings.getOrDefault("supportEmail", defaultSupportEmail);

        StringBuilder reply = new StringBuilder();
        if (lower.contains("size guide") || lower.contains("sizing") || lower.contains("measurement")) {
            reply.append("VASTRA Sizing & Fit Guidance:\n")
                    .append("• Tops & Blazers: XS (82–86 cm chest), S (86–90), M (90–94), L (94–98), XL (98–104). Check the Size Guide button on any product page.\n")
                    .append("• Save your measurements once under Profile → Sartorial Size Passport.");
        } else if (lower.contains("care") || lower.contains("wash") || lower.contains("fabric")) {
            reply.append("VASTRA Garment Care:\n")
                    .append("• Natural fibers (merino wool, mulberry silk, fine linen) should be hand-washed cold or dry-cleaned, air-dried flat, and pressed on low reverse heat.");
        } else if (lower.contains("privacy") || lower.contains("terms")) {
            reply.append("Privacy & Terms Summary:\n")
                    .append("• Account sessions use encrypted JWT authentication, PayU handles online card/UPI credentials securely, and your saved addresses/orders stay private to your account.\n")
                    .append("• Support contact: ").append(mail).append(" | ").append(supportPhone);
        } else {
            reply.append("VASTRA Store Policies:\n")
                    .append("• Shipping: Free above ₹").append(freeShip).append(", otherwise ₹").append(shipFee).append(" standard fee (2–4 business days).\n")
                    .append("• Payments: PayU Online (Cards/UPI/NetBanking) & Cash on Delivery (COD).\n")
                    .append("• Returns & Exchanges: ").append(returnDays).append("-day return window in original unworn condition with tags intact.\n")
                    .append("• PayU Refunds: ").append(refundTimelinePolicy).append(".\n")
                    .append("• Support: ").append(mail).append(" | ").append(supportPhone);
            if (!promos.isEmpty()) {
                reply.append("\n• Active coupon code: ").append(promos.get(0).getCode());
            }
        }

        String context = buildFullPolicyContext(settings, promos, mail, supportPhone, refundTimelinePolicy);
        List<QuickAction> actions = new ArrayList<>();
        actions.add(new QuickAction("Browse Sale", "CHAT_ACTION", "CHECK_SALE"));
        actions.add(new QuickAction(authenticated ? "My Profile & Care" : "Account Login", "ROUTE", authenticated ? "/profile" : "/login"));
        return ChatbotDomainResult.textOnly("POLICY", context, reply.toString(), actions);
    }

    public String buildFullPolicyContext(
            Map<String, String> settings,
            List<AdminPromotion> promos,
            String supportEmail,
            String supportPhone,
            String refundTimelinePolicy) {

        String freeShip = settings.getOrDefault("freeShippingThreshold", "999");
        String shipFee = settings.getOrDefault("standardShippingFee", "99");
        String returnDays = settings.getOrDefault("returnWindowDays", "15");
        StringBuilder sb = new StringBuilder()
                .append("Store Policies (Verified):\n")
                .append("- Shipping: Free above ₹").append(freeShip).append(", standard ₹").append(shipFee).append(", delivery 2-4 business days.\n")
                .append("- Returns/Exchanges: ").append(returnDays).append("-day return/exchange window.\n")
                .append("- Payments: PayU Online (Cards, UPI, NetBanking) & Cash on Delivery (COD).\n")
                .append("- Refunds: ").append(refundTimelinePolicy).append(".\n")
                .append("- Garment Care: Cold hand wash or dry clean, no tumble dry.\n")
                .append("- Support Desk: ").append(supportEmail).append(" | ").append(supportPhone).append(" (Mon-Sun 09:00-21:00 IST).\n");
        if (promos != null && !promos.isEmpty()) {
            sb.append("Active Promo Codes:\n");
            for (AdminPromotion p : promos.stream().limit(4).toList()) {
                sb.append("- ").append(p.getCode()).append(" (")
                        .append(formatAmount(p.getDiscountValue()))
                        .append("PERCENT".equalsIgnoreCase(p.getDiscountType()) ? "% off" : " INR off")
                        .append(", min ₹").append(formatAmount(p.getMinOrder())).append(")\n");
            }
        }
        return sb.toString();
    }

    private String formatAmount(BigDecimal value) {
        if (value == null) return "0";
        return value.stripTrailingZeros().scale() <= 0
                ? String.valueOf(value.longValue())
                : value.toPlainString();
    }
}
