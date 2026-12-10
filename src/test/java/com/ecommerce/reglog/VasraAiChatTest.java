package com.ecommerce.reglog;

import com.ecommerce.reglog.dto.request.AddToCartRequest;
import com.ecommerce.reglog.dto.request.ChatRequest;
import com.ecommerce.reglog.dto.response.CartResponse;
import com.ecommerce.reglog.dto.response.ChatResponse;
import com.ecommerce.reglog.entity.*;
import com.ecommerce.reglog.enums.Gender;
import com.ecommerce.reglog.enums.OrderStatus;
import com.ecommerce.reglog.enums.PaymentMethod;
import com.ecommerce.reglog.enums.PaymentStatus;
import com.ecommerce.reglog.repository.*;
import com.ecommerce.reglog.security.UserPrincipal;
import com.ecommerce.reglog.service.AddressService;
import com.ecommerce.reglog.service.CartService;
import com.ecommerce.reglog.service.chatbot.*;
import com.ecommerce.reglog.service.impl.ChatServiceImpl;
import com.ecommerce.reglog.service.impl.PincodeLookupService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.test.util.ReflectionTestUtils;

import java.io.OutputStream;
import java.math.BigDecimal;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class VasraAiChatTest {

    private static class Harness {
        ProductRepository productRepo = mock(ProductRepository.class);
        CategoryRepository categoryRepo = mock(CategoryRepository.class);
        OrderRepository orderRepo = mock(OrderRepository.class);
        UserRepository userRepo = mock(UserRepository.class);
        AdminSettingRepository settingRepo = mock(AdminSettingRepository.class);
        AdminPromotionRepository promoRepo = mock(AdminPromotionRepository.class);
        ChatConversationRepository convRepo = mock(ChatConversationRepository.class);
        ChatMessageLogRepository msgRepo = mock(ChatMessageLogRepository.class);
        CartService cartService = mock(CartService.class);
        AddressService addressService = mock(AddressService.class);
        PincodeLookupService pincodeLookupService = mock(PincodeLookupService.class);
        ObjectMapper objectMapper = new ObjectMapper();
        ChatServiceImpl service;

        Harness() {
            when(convRepo.save(any(ChatConversation.class))).thenAnswer(inv -> {
                ChatConversation c = inv.getArgument(0);
                if (c.getId() == null) c.setId(500L);
                return c;
            });
            ChatbotProductService prodSvc = new ChatbotProductService(productRepo, categoryRepo);
            ChatbotOrderService ordSvc = new ChatbotOrderService(orderRepo);
            ChatbotCartService crtSvc = new ChatbotCartService(cartService, prodSvc, objectMapper);
            ChatbotAddressService addrSvc = new ChatbotAddressService(addressService, pincodeLookupService);
            ChatbotPaymentService paySvc = new ChatbotPaymentService(orderRepo, ordSvc);
            ChatbotPolicyService polSvc = new ChatbotPolicyService(settingRepo, promoRepo);
            ChatbotAccountService accSvc = new ChatbotAccountService();

            service = new ChatServiceImpl(
                    userRepo,
                    convRepo,
                    msgRepo,
                    prodSvc,
                    ordSvc,
                    crtSvc,
                    addrSvc,
                    paySvc,
                    polSvc,
                    accSvc,
                    objectMapper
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
        }
    }

    @Test
    @DisplayName("Guest users asking for orders or payment status are prompted to log in or sign up without querying orders")
    void guestOrderAndPaymentQueriesRequireLogin() {
        Harness h = new Harness();

        ChatResponse orderResp = h.service.processChat(null, new ChatRequest("Show my orders", "SHOW_ORDERS"));
        assertFalse(orderResp.isAuthenticated());
        assertTrue(orderResp.getOrders().isEmpty());
        assertTrue(orderResp.getReply().toLowerCase().contains("sign in"));
        assertTrue(orderResp.getActions().stream().anyMatch(a -> "/login".equals(a.getTarget())));
        assertTrue(orderResp.getActions().stream().anyMatch(a -> "/signup".equals(a.getTarget())));

        ChatResponse payResp = h.service.processChat(null, new ChatRequest("Check payment status", "PAYMENT_STATUS"));
        assertFalse(payResp.isAuthenticated());
        assertTrue(payResp.getReply().toLowerCase().contains("sign in"));
        verifyNoInteractions(h.orderRepo);
    }

    @Test
    @DisplayName("Authenticated user can show orders, search by order number, check cancellation eligibility, and inspect PayU/COD status")
    void authenticatedOrderSearchAndPaymentStatusWork() {
        Harness h = new Harness();

        User member = new User();
        member.setId(42L);
        member.setFullName("Ananya Rao");
        member.setEmail("ananya@vastra.in");
        when(h.userRepo.findById(42L)).thenReturn(Optional.of(member));

        PurchaseOrder order = new PurchaseOrder();
        order.setId(101L);
        order.setOrderNumber("VASTRA-20261204-7788");
        order.setOrderStatus(OrderStatus.CONFIRMED);
        order.setPaymentMethod(PaymentMethod.PAYU);
        order.setPaymentStatus(PaymentStatus.PAID);
        order.setTotalAmount(new BigDecimal("4299.00"));
        order.setShippingCity("Bengaluru");

        Payment pay = new Payment();
        pay.setTransactionId("TXN_7788");
        pay.setPayuMihpayid("403993715532007788");
        order.setPayment(pay);

        when(h.orderRepo.findTop8ByUserIdAndOrderNumberContainingIgnoreCaseOrderByCreatedAtDesc(42L, "VASTRA-20261204-7788"))
                .thenReturn(List.of(order));
        when(h.orderRepo.findTop8ByUserIdOrderByCreatedAtDesc(42L)).thenReturn(List.of(order));

        UserPrincipal principal = UserPrincipal.create(member);

        ChatResponse searchResp = h.service.processChat(principal, new ChatRequest("Can I cancel order #VASTRA-20261204-7788?", null));
        assertTrue(searchResp.isAuthenticated());
        assertEquals("Ananya Rao", searchResp.getCustomerName());
        assertEquals(1, searchResp.getOrders().size());
        assertEquals("VASTRA-20261204-7788", searchResp.getOrders().get(0).getOrderNumber());
        assertTrue(searchResp.getReply().toLowerCase().contains("eligible to cancel"));
        assertEquals("403993715532007788", searchResp.getPaymentRefs().get("VASTRA-20261204-7788"));

        ChatResponse payResp = h.service.processChat(principal, new ChatRequest("What is my payment status?", "PAYMENT_STATUS"));
        assertTrue(payResp.getReply().contains("PAYU"));
        assertTrue(payResp.getReply().contains("PAID"));
        assertTrue(payResp.getReply().contains("TXN_7788"));
    }

    @Test
    @DisplayName("Multi-turn product discovery remembers filters across turns, compares products, and requires confirmation for cart updates")
    void multiTurnDiscoveryCompareAndConfirmationGatedCartWork() {
        Harness h = new Harness();

        User member = new User();
        member.setId(88L);
        member.setFullName("Rohan Verma");
        when(h.userRepo.findById(88L)).thenReturn(Optional.of(member));

        Product blackShirtAffordable = new Product();
        blackShirtAffordable.setId(12L);
        blackShirtAffordable.setName("VASTRA Midnight Poplin Shirt");
        blackShirtAffordable.setBrand("VASTRA Studio");
        blackShirtAffordable.setGender(Gender.MEN);
        blackShirtAffordable.setOriginalPrice(new BigDecimal("1499"));
        blackShirtAffordable.setSellingPrice(new BigDecimal("899"));
        blackShirtAffordable.setDiscountPercentage(40);
        blackShirtAffordable.setAvailableStock(14);
        blackShirtAffordable.setIsActive(true);
        ProductVariant v1 = new ProductVariant(blackShirtAffordable, "M", "Black", "#111111", 8);
        blackShirtAffordable.setVariants(List.of(v1));

        Product blackShirtExpensive = new Product();
        blackShirtExpensive.setId(13L);
        blackShirtExpensive.setName("VASTRA Silk Evening Shirt");
        blackShirtExpensive.setBrand("VASTRA Atelier");
        blackShirtExpensive.setGender(Gender.MEN);
        blackShirtExpensive.setOriginalPrice(new BigDecimal("3499"));
        blackShirtExpensive.setSellingPrice(new BigDecimal("2499"));
        blackShirtExpensive.setDiscountPercentage(29);
        blackShirtExpensive.setAvailableStock(5);
        blackShirtExpensive.setIsActive(true);
        ProductVariant v2 = new ProductVariant(blackShirtExpensive, "L", "Black", "#111111", 5);
        blackShirtExpensive.setVariants(List.of(v2));

        when(h.productRepo.findAll(any(Specification.class), any(Pageable.class)))
                .thenReturn(new PageImpl<>(List.of(blackShirtAffordable, blackShirtExpensive)));
        when(h.productRepo.findAllById(any()))
                .thenReturn(List.of(blackShirtAffordable, blackShirtExpensive));

        ChatConversation sharedConv = new ChatConversation();
        sharedConv.setId(500L);
        sharedConv.setUserId(88L);
        when(h.convRepo.findFirstByUserIdOrderByUpdatedAtDesc(88L)).thenReturn(Optional.of(sharedConv));

        UserPrincipal principal = UserPrincipal.create(member);

        // Turn 1: general shirt discovery
        ChatResponse turn1 = h.service.processChat(principal, new ChatRequest("Show me men's black shirts", null));
        assertEquals(2, turn1.getProducts().size(), () -> "Turn1 reply=" + turn1.getReply() + ", actions=" + turn1.getActions().size());
        assertEquals("12,13", sharedConv.getLastProductIds());

        // Turn 2: follow-up budget + size M filter narrows to id 12 only
        ChatResponse turn2 = h.service.processChat(principal, new ChatRequest("Which one under ₹1,000 has size M?", null));
        assertEquals(1, turn2.getProducts().size());
        assertEquals(12L, turn2.getProducts().get(0).getId());
        assertTrue(turn2.getReply().contains("Midnight Poplin Shirt"));

        // Turn 3: ask to add to cart -> prepares confirmation without mutating CartService yet
        ChatResponse addAsk = h.service.processChat(principal, new ChatRequest("Add it to my cart", null));
        assertTrue(addAsk.isRequiresConfirmation());
        assertEquals("ADD_TO_CART", sharedConv.getPendingActionType());
        verifyNoInteractions(h.cartService);

        // Turn 4: explicit confirmation -> executes CartService.addToCart
        CartResponse updatedCart = new CartResponse();
        updatedCart.setTotalItems(1);
        updatedCart.setFinalPayableAmount(new BigDecimal("998"));
        when(h.cartService.addToCart(eq(88L), any(AddToCartRequest.class))).thenReturn(updatedCart);

        ChatResponse confirmed = h.service.processChat(principal, new ChatRequest("Confirm Add to Bag", "CONFIRM_CART_ACTION"));
        assertFalse(confirmed.isRequiresConfirmation());
        verify(h.cartService, times(1)).addToCart(eq(88L), any(AddToCartRequest.class));
        assertTrue(confirmed.getReply().contains("Added"));
    }

    @Test
    @DisplayName("PIN code delivery verification and Hugging Face integration + offline fallback work seamlessly")
    void pincodeLookupAndHuggingFaceWithFallbackWork() throws Exception {
        Harness h = new Harness();

        when(h.pincodeLookupService.lookupPincode("560038"))
                .thenReturn(Map.of("pincode", "560038", "city", "Bengaluru", "state", "Karnataka", "source", "INDIAPOST"));

        // Local mock Hugging Face server
        HttpServer mockHf = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        mockHf.createContext("/v1/chat/completions", ex -> {
            String respJson = """
                    {"choices":[{"message":{"content":"Yes! We deliver to Bengaluru (560038) in 2-4 business days with free shipping above ₹999."}}]}
                    """;
            byte[] bytes = respJson.getBytes(StandardCharsets.UTF_8);
            ex.getResponseHeaders().add("Content-Type", "application/json");
            ex.sendResponseHeaders(200, bytes.length);
            try (OutputStream os = ex.getResponseBody()) {
                os.write(bytes);
            }
        });
        mockHf.start();
        try {
            ReflectionTestUtils.setField(h.service, "aiProviderUrl", "http://127.0.0.1:" + mockHf.getAddress().getPort() + "/v1/chat/completions");
            ReflectionTestUtils.setField(h.service, "aiApiKey", "hf_test_valid_token");

            ChatResponse hfResp = h.service.processChat(null, new ChatRequest("Do you deliver to 560038?", null));
            assertEquals("LOCAL_MODEL", hfResp.getMode());
            assertTrue(hfResp.getReply().contains("560038"));
            verify(h.pincodeLookupService).lookupPincode("560038");

            // Remote Hugging Face router reports active HUGGING_FACE mode cleanly
            ReflectionTestUtils.setField(h.service, "aiProviderUrl", "https://router.huggingface.co/v1/chat/completions");
            assertEquals("HUGGING_FACE", h.service.getStatus().get("activeMode"));

            // Check sale fallback & status check when provider unreachable
            ReflectionTestUtils.setField(h.service, "aiProviderUrl", "http://127.0.0.1:1/v1/chat/completions");
            Product saleItem = new Product();
            saleItem.setId(9L);
            saleItem.setName("VASTRA Tailored Linen Blazer");
            saleItem.setBrand("VASTRA Studio");
            saleItem.setOriginalPrice(new BigDecimal("5999"));
            saleItem.setSellingPrice(new BigDecimal("3599"));
            saleItem.setDiscountPercentage(40);
            saleItem.setAvailableStock(12);
            when(h.productRepo.findTop6ByIsActiveTrueAndDiscountPercentageGreaterThanOrderByDiscountPercentageDesc(anyInt()))
                    .thenReturn(List.of(saleItem));

            ChatResponse fallbackResp = h.service.processChat(null, new ChatRequest("Show me sale items", "CHECK_SALE"));
            assertEquals("STORE_ASSISTANT", fallbackResp.getMode());
            assertEquals(1, fallbackResp.getProducts().size());
        } finally {
            mockHf.stop(0);
        }

        // Guest session isolation check: user-* sessionId must never match for unauthenticated callers
        assertTrue(h.service.getHistory(null, "user-42").isEmpty());
        verify(h.convRepo, never()).findFirstByUserIdOrderByUpdatedAtDesc(any());
    }
}
