package com.ecommerce.reglog;

import com.ecommerce.reglog.entity.*;
import com.ecommerce.reglog.enums.Gender;
import com.ecommerce.reglog.enums.OrderStatus;
import com.ecommerce.reglog.enums.PaymentMethod;
import com.ecommerce.reglog.enums.PaymentStatus;
import com.ecommerce.reglog.repository.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("dev")
class CustomerAccountIntegrationTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;
    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private CategoryRepository categoryRepository;
    @Autowired private ProductRepository productRepository;
    @Autowired private OrderRepository orderRepository;
    @Autowired private AdminPromotionRepository promotionRepository;
    @Autowired private OtpVerificationRepository otpVerificationRepository;

    private String loginAndGetToken(String email, String password) throws Exception {
        MvcResult result = mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of(
                                "identifier", email,
                                "authMode", "PASSWORD",
                                "password", password
                        ))))
                .andExpect(status().isOk())
                .andReturn();
        JsonNode root = objectMapper.readTree(result.getResponse().getContentAsString());
        return root.get("token").asText();
    }

    @Test
    @DisplayName("Should support full My Account workflow: profile, verified contact OTP, sessions, reviews, coupons, payments, notifications, invoice & support")
    void shouldExecuteCompleteAccountFlows() throws Exception {
        String uniqueSuffix = String.valueOf(System.currentTimeMillis());
        String email = "account.tester." + uniqueSuffix + "@vastra.test";
        String password = "Luxury@2026";

        User user = new User("Aarav Mehta", email, "+919876501234", passwordEncoder.encode(password), "PASSWORD");
        user.setIsEmailVerified(true);
        user.setIsPhoneVerified(true);
        user = userRepository.save(user);

        // Login creates session A and session B
        String tokenA = loginAndGetToken(email, password);
        String tokenB = loginAndGetToken(email, password);

        // 1. Update extended profile fields
        mockMvc.perform(put("/api/v1/users/profile")
                        .header("Authorization", "Bearer " + tokenA)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of(
                                "fullName", "Aarav Vikram Mehta",
                                "gender", "MALE",
                                "dateOfBirth", "1994-06-15"
                        ))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.fullName").value("Aarav Vikram Mehta"))
                .andExpect(jsonPath("$.data.gender").value("MALE"))
                .andExpect(jsonPath("$.data.dateOfBirth").value("1994-06-15"));

        // 2. Contact change OTP verification
        String updatedEmail = "aarav.verified." + uniqueSuffix + "@vastra.test";
        mockMvc.perform(post("/api/v1/account/contact-change/send-otp")
                        .header("Authorization", "Bearer " + tokenA)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of(
                                "type", "EMAIL",
                                "newValue", updatedEmail
                        ))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));

        String otpCode = otpVerificationRepository
                .findTopByIdentifierAndPurposeAndIsConsumedFalseOrderByCreatedAtDesc(
                        user.getId() + ":" + updatedEmail, "CONTACT_CHANGE_EMAIL")
                .orElseThrow()
                .getOtpCode();

        MvcResult verifyRes = mockMvc.perform(post("/api/v1/account/contact-change/verify")
                        .header("Authorization", "Bearer " + tokenA)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of(
                                "type", "EMAIL",
                                "newValue", updatedEmail,
                                "otpCode", otpCode
                        ))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.value").value(updatedEmail))
                .andReturn();
        String refreshedToken = objectMapper.readTree(verifyRes.getResponse().getContentAsString())
                .path("data").path("token").asText();

        // 3. Payment preferences reject raw card numbers and save safe masked UPI preference
        mockMvc.perform(post("/api/v1/account/payment-preferences")
                        .header("Authorization", "Bearer " + refreshedToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of(
                                "methodType", "PAYU_UPI",
                                "label", "4111222233334444",
                                "maskedReference", "4111222233334444"
                        ))))
                .andExpect(status().isBadRequest());

        mockMvc.perform(post("/api/v1/account/payment-preferences")
                        .header("Authorization", "Bearer " + refreshedToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of(
                                "methodType", "PAYU_UPI",
                                "label", "Primary HDFC UPI",
                                "maskedReference", "aarav@okhdfcbank",
                                "isDefault", true
                        ))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.label").value("Primary HDFC UPI"));

        // 4. Create catalog products, coupon, and a delivered order for invoice, exchange & verified review tests
        Category cat = categoryRepository.findAll().stream().findFirst().orElseGet(() -> {
            Category c = new Category();
            c.setName("Couture Test");
            c.setSlug("couture-test-" + uniqueSuffix);
            return categoryRepository.save(c);
        });

        Product deliveredProduct = new Product();
        deliveredProduct.setName("Midnight Silk Tuxedo");
        deliveredProduct.setSlug("midnight-silk-tuxedo-" + uniqueSuffix);
        deliveredProduct.setBrand("VASTRA ATELIER");
        deliveredProduct.setCategory(cat);
        deliveredProduct.setOriginalPrice(new BigDecimal("8500"));
        deliveredProduct.setSellingPrice(new BigDecimal("6999"));
        deliveredProduct.setAvailableStock(10);
        deliveredProduct.setGender(Gender.MEN);
        deliveredProduct = productRepository.save(deliveredProduct);

        Product unpurchasedProduct = new Product();
        unpurchasedProduct.setName("Unpurchased Linen Coat");
        unpurchasedProduct.setSlug("unpurchased-linen-" + uniqueSuffix);
        unpurchasedProduct.setBrand("VASTRA ATELIER");
        unpurchasedProduct.setCategory(cat);
        unpurchasedProduct.setOriginalPrice(new BigDecimal("6000"));
        unpurchasedProduct.setSellingPrice(new BigDecimal("5200"));
        unpurchasedProduct.setAvailableStock(8);
        unpurchasedProduct.setGender(Gender.MEN);
        unpurchasedProduct = productRepository.save(unpurchasedProduct);

        AdminPromotion promo = new AdminPromotion();
        promo.setCode("ATELIER" + uniqueSuffix.substring(uniqueSuffix.length() - 4));
        promo.setDiscountType("PERCENT");
        promo.setDiscountValue(new BigDecimal("15"));
        promo.setMinOrder(new BigDecimal("2999"));
        promo.setIsActive(true);
        promo.setExpiresAt(LocalDate.now().plusDays(15));
        promotionRepository.save(promo);

        PurchaseOrder order = new PurchaseOrder();
        order.setOrderNumber("VASTRA-ACC-" + uniqueSuffix);
        order.setUser(user);
        order.setOrderStatus(OrderStatus.DELIVERED);
        order.setSubtotal(new BigDecimal("6999.00"));
        order.setDiscountAmount(new BigDecimal("1501.00"));
        order.setDeliveryCharge(BigDecimal.ZERO);
        order.setTotalAmount(new BigDecimal("6999.00"));
        order.setPaymentMethod(PaymentMethod.PAYU);
        order.setPaymentStatus(PaymentStatus.PAID);
        order.setShippingFullName("Aarav Mehta");
        order.setShippingMobileNumber("+919876501234");
        order.setShippingStreetAddress("42 Lavelle Road");
        order.setShippingCity("Bengaluru");
        order.setShippingState("Karnataka");
        order.setShippingPostalCode("560001");
        order.setShippingCountry("India");
        order.setPromoCode(promo.getCode());

        OrderItem orderItem = new OrderItem();
        orderItem.setOrder(order);
        orderItem.setProduct(deliveredProduct);
        orderItem.setProductName(deliveredProduct.getName());
        orderItem.setProductBrand(deliveredProduct.getBrand());
        orderItem.setSelectedSize("M");
        orderItem.setSelectedColor("Obsidian Black");
        orderItem.setUnitPrice(new BigDecimal("6999.00"));
        orderItem.setQuantity(1);
        orderItem.setTotalPrice(new BigDecimal("6999.00"));
        order.getItems().add(orderItem);
        order = orderRepository.save(order);

        // Verified purchaser check: unpurchased product rejected, delivered product succeeds -> edit -> delete
        mockMvc.perform(post("/api/v1/account/reviews")
                        .header("Authorization", "Bearer " + refreshedToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of(
                                "productId", unpurchasedProduct.getId(),
                                "rating", 5,
                                "comment", "Should fail without delivery"
                        ))))
                .andExpect(status().isBadRequest());

        MvcResult revRes = mockMvc.perform(post("/api/v1/account/reviews")
                        .header("Authorization", "Bearer " + refreshedToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of(
                                "productId", deliveredProduct.getId(),
                                "rating", 5,
                                "comment", "Impeccable drape and stitching."
                        ))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.verifiedPurchase").value(true))
                .andReturn();
        long reviewId = objectMapper.readTree(revRes.getResponse().getContentAsString()).path("data").path("id").asLong();

        mockMvc.perform(put("/api/v1/account/reviews/" + reviewId)
                        .header("Authorization", "Bearer " + refreshedToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of(
                                "rating", 4,
                                "comment", "Updated fit feedback."
                        ))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.rating").value(4));

        // 5. Coupons, Invoice, Exchange, Notifications, Support Ticket
        mockMvc.perform(get("/api/v1/account/coupons")
                        .header("Authorization", "Bearer " + refreshedToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.used[0].code").value(promo.getCode()));

        mockMvc.perform(get("/api/orders/" + order.getId() + "/invoice")
                        .header("Authorization", "Bearer " + refreshedToken))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("VASTRA-ACC-" + uniqueSuffix)));

        mockMvc.perform(post("/api/orders/" + order.getId() + "/exchange")
                        .header("Authorization", "Bearer " + refreshedToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of("reason", "Need size L instead of M"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.exchangeRequested").value(true));

        mockMvc.perform(post("/api/v1/account/support/tickets")
                        .header("Authorization", "Bearer " + refreshedToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of(
                                "category", "Orders & Shipping",
                                "subject", "Alteration request inquiry",
                                "orderNumber", order.getOrderNumber(),
                                "message", "Please arrange trouser hemming alteration next week."
                        ))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.status").value("OPEN"));

        mockMvc.perform(get("/api/v1/account/notifications")
                        .header("Authorization", "Bearer " + refreshedToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.notifications", not(empty())))
                .andExpect(jsonPath("$.data.unreadCount", greaterThan(0)));

        mockMvc.perform(patch("/api/v1/account/notifications/read-all")
                        .header("Authorization", "Bearer " + refreshedToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.unreadCount").value(0));

        // 6. Logout other sessions invalidates tokenB while returning fresh token that remains valid
        MvcResult logoutOthers = mockMvc.perform(post("/api/v1/account/sessions/logout-others")
                        .header("Authorization", "Bearer " + refreshedToken))
                .andExpect(status().isOk())
                .andReturn();
        String postResetToken = objectMapper.readTree(logoutOthers.getResponse().getContentAsString())
                .path("data").path("token").asText();

        mockMvc.perform(get("/api/v1/users/profile")
                        .header("Authorization", "Bearer " + tokenB))
                .andExpect(status().isUnauthorized());

        mockMvc.perform(get("/api/v1/users/profile")
                        .header("Authorization", "Bearer " + postResetToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.email").value(updatedEmail));
    }
}
