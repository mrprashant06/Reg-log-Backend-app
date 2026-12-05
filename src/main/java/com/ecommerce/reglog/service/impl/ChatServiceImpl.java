package com.ecommerce.reglog.service.impl;

import com.ecommerce.reglog.dto.request.ChatRequest;
import com.ecommerce.reglog.dto.response.ChatResponse;
import com.ecommerce.reglog.dto.response.ChatResponse.QuickAction;
import com.ecommerce.reglog.dto.response.OrderResponse;
import com.ecommerce.reglog.dto.response.ProductSummaryResponse;
import com.ecommerce.reglog.entity.AdminPromotion;
import com.ecommerce.reglog.entity.AdminSetting;
import com.ecommerce.reglog.entity.Payment;
import com.ecommerce.reglog.entity.Product;
import com.ecommerce.reglog.entity.PurchaseOrder;
import com.ecommerce.reglog.entity.User;
import com.ecommerce.reglog.repository.AdminPromotionRepository;
import com.ecommerce.reglog.repository.AdminSettingRepository;
import com.ecommerce.reglog.repository.OrderRepository;
import com.ecommerce.reglog.repository.ProductRepository;
import com.ecommerce.reglog.repository.UserRepository;
import com.ecommerce.reglog.security.UserPrincipal;
import com.ecommerce.reglog.service.ChatService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.hibernate.Hibernate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.LocalDate;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Grounds VASTRA AI shopping concierge responses in live MySQL catalog, promotion, order, and PayU/COD payment data,
 * optionally enhancing replies via a Hugging Face Inference Router or locally exported GGUF/Ollama endpoint.
 */
@Service
public class ChatServiceImpl implements ChatService {

    private static final Logger logger = LoggerFactory.getLogger(ChatServiceImpl.class);
    private static final Pattern ORDER_REF_PATTERN = Pattern.compile("(?:VASTRA-\\d{6,8}-\\d+|#?\\d{3,})", Pattern.CASE_INSENSITIVE);
    private static final Pattern BUDGET_PATTERN = Pattern.compile("(?:under|below|less\\s+than|max|within)\\s*(?:rs\\.?|inr|₹)?\\s*(\\d{3,6})", Pattern.CASE_INSENSITIVE);
    private static final Set<String> STOP_WORDS = Set.of(
            "hi", "hello", "hey", "please", "help", "me", "find", "show", "search", "for",
            "with", "the", "and", "in", "on", "of", "to", "a", "an", "any", "is", "are",
            "do", "you", "have", "can", "i", "want", "see", "buy", "vastra", "ai", "under", "below"
    );

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final AdminSettingRepository settingRepository;
    private final AdminPromotionRepository promotionRepository;
    private final ObjectMapper objectMapper;
    private final HttpClient httpClient;

    @Value("${ai.chat.enabled:true}")
    private boolean aiChatEnabled;

    @Value("${ai.chat.provider-url:https://router.huggingface.co/v1/chat/completions}")
    private String aiProviderUrl;

    @Value("${ai.chat.model-name:Qwen/Qwen2.5-3B-Instruct}")
    private String aiModelName;

    @Value("${ai.chat.api-key:}")
    private String aiApiKey;

    @Value("${ai.chat.timeout-seconds:20}")
    private int aiTimeoutSeconds;

    @Value("${notification.store-name:VASTRA}")
    private String storeName;

    @Value("${notification.support-email:concierge@vastra-atelier.com}")
    private String supportEmail;

    @Value("${notification.support-phone:+91 80 4920 1800}")
    private String supportPhone;

    @Value("${notification.refund-timeline-policy:5-7 business days after gateway verification}")
    private String refundTimelinePolicy;

    public ChatServiceImpl(
            ProductRepository productRepository,
            OrderRepository orderRepository,
            UserRepository userRepository,
            AdminSettingRepository settingRepository,
            AdminPromotionRepository promotionRepository,
            ObjectMapper objectMapper) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.settingRepository = settingRepository;
        this.promotionRepository = promotionRepository;
        this.objectMapper = objectMapper;
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(8))
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public ChatResponse processChat(UserPrincipal principal, ChatRequest request) {
        String rawMessage = request != null && request.getMessage() != null ? request.getMessage().trim() : "";
        String explicitAction = request != null && request.getAction() != null ? request.getAction().trim().toUpperCase(Locale.ENGLISH) : "";

        User customer = principal != null ? userRepository.findById(principal.getId()).orElse(null) : null;
        boolean authenticated = customer != null;

        ChatResponse response = new ChatResponse();
        response.setAssistantName("VASTRA AI");
        response.setGreeting("Hello! May I help you?");
        response.setAuthenticated(authenticated);
        if (authenticated) {
            response.setCustomerName(customer.getFullName());
        }

        String intent = resolveIntent(explicitAction, rawMessage);
        Map<String, String> settingsMap = loadSettingsMap();
        List<AdminPromotion> activePromos = loadActivePromotions();
        StringBuilder contextFacts = new StringBuilder();
        String fallbackReply;

        switch (intent) {
            case "GREET" -> {
                fallbackReply = buildGreetingReply(customer, authenticated);
                contextFacts.append(fallbackReply);
                response.setActions(defaultActions(authenticated));
            }
            case "ACCOUNT_HELP" -> {
                fallbackReply = buildAccountReply(customer, authenticated);
                contextFacts.append(fallbackReply);
                if (authenticated) {
                    response.setActions(List.of(
                            new QuickAction("My Profile", "ROUTE", "/profile"),
                            new QuickAction("Show My Orders", "CHAT_ACTION", "SHOW_ORDERS"),
                            new QuickAction("Payment Status", "CHAT_ACTION", "PAYMENT_STATUS")
                    ));
                } else {
                    response.setActions(List.of(
                            new QuickAction("Account Login", "ROUTE", "/login"),
                            new QuickAction("Sign Up", "ROUTE", "/signup"),
                            new QuickAction("Forgot Password", "ROUTE", "/forgot-password")
                    ));
                }
            }
            case "SHOW_ORDERS", "SEARCH_ORDER" -> {
                if (!authenticated) {
                    fallbackReply = "Please sign in to your account so I can securely show or search your orders.";
                    contextFacts.append(fallbackReply);
                    response.setActions(unauthenticatedOrderActions());
                } else {
                    String orderQuery = extractOrderQuery(rawMessage);
                    List<PurchaseOrder> matchedOrders = (!orderQuery.isBlank())
                            ? orderRepository.findTop8ByUserIdAndOrderNumberContainingIgnoreCaseOrderByCreatedAtDesc(customer.getId(), orderQuery)
                            : orderRepository.findTop8ByUserIdOrderByCreatedAtDesc(customer.getId());

                    if (matchedOrders.isEmpty() && !orderQuery.isBlank()) {
                        matchedOrders = orderRepository.findTop8ByUserIdOrderByCreatedAtDesc(customer.getId());
                        fallbackReply = "I couldn't find an order matching '" + orderQuery + "' on your account. Here are your latest orders:";
                    } else if (matchedOrders.isEmpty()) {
                        fallbackReply = "You haven't placed any orders yet, " + safeFirstName(customer) + ". Would you like to browse our active sale items?";
                    } else if ("SEARCH_ORDER".equals(intent) && orderQuery.isBlank()) {
                        fallbackReply = "Type an order number (e.g. VASTRA-...) to filter, or pick one of your recent " + matchedOrders.size() + " order(s) below:";
                    } else {
                        fallbackReply = buildOrdersReply(matchedOrders, orderQuery);
                    }

                    populateOrderCards(response, matchedOrders);
                    contextFacts.append(buildOrdersContextText(matchedOrders));
                    response.setActions(authenticatedOrderActions());
                }
            }
            case "PAYMENT_STATUS" -> {
                if (!authenticated) {
                    fallbackReply = "Please sign in first so I can check your PayU or Cash on Delivery payment status securely.";
                    contextFacts.append(fallbackReply);
                    response.setActions(unauthenticatedOrderActions());
                } else {
                    String orderQuery = extractOrderQuery(rawMessage);
                    List<PurchaseOrder> matchedOrders = (!orderQuery.isBlank())
                            ? orderRepository.findTop8ByUserIdAndOrderNumberContainingIgnoreCaseOrderByCreatedAtDesc(customer.getId(), orderQuery)
                            : orderRepository.findTop8ByUserIdOrderByCreatedAtDesc(customer.getId());

                    if (matchedOrders.isEmpty()) {
                        fallbackReply = "No orders or payment transactions found on your account yet.";
                    } else {
                        fallbackReply = buildPaymentStatusReply(matchedOrders);
                    }

                    populateOrderCards(response, matchedOrders);
                    contextFacts.append(buildOrdersContextText(matchedOrders));
                    response.setActions(authenticatedOrderActions());
                }
            }
            case "CHECK_SALE" -> {
                List<Product> saleProducts = productRepository.findTop6ByIsActiveTrueAndDiscountPercentageGreaterThanOrderByDiscountPercentageDesc(0);
                populateProductCards(response, saleProducts);
                fallbackReply = buildSaleReply(saleProducts, activePromos);
                contextFacts.append(buildProductsContextText(saleProducts)).append("\n").append(buildPromosContextText(activePromos));
                response.setActions(saleActions(authenticated));
            }
            case "POLICIES" -> {
                fallbackReply = buildPolicyReply(settingsMap, activePromos);
                contextFacts.append(fallbackReply);
                response.setActions(defaultActions(authenticated));
            }
            default -> {
                List<Product> matchedProducts = searchCatalog(rawMessage);
                populateProductCards(response, matchedProducts);
                if (!matchedProducts.isEmpty()) {
                    fallbackReply = buildCatalogReply(rawMessage, matchedProducts);
                    contextFacts.append(buildProductsContextText(matchedProducts));
                } else {
                    fallbackReply = buildGeneralHelpReply(customer, authenticated, settingsMap, activePromos);
                    contextFacts.append(fallbackReply);
                }
                response.setActions(defaultActions(authenticated));
            }
        }

        // Enhance natural phrasing using configured Hugging Face Router or local exported GGUF server when available
        LlmOutcome llm = tryInvokeModel(rawMessage, request != null ? request.getHistory() : null, contextFacts.toString(), customer, settingsMap);
        if (llm.success() && llm.reply() != null && !llm.reply().isBlank()) {
            response.setReply(llm.reply().trim());
            response.setMode(llm.mode());
        } else {
            response.setReply(fallbackReply);
            response.setMode("STORE_ASSISTANT");
        }

        return response;
    }

    @Override
    public Map<String, Object> getStatus() {
        boolean local = isLocalProviderUrl(aiProviderUrl);
        boolean keyConfigured = hasUsableApiKey(aiApiKey);
        boolean modelReady = aiChatEnabled && (local || keyConfigured);

        Map<String, Object> out = new LinkedHashMap<>();
        out.put("enabled", aiChatEnabled);
        out.put("modelConfigured", modelReady);
        out.put("isLocalModel", local);
        out.put("modelName", aiModelName);
        out.put("activeMode", modelReady ? (local ? "LOCAL_MODEL" : "HUGGING_FACE") : "STORE_ASSISTANT");
        return out;
    }

    private String resolveIntent(String explicitAction, String message) {
        if (!explicitAction.isBlank()) {
            return switch (explicitAction) {
                case "GREET", "ACCOUNT_HELP", "SHOW_ORDERS", "SEARCH_ORDER", "PAYMENT_STATUS", "CHECK_SALE", "POLICIES", "SEARCH_PRODUCTS" -> explicitAction;
                default -> "GENERAL";
            };
        }
        if (message.isBlank()) {
            return "GREET";
        }
        String lower = message.toLowerCase(Locale.ENGLISH);
        if (lower.matches("^(hi|hello|hey|namaste|good\\s*(morning|afternoon|evening))\\b[!.]*$")) {
            return "GREET";
        }
        if (lower.contains("login") || lower.contains("log in") || lower.contains("sign in")
                || lower.contains("sign up") || lower.contains("signup") || lower.contains("register")
                || lower.contains("account") || lower.contains("password")) {
            return "ACCOUNT_HELP";
        }
        if (lower.contains("payment") || lower.contains("payu") || lower.contains("paid")
                || lower.contains("refund") || lower.contains("transaction") || lower.contains("cod")) {
            return "PAYMENT_STATUS";
        }
        if (ORDER_REF_PATTERN.matcher(message).find()
                || lower.contains("search order") || lower.contains("find order") || lower.contains("track")) {
            return "SEARCH_ORDER";
        }
        if (lower.contains("order") || lower.contains("delivery") && lower.contains("my")) {
            return "SHOW_ORDERS";
        }
        if (lower.contains("sale") || lower.contains("discount") || lower.contains("offer")
                || lower.contains("coupon") || lower.contains("promo") || lower.contains("deal")) {
            return "CHECK_SALE";
        }
        if (lower.contains("return") || lower.contains("exchange") || lower.contains("shipping")
                || lower.contains("policy") || lower.contains("support") || lower.contains("contact") || lower.contains("help")) {
            return "POLICIES";
        }
        return "SEARCH_PRODUCTS";
    }

    private List<Product> searchCatalog(String rawMessage) {
        if (rawMessage == null || rawMessage.isBlank()) {
            return productRepository.findTop6ByIsActiveTrueOrderByIsFeaturedDescRatingDesc();
        }
        BigDecimal maxBudget = extractBudget(rawMessage);
        List<String> keywords = Arrays.stream(rawMessage.toLowerCase(Locale.ENGLISH).replaceAll("[^a-z0-9\\s]", " ").split("\\s+"))
                .filter(w -> w.length() >= 3 && !STOP_WORDS.contains(w) && !w.matches("\\d+"))
                .toList();

        List<Product> results = new ArrayList<>();
        Set<Long> seenIds = new LinkedHashSet<>();

        for (String term : keywords) {
            for (Product p : productRepository.findTop10Suggestions(term)) {
                if (seenIds.add(p.getId())) {
                    results.add(p);
                }
            }
            if (results.size() >= 10) break;
        }

        if (results.isEmpty() && maxBudget != null) {
            results.addAll(productRepository.findTop6ByIsActiveTrueOrderByIsFeaturedDescRatingDesc());
        }

        if (maxBudget != null) {
            results = results.stream()
                    .filter(p -> p.getSellingPrice() != null && p.getSellingPrice().compareTo(maxBudget) <= 0)
                    .collect(Collectors.toList());
        }

        return results.stream().limit(5).collect(Collectors.toList());
    }

    private BigDecimal extractBudget(String raw) {
        Matcher m = BUDGET_PATTERN.matcher(raw);
        if (m.find()) {
            try {
                return new BigDecimal(m.group(1));
            } catch (NumberFormatException ignored) {}
        }
        return null;
    }

    private String extractOrderQuery(String raw) {
        if (raw == null || raw.isBlank()) return "";
        Matcher m = ORDER_REF_PATTERN.matcher(raw);
        if (m.find()) {
            return m.group().replace("#", "").trim();
        }
        return "";
    }

    private void populateProductCards(ChatResponse response, List<Product> products) {
        if (products == null) return;
        List<ProductSummaryResponse> cards = new ArrayList<>();
        for (Product p : products.stream().limit(5).toList()) {
            Hibernate.initialize(p.getImages());
            Hibernate.initialize(p.getVariants());
            cards.add(ProductSummaryResponse.fromEntity(p));
        }
        response.setProducts(cards);
    }

    private void populateOrderCards(ChatResponse response, List<PurchaseOrder> orders) {
        if (orders == null) return;
        List<OrderResponse> cards = new ArrayList<>();
        Map<String, String> refs = new LinkedHashMap<>();
        for (PurchaseOrder o : orders.stream().limit(5).toList()) {
            Hibernate.initialize(o.getItems());
            Payment payment = o.getPayment();
            if (payment != null) {
                Hibernate.initialize(payment);
                String ref = payment.getPayuMihpayid() != null && !payment.getPayuMihpayid().isBlank()
                        ? payment.getPayuMihpayid()
                        : payment.getTransactionId();
                if (ref != null && !ref.isBlank()) {
                    refs.put(o.getOrderNumber(), ref);
                }
            }
            cards.add(OrderResponse.fromEntity(o));
        }
        response.setOrders(cards);
        response.setPaymentRefs(refs);
    }

    private String buildGreetingReply(User customer, boolean authenticated) {
        if (authenticated) {
            return "Hello " + safeFirstName(customer) + "! May I help you? I'm VASTRA AI. "
                    + "You can check your orders, search an order ID, verify PayU or COD payment status, browse live sales, or ask any shopping question.";
        }
        return "Hello! May I help you? I'm VASTRA AI. "
                + "Sign in or create an account to view your orders and payment status, or explore live sales, garments, and store policies right now.";
    }

    private String buildAccountReply(User customer, boolean authenticated) {
        if (authenticated) {
            return "You are signed in as " + customer.getFullName()
                    + (customer.getEmail() != null ? " (" + customer.getEmail() + ")" : "")
                    + ". Open My Profile to manage addresses & notification preferences, or jump directly to your orders.";
        }
        return "Choose Account Login if you already have a VASTRA account (supports Password, Email OTP, or WhatsApp OTP), or Sign Up to create a new member account in seconds.";
    }

    private String buildOrdersReply(List<PurchaseOrder> orders, String query) {
        StringBuilder sb = new StringBuilder();
        if (!query.isBlank()) {
            sb.append("Found ").append(orders.size()).append(" order(s) matching #").append(query).append(":\n");
        } else {
            sb.append("Here are your latest ").append(Math.min(orders.size(), 5)).append(" order(s):\n");
        }
        for (PurchaseOrder o : orders.stream().limit(4).toList()) {
            sb.append("• #").append(o.getOrderNumber())
                    .append(" — ").append(formatLabel(o.getOrderStatus().name()))
                    .append(" | ₹").append(formatAmount(o.getTotalAmount()))
                    .append(" (").append(o.getPaymentMethod()).append(": ").append(o.getPaymentStatus()).append(")\n");
        }
        return sb.toString().trim();
    }

    private String buildPaymentStatusReply(List<PurchaseOrder> orders) {
        StringBuilder sb = new StringBuilder("Payment status across your recent order(s):\n");
        for (PurchaseOrder o : orders.stream().limit(4).toList()) {
            sb.append("• #").append(o.getOrderNumber())
                    .append(": ").append(o.getPaymentMethod())
                    .append(" — ").append(o.getPaymentStatus())
                    .append(" (₹").append(formatAmount(o.getTotalAmount())).append(")");
            if (o.getRefundStatus() != null && !o.getRefundStatus().isBlank()) {
                sb.append(" | Refund: ").append(o.getRefundStatus());
            }
            Payment p = o.getPayment();
            if (p != null && p.getTransactionId() != null && !p.getTransactionId().isBlank()) {
                sb.append(" | Txn: ").append(p.getTransactionId());
            }
            sb.append("\n");
        }
        return sb.toString().trim();
    }

    private String buildSaleReply(List<Product> saleProducts, List<AdminPromotion> promos) {
        StringBuilder sb = new StringBuilder();
        if (saleProducts.isEmpty()) {
            sb.append("There are no discounted products live right now.");
        } else {
            sb.append("Top live VASTRA sale picks right now:\n");
            for (Product p : saleProducts.stream().limit(4).toList()) {
                sb.append("• ").append(p.getName())
                        .append(" — ₹").append(formatAmount(p.getSellingPrice()))
                        .append(" (").append(p.getDiscountPercentage()).append("% OFF, was ₹").append(formatAmount(p.getOriginalPrice())).append(")\n");
            }
        }
        if (!promos.isEmpty()) {
            sb.append("\nActive promo codes:\n");
            for (AdminPromotion promo : promos.stream().limit(3).toList()) {
                sb.append("• Code ").append(promo.getCode()).append(" — ")
                        .append("PERCENT".equalsIgnoreCase(promo.getDiscountType())
                                ? formatAmount(promo.getDiscountValue()) + "% off"
                                : "₹" + formatAmount(promo.getDiscountValue()) + " off")
                        .append(" (Min order ₹").append(formatAmount(promo.getMinOrder())).append(")\n");
            }
        }
        return sb.toString().trim();
    }

    private String buildCatalogReply(String query, List<Product> products) {
        StringBuilder sb = new StringBuilder("Here are matching VASTRA pieces");
        if (query != null && !query.isBlank()) {
            sb.append(" for \"").append(query).append("\"");
        }
        sb.append(":\n");
        for (Product p : products.stream().limit(4).toList()) {
            sb.append("• ").append(p.getName()).append(" — ₹").append(formatAmount(p.getSellingPrice()));
            if (p.getDiscountPercentage() != null && p.getDiscountPercentage() > 0) {
                sb.append(" (").append(p.getDiscountPercentage()).append("% OFF)");
            }
            sb.append("\n");
        }
        return sb.toString().trim();
    }

    private String buildPolicyReply(Map<String, String> settings, List<AdminPromotion> promos) {
        String freeShip = settings.getOrDefault("freeShippingThreshold", "999");
        String shipFee = settings.getOrDefault("standardShippingFee", "99");
        String returns = settings.getOrDefault("returnWindowDays", "15");
        String mail = settings.getOrDefault("supportEmail", supportEmail);
        StringBuilder sb = new StringBuilder()
                .append("VASTRA Store Policies:\n")
                .append("• Shipping: Free above ₹").append(freeShip).append(", otherwise ₹").append(shipFee).append(" standard fee.\n")
                .append("• Payments: PayU Online (Cards/UPI/NetBanking) and Cash on Delivery (COD).\n")
                .append("• Returns & Exchanges: ").append(returns).append("-day return window after delivery.\n")
                .append("• PayU Refunds: ").append(refundTimelinePolicy).append(".\n")
                .append("• Support: ").append(mail).append(" | ").append(supportPhone);
        if (!promos.isEmpty()) {
            sb.append("\n• Active coupon code: ").append(promos.get(0).getCode());
        }
        return sb.toString();
    }

    private String buildGeneralHelpReply(User customer, boolean authenticated, Map<String, String> settings, List<AdminPromotion> promos) {
        StringBuilder sb = new StringBuilder();
        sb.append(authenticated ? "Hi " + safeFirstName(customer) + "! " : "Hello! ");
        sb.append("I couldn't find an exact catalog match for that phrase, so here is what I can help you with right now:\n")
                .append("• Account Login / Sign Up or Password Reset\n")
                .append("• Show Orders, Search Order (#VASTRA-...), or Check PayU/COD Payment Status\n")
                .append("• Check Live Sale Offers & Active Coupons\n")
                .append("• Shipping (free over ₹").append(settings.getOrDefault("freeShippingThreshold", "999"))
                .append("), Returns (").append(settings.getOrDefault("returnWindowDays", "15")).append(" days), or product searches like \"linen shirt under 3000\".");
        if (!promos.isEmpty()) {
            sb.append(" Current promo code: ").append(promos.get(0).getCode()).append(".");
        }
        return sb.toString();
    }

    private record LlmOutcome(boolean success, String reply, String mode) {}

    private LlmOutcome tryInvokeModel(
            String userMessage,
            List<ChatRequest.ChatHistoryTurn> history,
            String liveContext,
            User customer,
            Map<String, String> settings) {

        boolean local = isLocalProviderUrl(aiProviderUrl);
        if (!aiChatEnabled || aiProviderUrl == null || aiProviderUrl.isBlank()) {
            return new LlmOutcome(false, null, "STORE_ASSISTANT");
        }
        if (!local && !hasUsableApiKey(aiApiKey)) {
            return new LlmOutcome(false, null, "STORE_ASSISTANT");
        }
        if (userMessage == null || userMessage.isBlank()) {
            return new LlmOutcome(false, null, "STORE_ASSISTANT");
        }

        try {
            List<Map<String, String>> messages = new ArrayList<>();
            String systemPrompt = """
                    You are VASTRA AI, a polite luxury fashion store concierge ("Hello! May I help you?").
                    Customer authenticated: %s (%s).
                    Store support: %s | %s.
                    Rules:
                    - Keep answers concise, helpful, and natural (2-5 short sentences or bullets).
                    - ONLY state product names, prices, coupon codes, order numbers, and payment statuses that appear verbatim in the Verified Store Context below.
                    - Never invent prices, fake order details, or external promises.

                    Verified Store Context:
                    %s
                    """.formatted(
                    customer != null,
                    customer != null ? customer.getFullName() : "Guest",
                    settings.getOrDefault("supportEmail", supportEmail),
                    supportPhone,
                    liveContext
            );
            messages.add(Map.of("role", "system", "content", systemPrompt));

            if (history != null && !history.isEmpty()) {
                int start = Math.max(0, history.size() - 6);
                for (int i = start; i < history.size(); i++) {
                    ChatRequest.ChatHistoryTurn turn = history.get(i);
                    if (turn.getRole() != null && turn.getContent() != null && !turn.getContent().isBlank()) {
                        String role = "assistant".equalsIgnoreCase(turn.getRole()) ? "assistant" : "user";
                        messages.add(Map.of("role", role, "content", turn.getContent().trim()));
                    }
                }
            }
            messages.add(Map.of("role", "user", "content", userMessage));

            Map<String, Object> body = new LinkedHashMap<>();
            body.put("model", aiModelName);
            body.put("messages", messages);
            body.put("max_tokens", 280);
            body.put("temperature", 0.3);

            HttpRequest.Builder reqBuilder = HttpRequest.newBuilder()
                    .uri(URI.create(aiProviderUrl.trim()))
                    .timeout(Duration.ofSeconds(Math.max(5, aiTimeoutSeconds)))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(objectMapper.writeValueAsString(body)));

            if (hasUsableApiKey(aiApiKey)) {
                reqBuilder.header("Authorization", "Bearer " + aiApiKey.trim());
            }

            HttpResponse<String> resp = httpClient.send(reqBuilder.build(), HttpResponse.BodyHandlers.ofString());
            if (resp.statusCode() >= 200 && resp.statusCode() < 300) {
                JsonNode root = objectMapper.readTree(resp.body() != null ? resp.body() : "{}");
                String content = root.path("choices").isArray() && !root.path("choices").isEmpty()
                        ? root.path("choices").get(0).path("message").path("content").asText("")
                        : "";
                if (content != null && !content.isBlank()) {
                    return new LlmOutcome(true, content, local ? "LOCAL_MODEL" : "HUGGING_FACE");
                }
            } else {
                logger.warn("AI provider returned HTTP {}: {}", resp.statusCode(), truncate(resp.body(), 240));
            }
        } catch (Exception ex) {
            logger.warn("Falling back to deterministic store assistant after AI model call error: {}", ex.getMessage());
        }
        return new LlmOutcome(false, null, "STORE_ASSISTANT");
    }

    private List<QuickAction> defaultActions(boolean authenticated) {
        if (authenticated) {
            return List.of(
                    new QuickAction("Show Orders", "CHAT_ACTION", "SHOW_ORDERS"),
                    new QuickAction("Payment Status", "CHAT_ACTION", "PAYMENT_STATUS"),
                    new QuickAction("Check Sale", "CHAT_ACTION", "CHECK_SALE"),
                    new QuickAction("Shipping & Returns", "CHAT_ACTION", "POLICIES")
            );
        }
        return List.of(
                new QuickAction("Account Login", "ROUTE", "/login"),
                new QuickAction("Sign Up", "ROUTE", "/signup"),
                new QuickAction("Check Sale", "CHAT_ACTION", "CHECK_SALE"),
                new QuickAction("Shipping & Returns", "CHAT_ACTION", "POLICIES")
        );
    }

    private List<QuickAction> unauthenticatedOrderActions() {
        return List.of(
                new QuickAction("Account Login", "ROUTE", "/login"),
                new QuickAction("Sign Up", "ROUTE", "/signup"),
                new QuickAction("Check Sale", "CHAT_ACTION", "CHECK_SALE")
        );
    }

    private List<QuickAction> authenticatedOrderActions() {
        return List.of(
                new QuickAction("Open My Orders", "ROUTE", "/orders"),
                new QuickAction("Payment Status", "CHAT_ACTION", "PAYMENT_STATUS"),
                new QuickAction("Check Sale", "CHAT_ACTION", "CHECK_SALE")
        );
    }

    private List<QuickAction> saleActions(boolean authenticated) {
        List<QuickAction> actions = new ArrayList<>();
        actions.add(new QuickAction("View All Sale Items", "ROUTE", "/products?onSale=true"));
        if (authenticated) {
            actions.add(new QuickAction("Show Orders", "CHAT_ACTION", "SHOW_ORDERS"));
        } else {
            actions.add(new QuickAction("Account Login", "ROUTE", "/login"));
            actions.add(new QuickAction("Sign Up", "ROUTE", "/signup"));
        }
        return actions;
    }

    private Map<String, String> loadSettingsMap() {
        Map<String, String> map = new LinkedHashMap<>();
        try {
            for (AdminSetting s : settingRepository.findAll()) {
                if (s.getSettingKey() != null && s.getSettingValue() != null) {
                    map.put(s.getSettingKey(), s.getSettingValue());
                }
            }
        } catch (Exception ignored) {}
        return map;
    }

    private List<AdminPromotion> loadActivePromotions() {
        try {
            LocalDate today = LocalDate.now();
            return promotionRepository.findAllByOrderByCreatedAtDesc().stream()
                    .filter(p -> Boolean.TRUE.equals(p.getIsActive()))
                    .filter(p -> p.getExpiresAt() == null || !p.getExpiresAt().isBefore(today))
                    .collect(Collectors.toList());
        } catch (Exception ignored) {
            return Collections.emptyList();
        }
    }

    private String buildProductsContextText(List<Product> products) {
        if (products == null || products.isEmpty()) return "";
        StringBuilder sb = new StringBuilder("Products:\n");
        for (Product p : products) {
            sb.append("- ").append(p.getName())
                    .append(" (Brand: ").append(p.getBrand())
                    .append(", Price: ₹").append(formatAmount(p.getSellingPrice()))
                    .append(", Discount: ").append(p.getDiscountPercentage()).append("%")
                    .append(", Stock: ").append(p.getAvailableStock()).append(")\n");
        }
        return sb.toString();
    }

    private String buildPromosContextText(List<AdminPromotion> promos) {
        if (promos == null || promos.isEmpty()) return "";
        StringBuilder sb = new StringBuilder("Promotions:\n");
        for (AdminPromotion p : promos) {
            sb.append("- Code ").append(p.getCode())
                    .append(" (").append(p.getDiscountValue()).append(" ").append(p.getDiscountType())
                    .append(", min order ₹").append(formatAmount(p.getMinOrder())).append(")\n");
        }
        return sb.toString();
    }

    private String buildOrdersContextText(List<PurchaseOrder> orders) {
        if (orders == null || orders.isEmpty()) return "No orders on account.";
        StringBuilder sb = new StringBuilder("Customer Orders:\n");
        for (PurchaseOrder o : orders) {
            sb.append("- #").append(o.getOrderNumber())
                    .append(" | OrderStatus=").append(o.getOrderStatus())
                    .append(" | PaymentMethod=").append(o.getPaymentMethod())
                    .append(" | PaymentStatus=").append(o.getPaymentStatus())
                    .append(" | Total=₹").append(formatAmount(o.getTotalAmount()));
            if (o.getRefundStatus() != null) {
                sb.append(" | RefundStatus=").append(o.getRefundStatus());
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    private boolean isLocalProviderUrl(String url) {
        if (url == null) return false;
        String lower = url.toLowerCase(Locale.ENGLISH);
        return lower.contains("localhost") || lower.contains("127.0.0.1");
    }

    private boolean hasUsableApiKey(String key) {
        if (key == null || key.isBlank()) return false;
        String trimmed = key.trim();
        return !trimmed.startsWith("hf_your_") && !trimmed.equalsIgnoreCase("your-api-key");
    }

    private String safeFirstName(User user) {
        if (user == null || user.getFullName() == null || user.getFullName().isBlank()) return "there";
        return user.getFullName().trim().split("\\s+")[0];
    }

    private String formatLabel(String enumName) {
        return enumName.replace('_', ' ');
    }

    private String formatAmount(BigDecimal value) {
        if (value == null) return "0";
        return value.stripTrailingZeros().scale() <= 0
                ? String.valueOf(value.longValue())
                : value.toPlainString();
    }

    private String truncate(String s, int max) {
        return (s != null && s.length() > max) ? s.substring(0, max) : s;
    }
}
