package com.ecommerce.reglog;

import com.ecommerce.reglog.controller.AdminAnalyticsController;
import com.ecommerce.reglog.controller.PaymentController;
import com.ecommerce.reglog.dto.request.PayuVerifyRequest;
import com.ecommerce.reglog.dto.response.OrderResponse;
import com.ecommerce.reglog.dto.response.PayuInitiateResponse;
import com.ecommerce.reglog.entity.Payment;
import com.ecommerce.reglog.entity.PurchaseOrder;
import com.ecommerce.reglog.entity.User;
import com.ecommerce.reglog.enums.OrderStatus;
import com.ecommerce.reglog.enums.PaymentMethod;
import com.ecommerce.reglog.enums.PaymentStatus;
import com.ecommerce.reglog.exception.BadRequestException;
import com.ecommerce.reglog.repository.*;
import com.ecommerce.reglog.service.AdminMetricsService;
import com.ecommerce.reglog.service.OrderNotificationService;
import com.ecommerce.reglog.service.OrderService;
import com.ecommerce.reglog.service.impl.PaymentServiceImpl;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class PaymentFlowTest {

    private OrderRepository orderRepository;
    private PaymentRepository paymentRepository;
    private CartRepository cartRepository;
    private CartItemRepository cartItemRepository;
    private OrderNotificationService orderNotificationService;
    private PaymentServiceImpl paymentService;

    @BeforeEach
    void setUp() {
        orderRepository = mock(OrderRepository.class);
        paymentRepository = mock(PaymentRepository.class);
        cartRepository = mock(CartRepository.class);
        cartItemRepository = mock(CartItemRepository.class);
        orderNotificationService = mock(OrderNotificationService.class);

        paymentService = new PaymentServiceImpl(
                orderRepository,
                paymentRepository,
                cartRepository,
                cartItemRepository,
                orderNotificationService
        );

        ReflectionTestUtils.setField(paymentService, "payuMode", "test");
        ReflectionTestUtils.setField(paymentService, "merchantKey", "gtKFFx");
        ReflectionTestUtils.setField(paymentService, "merchantSalt", "4R38IvwiV57FwVpsgOvTXBdLE4tHUXFW");
        ReflectionTestUtils.setField(paymentService, "paymentUrl", "https://test.payu.in/_payment");
        ReflectionTestUtils.setField(paymentService, "successUrl", "http://localhost:8080/api/payments/payu/response");
        ReflectionTestUtils.setField(paymentService, "failureUrl", "http://localhost:8080/api/payments/payu/response");
        ReflectionTestUtils.setField(paymentService, "frontendSuccessUrl", "http://localhost:5173/payment/success");
        ReflectionTestUtils.setField(paymentService, "frontendFailureUrl", "http://localhost:5173/payment/failure");
        ReflectionTestUtils.setField(paymentService, "currency", "INR");
    }

    private PurchaseOrder buildOrder(Long id, OrderStatus status, PaymentMethod method, PaymentStatus paymentStatus) {
        User user = new User();
        user.setId(5L);
        user.setEmail("customer@vastra.in");
        user.setFullName("Vastra Patron");
        user.setPhone("9876543210");

        PurchaseOrder order = new PurchaseOrder();
        order.setId(id);
        order.setOrderNumber("VASTRA-20261201-00" + id);
        order.setUser(user);
        order.setOrderStatus(status);
        order.setPaymentMethod(method);
        order.setPaymentStatus(paymentStatus);
        order.setTotalAmount(new BigDecimal("2899.00"));
        order.setShippingFullName("Vastra Patron");
        order.setShippingMobileNumber("9876543210");
        return order;
    }

    @Test
    @DisplayName("Retry payment initiation is rejected once an order is shipped, delivered, cancelled, or returned")
    void initiatePayuPaymentRejectsProgressedStatuses() {
        List<OrderStatus> blocked = List.of(
                OrderStatus.SHIPPED,
                OrderStatus.OUT_FOR_DELIVERY,
                OrderStatus.DELIVERED,
                OrderStatus.CANCELLED,
                OrderStatus.RETURNED
        );

        for (OrderStatus status : blocked) {
            PurchaseOrder order = buildOrder(13L, status, PaymentMethod.PAYU, PaymentStatus.PENDING);
            when(orderRepository.findByIdAndUserId(13L, 5L)).thenReturn(Optional.of(order));

            BadRequestException ex = assertThrows(
                    BadRequestException.class,
                    () -> paymentService.initiatePayuPayment(5L, 13L),
                    "Expected rejection for order status " + status
            );
            assertTrue(ex.getMessage().toLowerCase().contains("cannot be updated"));
        }
        verify(paymentRepository, never()).save(any());
    }

    @Test
    @DisplayName("PayU initiation returns mode='test' with signed payload for pre-shipment pending order")
    void initiatePayuPaymentReturnsTestModeForPlacedOrder() {
        PurchaseOrder order = buildOrder(21L, OrderStatus.ORDER_PLACED, PaymentMethod.PAYU, PaymentStatus.PENDING);
        when(orderRepository.findByIdAndUserId(21L, 5L)).thenReturn(Optional.of(order));
        when(paymentRepository.findByOrderId(21L)).thenReturn(Optional.empty());
        when(paymentRepository.save(any(Payment.class))).thenAnswer(inv -> inv.getArgument(0));

        PayuInitiateResponse response = paymentService.initiatePayuPayment(5L, 21L);

        assertEquals("test", response.getMode());
        assertEquals("https://test.payu.in/_payment", response.getPaymentUrl());
        assertEquals("2899.00", response.getAmount());
        assertEquals("21", response.getUdf1());
        assertNotNull(response.getHash());
        assertEquals(128, response.getHash().length());
    }

    @Test
    @DisplayName("PayU response controller handles empty GET cancel redirects via 303 See Other back to frontend")
    void controllerHandlesEmptyCallbackRedirectCleanly() throws Exception {
        PaymentController controller = new PaymentController(paymentService);
        HttpServletResponse servletResponse = mock(HttpServletResponse.class);

        ResponseEntity<Void> response = controller.handlePayuCallback(Collections.emptyMap(), servletResponse);

        assertEquals(HttpStatus.SEE_OTHER, response.getStatusCode());
        assertNotNull(response.getHeaders().getLocation());
        assertTrue(response.getHeaders().getLocation().toString().startsWith("http://localhost:5173/payment/failure"));
    }

    @Test
    @DisplayName("Live mode rejects unhashed direct payment simulation")
    void verifyPayuPaymentLiveModeRejectsSimulatedSuccess() {
        ReflectionTestUtils.setField(paymentService, "payuMode", "live");
        PurchaseOrder order = buildOrder(30L, OrderStatus.ORDER_PLACED, PaymentMethod.PAYU, PaymentStatus.PENDING);
        when(orderRepository.findByIdAndUserId(30L, 5L)).thenReturn(Optional.of(order));

        PayuVerifyRequest req = new PayuVerifyRequest();
        req.setOrderId(30L);
        req.setTxnid("TXN_SIM_30");
        req.setStatus("success");

        BadRequestException ex = assertThrows(
                BadRequestException.class,
                () -> paymentService.verifyPayuPayment(5L, req)
        );
        assertTrue(ex.getMessage().contains("Test Mode"));
    }

    @Test
    @DisplayName("Switching a pending online order to COD updates order.paymentMethod to COD and blocks delivered orders")
    void processCodPaymentSwitchesMethodAndRejectsDeliveredOrder() {
        PurchaseOrder failedOnline = buildOrder(41L, OrderStatus.ORDER_PLACED, PaymentMethod.PAYU, PaymentStatus.FAILED);
        when(orderRepository.findByIdAndUserId(41L, 5L)).thenReturn(Optional.of(failedOnline));
        when(paymentRepository.findByOrderId(41L)).thenReturn(Optional.empty());
        when(paymentRepository.save(any(Payment.class))).thenAnswer(inv -> inv.getArgument(0));
        when(orderRepository.save(any(PurchaseOrder.class))).thenAnswer(inv -> inv.getArgument(0));

        OrderResponse response = paymentService.processCodPayment(5L, 41L);

        assertEquals(PaymentMethod.COD, failedOnline.getPaymentMethod());
        assertEquals(PaymentStatus.PENDING, failedOnline.getPaymentStatus());
        assertEquals(OrderStatus.ORDER_PLACED, failedOnline.getOrderStatus());
        assertEquals("COD", response.getPaymentMethod());
        verify(orderNotificationService).triggerOrderConfirmation(failedOnline);

        PurchaseOrder alreadyDelivered = buildOrder(42L, OrderStatus.DELIVERED, PaymentMethod.PAYU, PaymentStatus.PENDING);
        when(orderRepository.findByIdAndUserId(42L, 5L)).thenReturn(Optional.of(alreadyDelivered));
        assertThrows(BadRequestException.class, () -> paymentService.processCodPayment(5L, 42L));
    }

    @Test
    @DisplayName("Admin marking a COD order as DELIVERED automatically marks payment as PAID/SUCCESS")
    void adminMarkingCodDeliveredMarksPaymentPaid() {
        PurchaseOrder codOrder = buildOrder(55L, OrderStatus.SHIPPED, PaymentMethod.COD, PaymentStatus.PENDING);
        Payment payment = new Payment();
        payment.setId(9L);
        payment.setOrder(codOrder);
        payment.setStatus(PaymentStatus.PENDING);

        when(orderRepository.findById(55L)).thenReturn(Optional.of(codOrder));
        when(orderRepository.save(any(PurchaseOrder.class))).thenAnswer(inv -> inv.getArgument(0));
        when(paymentRepository.findByOrderId(55L)).thenReturn(Optional.of(payment));
        when(paymentRepository.save(any(Payment.class))).thenAnswer(inv -> inv.getArgument(0));

        AdminAnalyticsController controller = new AdminAnalyticsController(
                orderRepository,
                mock(ProductRepository.class),
                mock(ProductImageRepository.class),
                mock(UserRepository.class),
                mock(CategoryRepository.class),
                mock(AdminExpenseRepository.class),
                mock(AdminMetricsService.class),
                mock(OrderService.class),
                orderNotificationService,
                paymentRepository
        );

        controller.updateOrderStatus(55L, OrderStatus.DELIVERED);

        assertEquals(OrderStatus.DELIVERED, codOrder.getOrderStatus());
        assertEquals(PaymentStatus.PAID, codOrder.getPaymentStatus());
        assertEquals(PaymentStatus.SUCCESS, payment.getStatus());
        verify(paymentRepository).save(payment);
    }
}
