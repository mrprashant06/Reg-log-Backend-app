package com.ecommerce.reglog;

import com.ecommerce.reglog.dto.request.ChatRequest;
import com.ecommerce.reglog.dto.response.ChatResponse;
import com.ecommerce.reglog.entity.*;
import com.ecommerce.reglog.enums.OrderStatus;
import com.ecommerce.reglog.enums.PaymentMethod;
import com.ecommerce.reglog.enums.PaymentStatus;
import com.ecommerce.reglog.repository.*;
import com.ecommerce.reglog.security.UserPrincipal;
import com.ecommerce.reglog.service.impl.ChatServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

class VasraAiChatTest {

    private ChatServiceImpl buildService(
            ProductRepository productRepo,
            OrderRepository orderRepo,
            UserRepository userRepo,
            AdminSettingRepository settingRepo,
            AdminPromotionRepository promoRepo) {

        ChatServiceImpl service = new ChatServiceImpl(
                productRepo, orderRepo, userRepo, settingRepo, promoRepo, new ObjectMapper()
        );
        ReflectionTestUtils.setField(service, "aiChatEnabled", true);
        ReflectionTestUtils.setField(service, "aiProviderUrl", "https://router.huggingface.co/v1/chat/completions");
        ReflectionTestUtils.setField(service, "aiModelName", "Qwen/Qwen2.5-3B-Instruct");
        ReflectionTestUtils.setField(service, "aiApiKey", "");
        ReflectionTestUtils.setField(service, "aiTimeoutSeconds", 15);
        ReflectionTestUtils.setField(service, "storeName", "VASTRA");
        ReflectionTestUtils.setField(service, "supportEmail", "concierge@vastra-atelier.com");
        ReflectionTestUtils.setField(service, "supportPhone", "+91 80 4920 1800");
        ReflectionTestUtils.setField(service, "refundTimelinePolicy", "5-7 business days after gateway verification");
        return service;
    }

    @Test
    @DisplayName("Guest users asking for orders or payment status are prompted to log in or sign up without querying orders")
    void guestOrderAndPaymentQueriesRequireLogin() {
        OrderRepository orderRepo = mock(OrderRepository.class);
        ChatServiceImpl service = buildService(
                mock(ProductRepository.class),
                orderRepo,
                mock(UserRepository.class),
                mock(AdminSettingRepository.class),
                mock(AdminPromotionRepository.class)
        );

        ChatResponse orderResp = service.processChat(null, new ChatRequest("Show my orders", "SHOW_ORDERS"));
        assertFalse(orderResp.isAuthenticated());
        assertTrue(orderResp.getOrders().isEmpty());
        assertTrue(orderResp.getReply().toLowerCase().contains("sign in"));
        assertTrue(orderResp.getActions().stream().anyMatch(a -> "/login".equals(a.getTarget())));
        assertTrue(orderResp.getActions().stream().anyMatch(a -> "/signup".equals(a.getTarget())));

        ChatResponse payResp = service.processChat(null, new ChatRequest("Check payment status", "PAYMENT_STATUS"));
        assertFalse(payResp.isAuthenticated());
        assertTrue(payResp.getReply().toLowerCase().contains("sign in"));
        verifyNoInteractions(orderRepo);
    }

    @Test
    @DisplayName("Authenticated user can show orders, search by order number, and check PayU/COD payment status")
    void authenticatedOrderSearchAndPaymentStatusWork() {
        UserRepository userRepo = mock(UserRepository.class);
        OrderRepository orderRepo = mock(OrderRepository.class);

        User member = new User();
        member.setId(42L);
        member.setFullName("Ananya Rao");
        member.setEmail("ananya@vastra.in");
        when(userRepo.findById(42L)).thenReturn(Optional.of(member));

        PurchaseOrder order = new PurchaseOrder();
        order.setId(101L);
        order.setOrderNumber("VASTRA-20261204-7788");
        order.setOrderStatus(OrderStatus.CONFIRMED);
        order.setPaymentMethod(PaymentMethod.PAYU);
        order.setPaymentStatus(PaymentStatus.PAID);
        order.setTotalAmount(new BigDecimal("4299.00"));

        Payment pay = new Payment();
        pay.setTransactionId("TXN_7788");
        pay.setPayuMihpayid("403993715532007788");
        order.setPayment(pay);

        when(orderRepo.findTop8ByUserIdAndOrderNumberContainingIgnoreCaseOrderByCreatedAtDesc(42L, "VASTRA-20261204-7788"))
                .thenReturn(List.of(order));
        when(orderRepo.findTop8ByUserIdOrderByCreatedAtDesc(42L)).thenReturn(List.of(order));

        ChatServiceImpl service = buildService(
                mock(ProductRepository.class),
                orderRepo,
                userRepo,
                mock(AdminSettingRepository.class),
                mock(AdminPromotionRepository.class)
        );
        UserPrincipal principal = UserPrincipal.create(member);

        ChatResponse searchResp = service.processChat(principal, new ChatRequest("Search order #VASTRA-20261204-7788", "SEARCH_ORDER"));
        assertTrue(searchResp.isAuthenticated());
        assertEquals("Ananya Rao", searchResp.getCustomerName());
        assertEquals(1, searchResp.getOrders().size());
        assertEquals("VASTRA-20261204-7788", searchResp.getOrders().get(0).getOrderNumber());
        assertEquals("403993715532007788", searchResp.getPaymentRefs().get("VASTRA-20261204-7788"));

        ChatResponse payResp = service.processChat(principal, new ChatRequest("What is my payment status?", "PAYMENT_STATUS"));
        assertTrue(payResp.getReply().contains("PAYU"));
        assertTrue(payResp.getReply().contains("PAID"));
        assertTrue(payResp.getReply().contains("TXN_7788"));
    }

    @Test
    @DisplayName("Check sale returns discounted catalog items, active promotions, and accurate AI configuration status")
    void checkSaleAndModelStatusWork() {
        ProductRepository productRepo = mock(ProductRepository.class);
        AdminPromotionRepository promoRepo = mock(AdminPromotionRepository.class);

        Product saleItem = new Product();
        saleItem.setId(9L);
        saleItem.setName("VASTRA Tailored Linen Blazer");
        saleItem.setBrand("VASTRA Studio");
        saleItem.setOriginalPrice(new BigDecimal("5999"));
        saleItem.setSellingPrice(new BigDecimal("3599"));
        saleItem.setDiscountPercentage(40);
        saleItem.setAvailableStock(12);
        when(productRepo.findTop6ByIsActiveTrueAndDiscountPercentageGreaterThanOrderByDiscountPercentageDesc(anyInt()))
                .thenReturn(List.of(saleItem));

        AdminPromotion promo = new AdminPromotion();
        promo.setCode("WINTER20");
        promo.setDiscountType("PERCENT");
        promo.setDiscountValue(new BigDecimal("20"));
        promo.setMinOrder(new BigDecimal("1999"));
        promo.setIsActive(true);
        when(promoRepo.findAllByOrderByCreatedAtDesc()).thenReturn(List.of(promo));

        ChatServiceImpl service = buildService(
                productRepo,
                mock(OrderRepository.class),
                mock(UserRepository.class),
                mock(AdminSettingRepository.class),
                promoRepo
        );

        ChatResponse saleResp = service.processChat(null, new ChatRequest("Check sale offers", "CHECK_SALE"));
        assertEquals(1, saleResp.getProducts().size());
        assertEquals("VASTRA Tailored Linen Blazer", saleResp.getProducts().get(0).getName());
        assertTrue(saleResp.getReply().contains("WINTER20"));
        assertEquals("STORE_ASSISTANT", saleResp.getMode());

        Map<String, Object> status = service.getStatus();
        assertEquals(Boolean.FALSE, status.get("modelConfigured"));
        assertEquals("STORE_ASSISTANT", status.get("activeMode"));

        ReflectionTestUtils.setField(service, "aiProviderUrl", "http://localhost:11434/v1/chat/completions");
        Map<String, Object> localStatus = service.getStatus();
        assertEquals(Boolean.TRUE, localStatus.get("modelConfigured"));
        assertEquals("LOCAL_MODEL", localStatus.get("activeMode"));
    }
}
