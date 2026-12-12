package com.ecommerce.reglog.service.impl;

import com.ecommerce.reglog.dto.request.NotificationPreferencesRequest;
import com.ecommerce.reglog.dto.response.OrderResponse;
import com.ecommerce.reglog.entity.*;
import com.ecommerce.reglog.enums.NotificationChannel;
import com.ecommerce.reglog.enums.OrderStatus;
import com.ecommerce.reglog.exception.BadRequestException;
import com.ecommerce.reglog.exception.ResourceNotFoundException;
import com.ecommerce.reglog.repository.*;
import com.ecommerce.reglog.security.JwtTokenProvider;
import com.ecommerce.reglog.security.UserPrincipal;
import com.ecommerce.reglog.service.EmailService;
import com.ecommerce.reglog.service.WhatsAppNotificationService;
import com.ecommerce.reglog.util.ValidationUtils;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.time.Instant;
import java.time.LocalDate;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class AccountService {

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    private static final Pattern CARD_LIKE_PATTERN = Pattern.compile(".*(?:\\d[ -]?){13,19}.*");

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final ProductReviewRepository reviewRepository;
    private final AdminPromotionRepository promotionRepository;
    private final AdminSettingRepository settingRepository;
    private final PaymentRepository paymentRepository;
    private final CustomerPaymentPreferenceRepository paymentPreferenceRepository;
    private final SupportTicketRepository supportTicketRepository;
    private final OtpVerificationRepository otpVerificationRepository;
    private final EmailService emailService;
    private final WhatsAppNotificationService whatsAppNotificationService;
    private final CustomerNotificationService customerNotificationService;
    private final UserSessionService userSessionService;
    private final JwtTokenProvider jwtTokenProvider;
    private final org.springframework.core.env.Environment environment;

    public AccountService(UserRepository userRepository,
                          OrderRepository orderRepository,
                          ProductRepository productRepository,
                          ProductReviewRepository reviewRepository,
                          AdminPromotionRepository promotionRepository,
                          AdminSettingRepository settingRepository,
                          PaymentRepository paymentRepository,
                          CustomerPaymentPreferenceRepository paymentPreferenceRepository,
                          SupportTicketRepository supportTicketRepository,
                          OtpVerificationRepository otpVerificationRepository,
                          EmailService emailService,
                          WhatsAppNotificationService whatsAppNotificationService,
                          CustomerNotificationService customerNotificationService,
                          UserSessionService userSessionService,
                          JwtTokenProvider jwtTokenProvider,
                          org.springframework.core.env.Environment environment) {
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.reviewRepository = reviewRepository;
        this.promotionRepository = promotionRepository;
        this.settingRepository = settingRepository;
        this.paymentRepository = paymentRepository;
        this.paymentPreferenceRepository = paymentPreferenceRepository;
        this.supportTicketRepository = supportTicketRepository;
        this.otpVerificationRepository = otpVerificationRepository;
        this.emailService = emailService;
        this.whatsAppNotificationService = whatsAppNotificationService;
        this.customerNotificationService = customerNotificationService;
        this.userSessionService = userSessionService;
        this.jwtTokenProvider = jwtTokenProvider;
        this.environment = environment;
    }

    // ----------------------------------------------------------------------
    // 1. Verified Email & Mobile Contact Change / Verification
    // ----------------------------------------------------------------------

    @Transactional
    public Map<String, Object> sendContactChangeOtp(Long userId, String typeRaw, String newValueRaw) {
        User user = findUser(userId);
        String type = normalizeContactType(typeRaw);
        String target = newValueRaw != null ? newValueRaw.trim() : "";

        if ("EMAIL".equals(type)) {
            target = target.toLowerCase(Locale.ENGLISH);
            if (!ValidationUtils.isValidEmail(target)) {
                throw new BadRequestException("Please enter a valid email address.");
            }
            if (userRepository.existsByEmailIgnoreCaseAndIdNot(target, userId)) {
                throw new BadRequestException("This email address is already linked to another VASTRA account.");
            }
        } else {
            String normalized = ValidationUtils.normalizeIndianMobile(target);
            if (normalized != null) {
                target = normalized;
            } else {
                String cleaned = ValidationUtils.cleanPhone(target);
                if (!ValidationUtils.isValidPhone(cleaned)) {
                    throw new BadRequestException("Please enter a valid 10-digit Indian mobile number.");
                }
                target = cleaned;
            }
            if (userRepository.existsByPhoneAndIdNot(target, userId)) {
                throw new BadRequestException("This mobile number is already linked to another VASTRA account.");
            }
        }

        String purpose = "CONTACT_CHANGE_" + type;
        String otpCode = String.valueOf(100000 + SECURE_RANDOM.nextInt(900000));
        OtpVerification otp = new OtpVerification(user.getId() + ":" + target, otpCode, purpose, Instant.now().plusSeconds(300));
        OtpVerification savedOtp = otpVerificationRepository.save(otp);

        try {
            if ("EMAIL".equals(type)) {
                emailService.sendOtpEmail(target, user.getFullName(), otpCode, purpose, 5);
            } else {
                whatsAppNotificationService.sendOtpWhatsApp(target, user.getFullName(), otpCode, purpose, 5);
            }
        } catch (Exception ex) {
            otpVerificationRepository.delete(savedOtp);
            throw new BadRequestException(ex.getMessage() != null ? ex.getMessage() : "Unable to dispatch verification code right now.");
        }

        Map<String, Object> res = new LinkedHashMap<>();
        res.put("type", type);
        res.put("target", target);
        res.put("channel", "EMAIL".equals(type) ? "EMAIL" : "WHATSAPP");
        res.put("message", "EMAIL".equals(type)
                ? "6-digit verification code sent to " + target
                : "6-digit WhatsApp verification code sent to " + target);
        return res;
    }

    @Transactional
    public Map<String, Object> verifyContactChangeOtp(Long userId, String typeRaw, String newValueRaw, String otpCodeRaw, HttpServletRequest request) {
        User user = findUser(userId);
        String type = normalizeContactType(typeRaw);
        String otpCode = otpCodeRaw != null ? otpCodeRaw.trim() : "";
        if (!StringUtils.hasText(otpCode)) {
            throw new BadRequestException("Verification OTP is required.");
        }

        String target;
        if ("EMAIL".equals(type)) {
            target = (newValueRaw != null ? newValueRaw.trim() : "").toLowerCase(Locale.ENGLISH);
            if (!ValidationUtils.isValidEmail(target)) {
                throw new BadRequestException("Please enter a valid email address.");
            }
            if (userRepository.existsByEmailIgnoreCaseAndIdNot(target, userId)) {
                throw new BadRequestException("This email address is already linked to another account.");
            }
        } else {
            String normalized = ValidationUtils.normalizeIndianMobile(newValueRaw);
            target = normalized != null ? normalized : ValidationUtils.cleanPhone(newValueRaw);
            if (!ValidationUtils.isValidPhone(target)) {
                throw new BadRequestException("Please enter a valid mobile number.");
            }
            if (userRepository.existsByPhoneAndIdNot(target, userId)) {
                throw new BadRequestException("This mobile number is already linked to another account.");
            }
        }

        String purpose = "CONTACT_CHANGE_" + type;
        String storageKey = userId + ":" + target;
        OtpVerification record = otpVerificationRepository
                .findTopByIdentifierAndPurposeAndIsConsumedFalseOrderByCreatedAtDesc(storageKey, purpose)
                .orElseThrow(() -> new BadRequestException("No active OTP request found. Please click Send Code first."));

        if (record.getExpiresAt().isBefore(Instant.now())) {
            throw new BadRequestException("This verification code has expired. Please request a new code.");
        }
        if (record.getAttemptsCount() >= 5) {
            throw new BadRequestException("Too many invalid attempts. Please request a fresh OTP.");
        }
        if (!record.getOtpCode().equals(otpCode)) {
            record.setAttemptsCount(record.getAttemptsCount() + 1);
            otpVerificationRepository.save(record);
            throw new BadRequestException("Incorrect 6-digit verification code.");
        }

        record.setIsConsumed(true);
        otpVerificationRepository.save(record);

        if ("EMAIL".equals(type)) {
            user.setEmail(target);
            user.setIsEmailVerified(true);
        } else {
            user.setPhone(target);
            user.setIsPhoneVerified(true);
        }
        User updated = userRepository.save(user);

        String sid = extractCurrentSid(request);
        String freshToken = jwtTokenProvider.generateTokenFromUserPrincipal(UserPrincipal.create(updated), sid);

        customerNotificationService.recordNotification(
                updated,
                CustomerNotificationService.CAT_ACCOUNT_SECURITY,
                ("EMAIL".equals(type) ? "Email" : "Mobile Number") + " Verified & Updated",
                "Your verified " + ("EMAIL".equals(type) ? "email (" + target + ")" : "mobile number (" + target + ")") + " was updated on your VASTRA profile.",
                "IN_APP",
                "SEC_CONTACT_" + type + "_" + Instant.now().toEpochMilli(),
                null,
                "/account/security"
        );

        Map<String, Object> out = new LinkedHashMap<>();
        out.put("verifiedType", type);
        out.put("value", target);
        out.put("token", freshToken);
        out.put("accessToken", freshToken);
        out.put("message", ("EMAIL".equals(type) ? "Email address" : "Mobile number") + " verified and saved.");
        return out;
    }

    // ----------------------------------------------------------------------
    // 2. Security & Privacy Settings
    // ----------------------------------------------------------------------

    @Transactional
    public Map<String, Object> updateSecuritySettings(Long userId, String authPreference, Boolean securityAlertsOptIn) {
        User user = findUser(userId);
        if (StringUtils.hasText(authPreference)) {
            String mode = authPreference.trim().toUpperCase(Locale.ENGLISH);
            if (!"PASSWORD".equals(mode) && !"OTP".equals(mode)) {
                throw new BadRequestException("Login method must be PASSWORD or OTP.");
            }
            user.setAuthPreference(mode);
        }
        if (securityAlertsOptIn != null) {
            user.setSecurityAlertsOptIn(securityAlertsOptIn);
        }
        User saved = userRepository.save(user);
        customerNotificationService.recordNotification(
                saved,
                CustomerNotificationService.CAT_ACCOUNT_SECURITY,
                "Login & Security Preferences Updated",
                "Default sign-in method: " + saved.getAuthPreference() + ".",
                "IN_APP",
                "SEC_PREF_" + Instant.now().toEpochMilli(),
                null,
                "/account/security"
        );
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("authPreference", saved.getAuthPreference());
        map.put("securityAlertsOptIn", saved.getSecurityAlertsOptIn());
        map.put("isEmailVerified", saved.getIsEmailVerified());
        map.put("isPhoneVerified", saved.getIsPhoneVerified());
        return map;
    }

    @Transactional
    public Map<String, Object> updatePrivacySettings(Long userId,
                                                     Boolean marketingEmailOptIn,
                                                     Boolean whatsappMarketingOptIn,
                                                     Boolean whatsappOrderUpdatesOptIn,
                                                     Boolean securityAlertsOptIn) {
        User user = findUser(userId);
        if (marketingEmailOptIn != null) user.setMarketingEmailOptIn(marketingEmailOptIn);
        if (whatsappMarketingOptIn != null) user.setWhatsappMarketingOptIn(whatsappMarketingOptIn);
        if (whatsappOrderUpdatesOptIn != null) user.setWhatsappOrderUpdatesOptIn(whatsappOrderUpdatesOptIn);
        if (securityAlertsOptIn != null) user.setSecurityAlertsOptIn(securityAlertsOptIn);
        User saved = userRepository.save(user);

        Map<String, Object> res = new LinkedHashMap<>();
        res.put("marketingEmailOptIn", saved.getMarketingEmailOptIn());
        res.put("whatsappMarketingOptIn", saved.getWhatsappMarketingOptIn());
        res.put("whatsappOrderUpdatesOptIn", saved.getWhatsappOrderUpdatesOptIn());
        res.put("securityAlertsOptIn", saved.getSecurityAlertsOptIn());
        return res;
    }

    // ----------------------------------------------------------------------
    // 3. Verified-Purchase Reviews & Ratings
    // ----------------------------------------------------------------------

    @Transactional(readOnly = true)
    public Map<String, Object> getCustomerReviewsWorkspace(Long userId) {
        List<ProductReview> submitted = reviewRepository.findByUserIdOrderByCreatedAtDesc(userId);
        Set<Long> reviewedProductIds = submitted.stream()
                .filter(r -> r.getProduct() != null)
                .map(r -> r.getProduct().getId())
                .collect(Collectors.toSet());

        List<Map<String, Object>> submittedDtos = submitted.stream()
                .map(this::toReviewDto)
                .toList();

        // Eligible products from DELIVERED orders not yet reviewed
        List<PurchaseOrder> orders = orderRepository.findByUserIdOrderByCreatedAtDesc(userId);
        Map<Long, Map<String, Object>> eligibleByProduct = new LinkedHashMap<>();
        for (PurchaseOrder order : orders) {
            if (order.getOrderStatus() != OrderStatus.DELIVERED || order.getItems() == null) continue;
            for (OrderItem item : order.getItems()) {
                if (item.getProduct() == null) continue;
                Long pid = item.getProduct().getId();
                if (reviewedProductIds.contains(pid) || eligibleByProduct.containsKey(pid)) continue;
                Map<String, Object> row = new LinkedHashMap<>();
                row.put("productId", pid);
                row.put("productName", item.getProductName());
                row.put("productBrand", item.getProductBrand());
                row.put("productImageUrl", item.getProductImageUrl() != null ? item.getProductImageUrl() : item.getProduct().getPrimaryImageUrl());
                row.put("productSlug", item.getProduct().getSlug());
                row.put("orderId", order.getId());
                row.put("orderNumber", order.getOrderNumber());
                row.put("deliveredAt", order.getUpdatedAt());
                row.put("selectedSize", item.getSelectedSize());
                row.put("selectedColor", item.getSelectedColor());
                eligibleByProduct.put(pid, row);
            }
        }

        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("submitted", submittedDtos);
        payload.put("eligible", new ArrayList<>(eligibleByProduct.values()));
        return payload;
    }

    @Transactional
    public Map<String, Object> createVerifiedReview(Long userId, Long productId, Integer rating, String comment) {
        if (productId == null) {
            throw new BadRequestException("Product ID is required.");
        }
        validateReviewInputs(rating, comment);

        User user = findUser(userId);
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", productId));

        boolean verifiedPurchaser = orderRepository.existsByUserIdAndOrderStatusAndProductId(userId, OrderStatus.DELIVERED, productId);
        if (!verifiedPurchaser) {
            throw new BadRequestException("Only verified purchasers with a delivered order containing this item can submit a review.");
        }

        if (reviewRepository.findByUserIdAndProductId(userId, productId).isPresent()) {
            throw new BadRequestException("You have already reviewed this item. You can edit your existing review instead.");
        }

        String matchedOrderNumber = orderRepository.findByUserIdOrderByCreatedAtDesc(userId).stream()
                .filter(o -> o.getOrderStatus() == OrderStatus.DELIVERED && o.getItems() != null)
                .filter(o -> o.getItems().stream().anyMatch(i -> i.getProduct() != null && productId.equals(i.getProduct().getId())))
                .map(PurchaseOrder::getOrderNumber)
                .findFirst()
                .orElse(null);

        ProductReview review = new ProductReview(product, user, rating, comment != null ? comment.trim() : "");
        review.setVerifiedPurchase(true);
        review.setOrderNumber(matchedOrderNumber);
        ProductReview saved = reviewRepository.save(review);
        recomputeProductRating(product);
        return toReviewDto(saved);
    }

    @Transactional
    public Map<String, Object> updateOwnReview(Long userId, Long reviewId, Integer rating, String comment) {
        validateReviewInputs(rating, comment);
        ProductReview review = reviewRepository.findByIdAndUserId(reviewId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Review", "id", reviewId));

        review.setRating(rating);
        review.setComment(comment != null ? comment.trim() : "");
        review.setUpdatedAt(Instant.now());
        ProductReview saved = reviewRepository.save(review);
        if (saved.getProduct() != null) {
            recomputeProductRating(saved.getProduct());
        }
        return toReviewDto(saved);
    }

    @Transactional
    public void deleteOwnReview(Long userId, Long reviewId) {
        ProductReview review = reviewRepository.findByIdAndUserId(reviewId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Review", "id", reviewId));
        Product product = review.getProduct();
        reviewRepository.delete(review);
        reviewRepository.flush();
        if (product != null) {
            recomputeProductRating(product);
        }
    }

    // ----------------------------------------------------------------------
    // 4. Coupons & Offers
    // ----------------------------------------------------------------------

    @Transactional(readOnly = true)
    public Map<String, Object> getCustomerCoupons(Long userId) {
        LocalDate today = LocalDate.now();
        List<AdminPromotion> allPromos = promotionRepository.findAllByOrderByCreatedAtDesc();
        List<PurchaseOrder> customerOrders = orderRepository.findByUserIdOrderByCreatedAtDesc(userId);

        Set<String> usedCodesByCustomer = customerOrders.stream()
                .map(PurchaseOrder::getPromoCode)
                .filter(StringUtils::hasText)
                .map(c -> c.trim().toUpperCase(Locale.ENGLISH))
                .collect(Collectors.toSet());

        List<Map<String, Object>> available = new ArrayList<>();
        List<Map<String, Object>> used = new ArrayList<>();
        List<Map<String, Object>> expired = new ArrayList<>();

        for (AdminPromotion promo : allPromos) {
            String codeUpper = promo.getCode() != null ? promo.getCode().trim().toUpperCase(Locale.ENGLISH) : "";
            boolean isExpired = !Boolean.TRUE.equals(promo.getIsActive())
                    || (promo.getExpiresAt() != null && promo.getExpiresAt().isBefore(today));

            Map<String, Object> dto = new LinkedHashMap<>();
            dto.put("id", promo.getId());
            dto.put("code", promo.getCode());
            dto.put("discountType", promo.getDiscountType());
            dto.put("discountValue", promo.getDiscountValue());
            dto.put("minOrder", promo.getMinOrder());
            dto.put("expiresAt", promo.getExpiresAt());
            dto.put("title", StringUtils.hasText(promo.getTitle())
                    ? promo.getTitle()
                    : ("PERCENT".equalsIgnoreCase(promo.getDiscountType())
                        ? promo.getDiscountValue() + "% Atelier Privilege"
                        : "₹" + promo.getDiscountValue() + " Atelier Credit"));
            dto.put("description", StringUtils.hasText(promo.getDescription())
                    ? promo.getDescription()
                    : ("Save " + ("PERCENT".equalsIgnoreCase(promo.getDiscountType())
                        ? promo.getDiscountValue() + "%"
                        : "₹" + promo.getDiscountValue())
                        + " on qualifying orders above ₹" + promo.getMinOrder() + "."));
            dto.put("applicableCategories", StringUtils.hasText(promo.getApplicableCategories())
                    ? promo.getApplicableCategories()
                    : "All Apparel & Accessories");

            if (usedCodesByCustomer.contains(codeUpper)) {
                dto.put("status", "USED");
                used.add(dto);
            } else if (isExpired) {
                dto.put("status", "EXPIRED");
                expired.add(dto);
            } else {
                dto.put("status", "AVAILABLE");
                available.add(dto);
            }
        }

        // Also include any historical promo codes used on orders even if promotion was removed
        for (PurchaseOrder order : customerOrders) {
            if (!StringUtils.hasText(order.getPromoCode())) continue;
            String codeUpper = order.getPromoCode().trim().toUpperCase(Locale.ENGLISH);
            boolean alreadyIncluded = used.stream().anyMatch(m -> codeUpper.equalsIgnoreCase(String.valueOf(m.get("code"))));
            if (!alreadyIncluded) {
                Map<String, Object> dto = new LinkedHashMap<>();
                dto.put("id", "ord-" + order.getId());
                dto.put("code", codeUpper);
                dto.put("title", "Applied on Order " + order.getOrderNumber());
                dto.put("description", "Redeemed on order placed " + order.getCreatedAt());
                dto.put("discountType", "FLAT");
                dto.put("discountValue", order.getDiscountAmount() != null ? order.getDiscountAmount() : BigDecimal.ZERO);
                dto.put("minOrder", BigDecimal.ZERO);
                dto.put("applicableCategories", "Redeemed Order #" + order.getOrderNumber());
                dto.put("status", "USED");
                used.add(dto);
            }
        }

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("available", available);
        result.put("used", used);
        result.put("expired", expired);
        return result;
    }

    // ----------------------------------------------------------------------
    // 5. Saved Payment Preferences (Strictly Safe / Tokenized / Non-Sensitive)
    // ----------------------------------------------------------------------

    @Transactional(readOnly = true)
    public Map<String, Object> getPaymentOverview(Long userId) {
        User user = findUser(userId);
        List<CustomerPaymentPreference> savedPrefs = paymentPreferenceRepository
                .findByUserIdOrderByIsDefaultDescCreatedAtDesc(userId);

        List<Payment> payments = paymentRepository.findTop15ByUserIdOrderByCreatedAtDesc(userId);
        List<Map<String, Object>> history = payments.stream().map(p -> {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("id", p.getId());
            m.put("orderNumber", p.getOrder() != null ? p.getOrder().getOrderNumber() : null);
            m.put("method", p.getPaymentMethod());
            m.put("provider", p.getPaymentProvider());
            m.put("mode", p.getPayuMode());
            m.put("amount", p.getAmount());
            m.put("status", p.getStatus());
            m.put("transactionRef", maskTransactionRef(p.getTransactionId()));
            m.put("createdAt", p.getCreatedAt());
            return m;
        }).toList();

        String payuModeEnv = environment.getProperty("payu.mode", "TEST");
        List<Map<String, Object>> supportedMethods = List.of(
                Map.of(
                        "code", "PAYU",
                        "name", "PayU Online Checkout (" + payuModeEnv + " Mode)",
                        "subtitle", "UPI Apps, Debit/Credit Cards & NetBanking via PayU Hosted Gateway",
                        "tokenizedNote", "All card & UPI details are handled securely on PayU servers — never stored in VASTRA."
                ),
                Map.of(
                        "code", "COD",
                        "name", "Cash on Delivery (COD)",
                        "subtitle", "Pay via Cash or UPI QR to courier at your doorstep",
                        "tokenizedNote", "Available across eligible Indian PIN codes."
                )
        );

        Map<String, Object> res = new LinkedHashMap<>();
        res.put("preferredMethod", user.getPreferredPaymentMethod());
        res.put("supportedMethods", supportedMethods);
        res.put("savedPreferences", savedPrefs);
        res.put("recentTransactions", history);
        return res;
    }

    @Transactional
    public String updatePreferredPaymentMethod(Long userId, String methodRaw) {
        User user = findUser(userId);
        String method = methodRaw != null ? methodRaw.trim().toUpperCase(Locale.ENGLISH) : "";
        if (!"PAYU".equals(method) && !"COD".equals(method) && !"UPI".equals(method)) {
            throw new BadRequestException("Preferred payment option must be PAYU, UPI, or COD.");
        }
        user.setPreferredPaymentMethod(method);
        userRepository.save(user);
        return user.getPreferredPaymentMethod();
    }

    @Transactional
    public CustomerPaymentPreference addPaymentPreference(Long userId,
                                                          String methodTypeRaw,
                                                          String labelRaw,
                                                          String maskedReferenceRaw,
                                                          boolean makeDefault) {
        User user = findUser(userId);
        String methodType = methodTypeRaw != null ? methodTypeRaw.trim().toUpperCase(Locale.ENGLISH) : "PAYU_UPI";
        if (!List.of("PAYU_UPI", "PAYU_NETBANKING", "PAYU_ONLINE", "COD").contains(methodType)) {
            throw new BadRequestException("Unsupported payment preference type. Use PAYU_UPI, PAYU_NETBANKING, PAYU_ONLINE, or COD.");
        }

        String label = labelRaw != null ? labelRaw.trim() : "";
        if (label.length() < 2 || label.length() > 90) {
            throw new BadRequestException("Please provide a short label (e.g. Primary UPI or Corporate NetBanking).");
        }

        String ref = maskedReferenceRaw != null ? maskedReferenceRaw.trim() : "";
        if (CARD_LIKE_PATTERN.matcher(label).matches() || CARD_LIKE_PATTERN.matcher(ref).matches()) {
            throw new BadRequestException("For PCI compliance, raw credit/debit card numbers cannot be stored.");
        }

        List<CustomerPaymentPreference> existing = paymentPreferenceRepository.findByUserIdOrderByIsDefaultDescCreatedAtDesc(userId);
        boolean shouldBeDefault = makeDefault || existing.isEmpty();
        if (shouldBeDefault && !existing.isEmpty()) {
            existing.forEach(p -> p.setIsDefault(false));
            paymentPreferenceRepository.saveAll(existing);
        }

        CustomerPaymentPreference pref = new CustomerPaymentPreference();
        pref.setUser(user);
        pref.setMethodType(methodType);
        pref.setProvider("COD".equals(methodType) ? "COD" : "PAYU");
        pref.setLabel(label);
        pref.setMaskedReference(ref.isEmpty() ? ("COD".equals(methodType) ? "Doorstep Settlement" : "PayU Hosted Token") : ref);
        pref.setIsDefault(shouldBeDefault);
        CustomerPaymentPreference saved = paymentPreferenceRepository.save(pref);

        if (shouldBeDefault) {
            user.setPreferredPaymentMethod("COD".equals(methodType) ? "COD" : "PAYU");
            userRepository.save(user);
        }
        return saved;
    }

    @Transactional
    public void setDefaultPaymentPreference(Long userId, Long prefId) {
        CustomerPaymentPreference target = paymentPreferenceRepository.findByIdAndUserId(prefId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment preference", "id", prefId));
        List<CustomerPaymentPreference> all = paymentPreferenceRepository.findByUserIdOrderByIsDefaultDescCreatedAtDesc(userId);
        for (CustomerPaymentPreference item : all) {
            item.setIsDefault(item.getId().equals(target.getId()));
        }
        paymentPreferenceRepository.saveAll(all);

        User user = findUser(userId);
        user.setPreferredPaymentMethod("COD".equals(target.getProvider()) ? "COD" : "PAYU");
        userRepository.save(user);
    }

    @Transactional
    public void deletePaymentPreference(Long userId, Long prefId) {
        CustomerPaymentPreference pref = paymentPreferenceRepository.findByIdAndUserId(prefId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment preference", "id", prefId));
        paymentPreferenceRepository.delete(pref);
    }

    // ----------------------------------------------------------------------
    // 6. Help Centre, FAQs & Support Tickets
    // ----------------------------------------------------------------------

    @Transactional(readOnly = true)
    public Map<String, Object> getSupportWorkspace(Long userId) {
        Map<String, String> settings = new LinkedHashMap<>();
        for (AdminSetting s : settingRepository.findAll()) {
            if (s.getSettingKey() != null && s.getSettingValue() != null) {
                settings.put(s.getSettingKey(), s.getSettingValue());
            }
        }
        String freeShip = settings.getOrDefault("freeShippingThreshold", "999");
        String shipFee = settings.getOrDefault("standardShippingFee", "99");
        String returnDays = settings.getOrDefault("returnWindowDays", "15");
        String supportEmail = settings.getOrDefault("supportEmail", "concierge@vastra-atelier.com");
        String supportPhone = settings.getOrDefault("supportPhone", "+91 (0) 80 4920 1800");

        List<Map<String, String>> faqs = List.of(
                Map.of(
                        "category", "Orders & Shipping",
                        "question", "How long does VASTRA Atelier delivery take and what is the shipping fee?",
                        "answer", "Standard courier delivery arrives within 3–5 business days across India. Orders above ₹" + freeShip + " qualify for complimentary shipping; otherwise a ₹" + shipFee + " shipping charge applies."
                ),
                Map.of(
                        "category", "Orders & Shipping",
                        "question", "Can I cancel my order before it ships?",
                        "answer", "Yes. Eligible orders in Placed, Confirmed, or Processing state can be cancelled immediately from My Orders or Order Details. Once marked Shipped or Out for Delivery, you may request a return or exchange after delivery."
                ),
                Map.of(
                        "category", "Returns & Exchanges",
                        "question", "What is your return and size exchange policy?",
                        "answer", "Unworn garments with original tags intact can be requested for return or size/colour exchange within " + returnDays + " days of delivery from your My Orders dashboard."
                ),
                Map.of(
                        "category", "Payments & Refunds",
                        "question", "Which payment modes are supported?",
                        "answer", "We accept PayU Online Checkout (UPI, Credit/Debit Cards, NetBanking) in PayU Test Mode as well as Cash on Delivery (COD) for eligible orders. Refunds for cancelled prepaid PayU orders are processed within 5–7 business days."
                ),
                Map.of(
                        "category", "Account & Login",
                        "question", "How do I update my email, mobile number, or sign out of other devices?",
                        "answer", "Open Profile Information to update your name or verify a new email/mobile via OTP. Under Login & Security, you can switch between Password and OTP sign-in or click Logout From Other Sessions."
                )
        );

        List<SupportTicket> tickets = supportTicketRepository.findByUserIdOrderByCreatedAtDesc(userId);
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("faqs", faqs);
        res.put("tickets", tickets);
        res.put("contact", Map.of(
                "email", supportEmail,
                "phone", supportPhone,
                "hours", "Monday – Sunday, 09:00 – 21:00 IST"
        ));
        res.put("policies", Map.of(
                "freeShippingThreshold", freeShip,
                "standardShippingFee", shipFee,
                "returnWindowDays", returnDays
        ));
        return res;
    }

    @Transactional
    public SupportTicket createSupportTicket(Long userId,
                                             String categoryRaw,
                                             String subjectRaw,
                                             String orderNumberRaw,
                                             String messageRaw) {
        User user = findUser(userId);
        String subject = subjectRaw != null ? subjectRaw.trim() : "";
        String message = messageRaw != null ? messageRaw.trim() : "";
        String category = StringUtils.hasText(categoryRaw) ? categoryRaw.trim() : "General Inquiry";

        if (subject.length() < 3 || subject.length() > 160) {
            throw new BadRequestException("Please enter a concise subject (3–160 characters).");
        }
        if (message.length() < 10) {
            throw new BadRequestException("Please describe your request in at least 10 characters.");
        }

        String orderNumber = StringUtils.hasText(orderNumberRaw) ? orderNumberRaw.trim().toUpperCase(Locale.ENGLISH) : null;
        if (orderNumber != null) {
            orderRepository.findByOrderNumberAndUserId(orderNumber, userId)
                    .orElseThrow(() -> new BadRequestException("Order " + orderNumber + " was not found under your account."));
        }

        SupportTicket ticket = new SupportTicket();
        ticket.setTicketNumber("SUP-" + LocalDate.now().getYear() + "-" + String.format("%05d", SECURE_RANDOM.nextInt(100000)));
        ticket.setUser(user);
        ticket.setCategory(category);
        ticket.setSubject(subject);
        ticket.setOrderNumber(orderNumber);
        ticket.setMessage(message);
        ticket.setStatus("OPEN");
        SupportTicket saved = supportTicketRepository.save(ticket);

        customerNotificationService.recordNotification(
                user,
                CustomerNotificationService.CAT_ACCOUNT_SECURITY,
                "Support Request Logged — " + saved.getTicketNumber(),
                "Our VASTRA concierge desk received your ticket: \"" + saved.getSubject() + "\".",
                "IN_APP",
                "TICKET_" + saved.getId(),
                orderNumber,
                "/account/support"
        );
        return saved;
    }

    // ----------------------------------------------------------------------
    // Helpers
    // ----------------------------------------------------------------------

    private User findUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));
    }

    private String normalizeContactType(String typeRaw) {
        String type = typeRaw != null ? typeRaw.trim().toUpperCase(Locale.ENGLISH) : "";
        if (!"EMAIL".equals(type) && !"PHONE".equals(type)) {
            throw new BadRequestException("Verification type must be EMAIL or PHONE.");
        }
        return type;
    }

    private String extractCurrentSid(HttpServletRequest request) {
        if (request == null) return null;
        String auth = request.getHeader("Authorization");
        if (StringUtils.hasText(auth) && auth.startsWith("Bearer ")) {
            try {
                return jwtTokenProvider.getSessionIdFromToken(auth.substring(7));
            } catch (Exception ignored) {}
        }
        return null;
    }

    private void validateReviewInputs(Integer rating, String comment) {
        if (rating == null || rating < 1 || rating > 5) {
            throw new BadRequestException("Rating must be between 1 and 5 stars.");
        }
        if (comment != null && comment.length() > 1000) {
            throw new BadRequestException("Review feedback cannot exceed 1000 characters.");
        }
    }

    private void recomputeProductRating(Product product) {
        Double avg = reviewRepository.calculateAverageRatingByProductId(product.getId());
        long cnt = reviewRepository.countByProductId(product.getId());
        product.setReviewsCount((int) cnt);
        product.setRating(avg != null ? Math.round(avg * 10.0) / 10.0 : 4.5);
        productRepository.save(product);
    }

    private Map<String, Object> toReviewDto(ProductReview r) {
        Map<String, Object> dto = new LinkedHashMap<>();
        dto.put("id", r.getId());
        dto.put("rating", r.getRating());
        dto.put("comment", r.getComment());
        dto.put("verifiedPurchase", r.getVerifiedPurchase());
        dto.put("orderNumber", r.getOrderNumber());
        dto.put("createdAt", r.getCreatedAt());
        dto.put("updatedAt", r.getUpdatedAt());
        if (r.getProduct() != null) {
            dto.put("productId", r.getProduct().getId());
            dto.put("productName", r.getProduct().getName());
            dto.put("productBrand", r.getProduct().getBrand());
            dto.put("productSlug", r.getProduct().getSlug());
            dto.put("productImageUrl", r.getProduct().getPrimaryImageUrl());
        }
        return dto;
    }

    private String maskTransactionRef(String txnId) {
        if (!StringUtils.hasText(txnId)) return "—";
        if (txnId.length() <= 6) return txnId;
        return txnId.substring(0, 4) + "•••" + txnId.substring(txnId.length() - 4);
    }
}
