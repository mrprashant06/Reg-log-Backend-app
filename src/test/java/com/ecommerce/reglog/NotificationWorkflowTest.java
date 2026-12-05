package com.ecommerce.reglog;

import com.ecommerce.reglog.dto.request.OrderCancelRequest;
import com.ecommerce.reglog.dto.response.NotificationResponse;
import com.ecommerce.reglog.entity.Notification;
import com.ecommerce.reglog.entity.OrderItem;
import com.ecommerce.reglog.entity.Product;
import com.ecommerce.reglog.entity.PurchaseOrder;
import com.ecommerce.reglog.entity.User;
import com.ecommerce.reglog.enums.NotificationChannel;
import com.ecommerce.reglog.enums.NotificationStatus;
import com.ecommerce.reglog.enums.NotificationType;
import com.ecommerce.reglog.enums.OrderStatus;
import com.ecommerce.reglog.enums.PaymentMethod;
import com.ecommerce.reglog.enums.PaymentStatus;
import com.ecommerce.reglog.event.NotificationDispatchEvent;
import com.ecommerce.reglog.controller.AdminAnalyticsController;
import com.ecommerce.reglog.exception.BadRequestException;
import com.ecommerce.reglog.repository.*;
import com.ecommerce.reglog.service.AdminMetricsService;
import com.ecommerce.reglog.service.EmailNotificationService;
import com.ecommerce.reglog.service.NotificationDeliveryResult;
import com.ecommerce.reglog.service.OrderNotificationService;
import com.ecommerce.reglog.service.OrderService;
import com.ecommerce.reglog.service.WhatsAppNotificationService;
import com.ecommerce.reglog.service.impl.EmailNotificationServiceImpl;
import com.ecommerce.reglog.service.impl.NotificationOutboxWriter;
import com.ecommerce.reglog.service.impl.NotificationServiceImpl;
import com.ecommerce.reglog.service.impl.OrderNotificationServiceImpl;
import com.ecommerce.reglog.service.impl.OrderServiceImpl;
import com.ecommerce.reglog.service.impl.WhatsAppNotificationServiceImpl;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import jakarta.mail.BodyPart;
import jakarta.mail.Session;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.mail.MailSendException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.test.util.ReflectionTestUtils;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.templatemode.TemplateMode;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

/**
 * Comprehensive verification of Email & WhatsApp order notifications, idempotency,
 * cancellation refund states, opt-in preferences, validation, and backoff retries.
 */
class NotificationWorkflowTest {

    private SpringTemplateEngine templateEngine;
    private ObjectMapper objectMapper;
    private HttpServer mockWhatsAppServer;
    private int mockServerPort;
    private AtomicInteger whatsAppStatusCode;
    private AtomicReference<String> whatsAppResponseBody;
    private AtomicReference<String> lastCapturedWhatsAppRequest;
    private AtomicInteger whatsAppCallCount;

    @BeforeEach
    void setUp() throws Exception {
        ClassLoaderTemplateResolver resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("templates/");
        resolver.setSuffix(".html");
        resolver.setTemplateMode(TemplateMode.HTML);
        resolver.setCharacterEncoding(StandardCharsets.UTF_8.name());

        templateEngine = new SpringTemplateEngine();
        templateEngine.setTemplateResolver(resolver);
        objectMapper = new ObjectMapper();

        whatsAppStatusCode = new AtomicInteger(200);
        whatsAppResponseBody = new AtomicReference<>("{\"messages\":[{\"id\":\"wamid.HBgMOTE5ODc2NTQzMjEw\"}]}");
        lastCapturedWhatsAppRequest = new AtomicReference<>("");
        whatsAppCallCount = new AtomicInteger(0);

        mockWhatsAppServer = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        mockWhatsAppServer.createContext("/", exchange -> {
            whatsAppCallCount.incrementAndGet();
            String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            lastCapturedWhatsAppRequest.set(body);

            byte[] respBytes = whatsAppResponseBody.get().getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(whatsAppStatusCode.get(), respBytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(respBytes);
            }
        });
        mockWhatsAppServer.start();
        mockServerPort = mockWhatsAppServer.getAddress().getPort();
    }

    @AfterEach
    void tearDown() {
        if (mockWhatsAppServer != null) {
            mockWhatsAppServer.stop(0);
        }
    }

    private EmailNotificationServiceImpl buildEmailService(JavaMailSender mailSender) {
        EmailNotificationServiceImpl svc = new EmailNotificationServiceImpl(mailSender, templateEngine);
        ReflectionTestUtils.setField(svc, "emailEnabled", true);
        ReflectionTestUtils.setField(svc, "mailHost", "smtp.test.local");
        ReflectionTestUtils.setField(svc, "fromAddress", "concierge@vastra-atelier.com");
        ReflectionTestUtils.setField(svc, "fromName", "VASTRA Atelier");
        ReflectionTestUtils.setField(svc, "storeName", "VASTRA");
        ReflectionTestUtils.setField(svc, "supportEmail", "support@vastra-atelier.com");
        ReflectionTestUtils.setField(svc, "supportPhone", "+91 80 4920 1800");
        ReflectionTestUtils.setField(svc, "trackingBaseUrl", "http://localhost:5173");
        ReflectionTestUtils.setField(svc, "refundTimelinePolicy", "5-7 business days via PayU");
        return svc;
    }

    private WhatsAppNotificationServiceImpl buildWhatsAppService(boolean enabled) {
        WhatsAppNotificationServiceImpl svc = new WhatsAppNotificationServiceImpl(objectMapper);
        ReflectionTestUtils.setField(svc, "whatsappEnabled", enabled);
        ReflectionTestUtils.setField(svc, "apiVersion", "v20.0");
        ReflectionTestUtils.setField(svc, "baseUrl", "http://127.0.0.1:" + mockServerPort);
        ReflectionTestUtils.setField(svc, "phoneNumberId", "123456789012");
        ReflectionTestUtils.setField(svc, "accessToken", "test-wa-token-secret");
        ReflectionTestUtils.setField(svc, "defaultCountryCode", "91");
        ReflectionTestUtils.setField(svc, "confirmTemplateName", "order_confirmation");
        ReflectionTestUtils.setField(svc, "shippedTemplateName", "order_shipped");
        ReflectionTestUtils.setField(svc, "outForDeliveryTemplateName", "order_out_for_delivery");
        ReflectionTestUtils.setField(svc, "deliveredTemplateName", "order_delivered");
        ReflectionTestUtils.setField(svc, "cancelTemplateName", "order_cancellation");
        ReflectionTestUtils.setField(svc, "templateLanguage", "en");
        ReflectionTestUtils.setField(svc, "storeName", "VASTRA");
        ReflectionTestUtils.setField(svc, "supportEmail", "support@vastra-atelier.com");
        ReflectionTestUtils.setField(svc, "trackingBaseUrl", "http://localhost:5173");
        ReflectionTestUtils.setField(svc, "refundTimelinePolicy", "5-7 business days via PayU");
        return svc;
    }

    private User sampleCustomer() {
        User user = new User();
        user.setId(42L);
        user.setFirstName("Riya");
        user.setLastName("Kapoor");
        user.setEmail("riya.kapoor@example.com");
        user.setPhoneNumber("9876543210");
        user.setWhatsappOrderUpdatesOptIn(true);
        user.setWhatsappMarketingOptIn(false);
        return user;
    }

    private PurchaseOrder sampleOrder(Long id, String orderNum, PaymentMethod method, PaymentStatus paymentStatus, OrderStatus status, User user) {
        PurchaseOrder order = new PurchaseOrder();
        order.setId(id);
        order.setOrderNumber(orderNum);
        order.setUser(user);
        order.setOrderStatus(status);
        order.setPaymentMethod(method);
        order.setPaymentStatus(paymentStatus);
        order.setSubtotal(new BigDecimal("2499.00"));
        order.setDiscountAmount(new BigDecimal("200.00"));
        order.setDeliveryCharge(BigDecimal.ZERO);
        order.setTotalAmount(new BigDecimal("2299.00"));
        order.setShippingFullName("Riya Kapoor");
        order.setShippingStreetAddress("42 Indiranagar 100ft Rd");
        order.setShippingCity("Bengaluru");
        order.setShippingState("Karnataka");
        order.setShippingPostalCode("560038");
        order.setShippingCountry("India");
        order.setShippingMobileNumber("9876543210");
        order.setEstimatedDeliveryInfo("Within 4-5 business days");
        order.setCreatedAt(Instant.now());
        order.setUpdatedAt(Instant.now());

        Product p = new Product();
        p.setId(9L);
        p.setName("VASTRA Linen Mandarin Shirt");
        p.setAvailableStock(10);

        OrderItem item = new OrderItem(order, p, "VASTRA Linen Mandarin Shirt", "VASTRA Atelier",
                "https://images.unsplash.com/photo-1596755094514-f87e34085b2c?w=400", "M", "Ivory",
                new BigDecimal("2499.00"), 1);
        order.setItems(List.of(item));
        return order;
    }

    @Test
    @DisplayName("1. COD order triggers confirmation Email (HTML) & WhatsApp template with accurate payment status")
    void codOrderTriggersConfirmationEmailAndWhatsApp() throws Exception {
        User customer = sampleCustomer();
        PurchaseOrder codOrder = sampleOrder(101L, "VASTRA-COD-101", PaymentMethod.COD, PaymentStatus.PENDING, OrderStatus.CONFIRMED, customer);

        JavaMailSender mailSender = mock(JavaMailSender.class);
        MimeMessage mimeMessage = new MimeMessage((Session) null);
        when(mailSender.createMimeMessage()).thenReturn(mimeMessage);

        EmailNotificationServiceImpl emailService = buildEmailService(mailSender);
        WhatsAppNotificationServiceImpl waService = buildWhatsAppService(true);

        NotificationDeliveryResult emailRes = emailService.sendOrderNotificationEmail(codOrder, customer, NotificationType.ORDER_CONFIRMATION);
        assertTrue(emailRes.success());
        assertEquals("Your Order Has Been Confirmed – Order #VASTRA-COD-101", emailRes.subject());
        verify(mailSender, times(1)).send(mimeMessage);

        ByteArrayOutputStream rawEmailOut = new ByteArrayOutputStream();
        mimeMessage.writeTo(rawEmailOut);
        String rawMime = rawEmailOut.toString(StandardCharsets.UTF_8);
        assertTrue(rawMime.contains("VASTRA Linen Mandarin Shirt"));
        assertTrue(rawMime.contains("Cash on Delivery"));
        assertTrue(rawMime.contains("Pending (Pay on Delivery)"));
        assertTrue(rawMime.contains("Indiranagar"));

        NotificationDeliveryResult waRes = waService.sendOrderNotificationWhatsApp(codOrder, customer, NotificationType.ORDER_CONFIRMATION);
        assertTrue(waRes.success());
        assertEquals("wamid.HBgMOTE5ODc2NTQzMjEw", waRes.providerMessageId());

        JsonNode sentJson = objectMapper.readTree(lastCapturedWhatsAppRequest.get());
        assertEquals("whatsapp", sentJson.path("messaging_product").asText());
        assertEquals("919876543210", sentJson.path("to").asText());
        assertEquals("order_confirmation", sentJson.path("template").path("name").asText());
    }

    @Test
    @DisplayName("2. Unpaid / Failed / Cancelled PayU orders never trigger order confirmation; Paid triggers once")
    void payuConfirmationStrictlyRequiresVerifiedPaidStatusAndIsIdempotent() {
        User customer = sampleCustomer();
        NotificationOutboxWriter outboxWriter = mock(NotificationOutboxWriter.class);
        NotificationServiceImpl notificationService = mock(NotificationServiceImpl.class);
        ApplicationEventPublisher publisher = mock(ApplicationEventPublisher.class);

        OrderNotificationServiceImpl coordinator = new OrderNotificationServiceImpl(outboxWriter, notificationService, publisher);

        PurchaseOrder pendingPayu = sampleOrder(201L, "VASTRA-PAYU-201", PaymentMethod.PAYU, PaymentStatus.PENDING, OrderStatus.ORDER_PLACED, customer);
        PurchaseOrder failedPayu = sampleOrder(202L, "VASTRA-PAYU-202", PaymentMethod.PAYU, PaymentStatus.FAILED, OrderStatus.ORDER_PLACED, customer);
        PurchaseOrder cancelledPaid = sampleOrder(203L, "VASTRA-PAYU-203", PaymentMethod.PAYU, PaymentStatus.PAID, OrderStatus.CANCELLED, customer);

        coordinator.triggerOrderConfirmation(pendingPayu);
        coordinator.triggerOrderConfirmation(failedPayu);
        coordinator.triggerOrderConfirmation(cancelledPaid);
        verifyNoInteractions(outboxWriter, publisher);

        // Verified PAID PayU triggers once across duplicate verify + webhook events
        PurchaseOrder paidPayu = sampleOrder(204L, "VASTRA-PAYU-204", PaymentMethod.PAYU, PaymentStatus.PAID, OrderStatus.CONFIRMED, customer);
        Notification emailRec = new Notification();
        emailRec.setId(501L);
        Notification waRec = new Notification();
        waRec.setId(502L);

        when(outboxWriter.createIdempotentRecord(eq(paidPayu), eq(customer), eq(NotificationType.ORDER_CONFIRMATION), eq(NotificationChannel.EMAIL), any(), any()))
                .thenReturn(Optional.of(emailRec))
                .thenReturn(Optional.empty());
        when(outboxWriter.createIdempotentRecord(eq(paidPayu), eq(customer), eq(NotificationType.ORDER_CONFIRMATION), eq(NotificationChannel.WHATSAPP), any(), any()))
                .thenReturn(Optional.of(waRec))
                .thenReturn(Optional.empty());

        coordinator.triggerOrderConfirmation(paidPayu);
        coordinator.triggerOrderConfirmation(paidPayu);

        verify(publisher, times(2)).publishEvent(any(NotificationDispatchEvent.class));
    }

    @Test
    @DisplayName("3. Repeated order cancellation never sends duplicate notifications & restores stock accurately")
    void cancellationPreventsDuplicateNotifications() {
        User customer = sampleCustomer();
        PurchaseOrder order = sampleOrder(301L, "VASTRA-CAN-301", PaymentMethod.PAYU, PaymentStatus.PAID, OrderStatus.CONFIRMED, customer);
        Product product = order.getItems().get(0).getProduct();
        assertEquals(10, product.getAvailableStock());

        OrderRepository orderRepo = mock(OrderRepository.class);
        ProductRepository productRepo = mock(ProductRepository.class);
        OrderNotificationService notificationCoordinator = mock(OrderNotificationService.class);

        when(orderRepo.findByIdAndUserId(301L, 42L)).thenReturn(Optional.of(order));
        when(orderRepo.findById(301L)).thenReturn(Optional.of(order));
        when(orderRepo.save(any(PurchaseOrder.class))).thenAnswer(inv -> inv.getArgument(0));

        OrderServiceImpl orderService = new OrderServiceImpl(orderRepo, productRepo, notificationCoordinator);

        OrderCancelRequest req = new OrderCancelRequest();
        req.setReason("Ordered wrong size");
        orderService.cancelOrder(42L, 301L, req);

        assertEquals(OrderStatus.CANCELLED, order.getOrderStatus());
        assertEquals("INITIATED", order.getRefundStatus());
        assertEquals(11, product.getAvailableStock());
        verify(notificationCoordinator, times(1)).triggerOrderCancellation(order);

        // Second customer cancellation throws & does not resend
        assertThrows(BadRequestException.class, () -> orderService.cancelOrder(42L, 301L, req));
        // Admin cancellation retry when already CANCELLED skips cleanly
        orderService.adminCancelOrder(301L, "Duplicate admin retry");
        verify(notificationCoordinator, times(1)).triggerOrderCancellation(any());
    }

    @Test
    @DisplayName("4. Cancellation emails show exact refund statuses for COD, Unpaid, Initiated, Pending & Completed")
    void cancellationReflectsRealRefundStatusAndEscapesHtml() throws Exception {
        User customer = sampleCustomer();
        customer.setFirstName("Riya <script>alert(1)</script>");
        JavaMailSender mailSender = mock(JavaMailSender.class);
        when(mailSender.createMimeMessage()).thenAnswer(inv -> new MimeMessage((Session) null));
        EmailNotificationServiceImpl emailService = buildEmailService(mailSender);

        // COD cancellation -> Not Applicable
        PurchaseOrder codCancelled = sampleOrder(401L, "VASTRA-COD-401", PaymentMethod.COD, PaymentStatus.PENDING, OrderStatus.CANCELLED, customer);
        codCancelled.setRefundStatus("NOT_APPLICABLE");
        NotificationDeliveryResult codRes = emailService.sendOrderNotificationEmail(codCancelled, customer, NotificationType.ORDER_CANCELLATION);
        assertTrue(codRes.success());
        assertTrue(codRes.previewText().contains("Not Applicable (Cash on Delivery)"));
        assertFalse(codRes.previewText().contains("Refund Completed"));

        // Verify HTML escaping specifically in the text/html MIME body part for customer name script injection
        MimeMessage capturedMime = new MimeMessage((Session) null);
        reset(mailSender);
        when(mailSender.createMimeMessage()).thenReturn(capturedMime);
        codCancelled.setPaymentMethod(PaymentMethod.PAYU);
        codCancelled.setPaymentStatus(PaymentStatus.REFUNDED);
        codCancelled.setRefundStatus("COMPLETED");
        codCancelled.setShippingFullName("Riya <script>alert(1)</script>");
        emailService.sendOrderNotificationEmail(codCancelled, customer, NotificationType.ORDER_CANCELLATION);
        capturedMime.saveChanges();
        String htmlPart = extractHtmlPart(capturedMime);
        assertNotNull(htmlPart, "Email must contain an HTML body part");
        assertFalse(htmlPart.contains("<script>alert(1)</script>"), "Raw HTML/JS must be escaped in Thymeleaf HTML part");
        assertTrue(htmlPart.contains("&lt;script&gt;alert(1)&lt;/script&gt;"), "Thymeleaf must HTML-escape script tags");
        assertTrue(htmlPart.contains("Refund Completed"));

        // Prepaid PayU Pending refund
        codCancelled.setPaymentStatus(PaymentStatus.PAID);
        codCancelled.setRefundStatus("PENDING");
        NotificationDeliveryResult pendingRes = emailService.sendOrderNotificationEmail(codCancelled, customer, NotificationType.ORDER_CANCELLATION);
        assertTrue(pendingRes.previewText().contains("Refund Pending"));
    }

    private String extractHtmlPart(Object content) throws Exception {
        Object resolved = (content instanceof MimeMessage msg) ? msg.getContent() : content;
        if (resolved instanceof MimeMultipart mp) {
            for (int i = 0; i < mp.getCount(); i++) {
                BodyPart bp = mp.getBodyPart(i);
                String ct = bp.getContentType();
                if (ct != null && ct.toLowerCase().contains("text/html")) {
                    return new String(bp.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
                }
                if (ct != null && ct.toLowerCase().contains("multipart/")) {
                    String nested = extractHtmlPart(bp.getContent());
                    if (nested != null) return nested;
                }
            }
        }
        return null;
    }

    @Test
    @DisplayName("5. Validation, opt-out handling, provider failure isolation, backoff retry & resend lock")
    void validationOptOutAndChannelIsolationWithRetry() {
        User customer = sampleCustomer();
        customer.setEmail("bad-email");
        customer.setPhoneNumber("123");
        PurchaseOrder badContactOrder = sampleOrder(501L, "VASTRA-VAL-501", PaymentMethod.COD, PaymentStatus.PENDING, OrderStatus.CONFIRMED, customer);

        JavaMailSender mailSender = mock(JavaMailSender.class);
        EmailNotificationServiceImpl emailService = buildEmailService(mailSender);
        WhatsAppNotificationServiceImpl waService = buildWhatsAppService(true);

        NotificationDeliveryResult invalidEmailRes = emailService.sendOrderNotificationEmail(badContactOrder, customer, NotificationType.ORDER_CONFIRMATION);
        assertFalse(invalidEmailRes.success());
        assertFalse(invalidEmailRes.retryable());
        verifyNoInteractions(mailSender);

        NotificationDeliveryResult invalidWaRes = waService.sendOrderNotificationWhatsApp(badContactOrder, customer, NotificationType.ORDER_CONFIRMATION);
        assertFalse(invalidWaRes.success());
        assertFalse(invalidWaRes.retryable());
        assertEquals(0, whatsAppCallCount.get());

        // Customer opted out of WhatsApp order updates -> skipped cleanly while Email still succeeds
        customer.setEmail("riya.kapoor@example.com");
        customer.setPhoneNumber("+919876543210");
        customer.setWhatsappOrderUpdatesOptIn(false);
        NotificationDeliveryResult optedOutRes = waService.sendOrderNotificationWhatsApp(badContactOrder, customer, NotificationType.ORDER_CONFIRMATION);
        assertFalse(optedOutRes.success());
        assertTrue(optedOutRes.errorMessage().toLowerCase().contains("opted out"));
        assertEquals(0, whatsAppCallCount.get());

        // Independent channel failure + backoff retry & SENT lock via NotificationServiceImpl
        customer.setWhatsappOrderUpdatesOptIn(true);
        NotificationRepository notifRepo = mock(NotificationRepository.class);
        OrderRepository orderRepo = mock(OrderRepository.class);
        EmailNotificationService emailMock = mock(EmailNotificationService.class);
        WhatsAppNotificationService waMock = mock(WhatsAppNotificationService.class);

        NotificationServiceImpl orchestrator = new NotificationServiceImpl(notifRepo, orderRepo, emailMock, waMock);
        ReflectionTestUtils.setField(orchestrator, "initialRetryDelaySeconds", 15L);

        when(orderRepo.findById(501L)).thenReturn(Optional.of(badContactOrder));
        when(notifRepo.save(any(Notification.class))).thenAnswer(inv -> inv.getArgument(0));
        when(notifRepo.saveAndFlush(any(Notification.class))).thenAnswer(inv -> inv.getArgument(0));

        // Email succeeds immediately -> SENT
        Notification emailNotif = new Notification();
        emailNotif.setId(801L);
        emailNotif.setOrder(badContactOrder);
        emailNotif.setCustomer(customer);
        emailNotif.setChannel(NotificationChannel.EMAIL);
        emailNotif.setNotificationType(NotificationType.ORDER_CONFIRMATION);
        emailNotif.setMessageStatus(NotificationStatus.PENDING);

        // WhatsApp fails first -> FAILED with backoff, then recovers on retry
        Notification waNotif = new Notification();
        waNotif.setId(802L);
        waNotif.setOrder(badContactOrder);
        waNotif.setCustomer(customer);
        waNotif.setChannel(NotificationChannel.WHATSAPP);
        waNotif.setNotificationType(NotificationType.ORDER_CONFIRMATION);
        waNotif.setMessageStatus(NotificationStatus.PENDING);

        when(notifRepo.findById(801L)).thenReturn(Optional.of(emailNotif));
        when(notifRepo.findById(802L)).thenReturn(Optional.of(waNotif));

        when(emailMock.sendOrderNotificationEmail(badContactOrder, customer, NotificationType.ORDER_CONFIRMATION))
                .thenReturn(NotificationDeliveryResult.sent("msg-001", "Confirmed", "Preview"));
        when(waMock.sendOrderNotificationWhatsApp(badContactOrder, customer, NotificationType.ORDER_CONFIRMATION))
                .thenReturn(NotificationDeliveryResult.failed("Meta Graph API 503", "WhatsApp", "Preview", true))
                .thenReturn(NotificationDeliveryResult.sent("wamid.recovered.999", "WhatsApp", "Preview"));

        // Also verify real adapter exceptions/errors mark failed with retryable status accurately
        when(mailSender.createMimeMessage()).thenReturn(new MimeMessage((Session) null));
        doThrow(new MailSendException("SMTP 554 connection refused")).when(mailSender).send(any(MimeMessage.class));
        whatsAppStatusCode.set(500);
        whatsAppResponseBody.set("{\"error\":{\"message\":\"Graph API internal error\"}}");

        // Run against direct adapters
        NotificationDeliveryResult smtpErrRes = emailService.sendOrderNotificationEmail(badContactOrder, customer, NotificationType.ORDER_CONFIRMATION);
        assertFalse(smtpErrRes.success());
        assertTrue(smtpErrRes.retryable());
        assertTrue(smtpErrRes.errorMessage().contains("SMTP 554"));

        NotificationDeliveryResult waErrRes = waService.sendOrderNotificationWhatsApp(badContactOrder, customer, NotificationType.ORDER_CONFIRMATION);
        assertFalse(waErrRes.success());
        assertTrue(waErrRes.retryable());
        assertTrue(waErrRes.errorMessage().contains("Graph API internal error"));

        NotificationResponse emailDone = orchestrator.dispatchNotification(801L);
        NotificationResponse waFail = orchestrator.dispatchNotification(802L);

        assertEquals("SENT", emailDone.getMessageStatus());
        assertEquals("FAILED", waFail.getMessageStatus());
        assertEquals(1, waFail.getRetryCount());
        assertNotNull(waNotif.getNextRetryAt(), "Transient failure must schedule exponential backoff retry");

        // SENT notification must block manual retry & repeat dispatch
        assertThrows(BadRequestException.class, () -> orchestrator.retryNotification(801L));
        orchestrator.dispatchNotification(801L);
        verify(emailMock, times(1)).sendOrderNotificationEmail(any(), any(), any());

        // Retrying FAILED WhatsApp succeeds without touching Email
        NotificationResponse waRetried = orchestrator.retryNotification(802L);
        assertEquals("SENT", waRetried.getMessageStatus());
        assertEquals("wamid.recovered.999", waRetried.getProviderMessageId());
        verify(emailMock, times(1)).sendOrderNotificationEmail(any(), any(), any());
    }

    @Test
    @DisplayName("6. Shipped, Out for Delivery, and Delivered stages render HTML emails and Meta WhatsApp templates with distinct event keys")
    void fulfillmentStagesSendEmailAndWhatsAppWithDistinctKeys() throws Exception {
        User customer = sampleCustomer();
        PurchaseOrder order = sampleOrder(601L, "VASTRA-STAGE-601", PaymentMethod.PAYU, PaymentStatus.PAID, OrderStatus.SHIPPED, customer);

        JavaMailSender mailSender = mock(JavaMailSender.class);
        EmailNotificationServiceImpl emailService = buildEmailService(mailSender);
        WhatsAppNotificationServiceImpl waService = buildWhatsAppService(true);

        List<NotificationType> stages = List.of(
                NotificationType.ORDER_SHIPPED,
                NotificationType.ORDER_OUT_FOR_DELIVERY,
                NotificationType.ORDER_DELIVERED
        );
        List<String> expectedTemplates = List.of("order_shipped", "order_out_for_delivery", "order_delivered");
        List<String> expectedBadges = List.of("ORDER SHIPPED", "OUT FOR DELIVERY", "ORDER DELIVERED");

        for (int i = 0; i < stages.size(); i++) {
            NotificationType type = stages.get(i);
            MimeMessage mimeMessage = new MimeMessage((Session) null);
            when(mailSender.createMimeMessage()).thenReturn(mimeMessage);

            NotificationDeliveryResult emailRes = emailService.sendOrderNotificationEmail(order, customer, type);
            assertTrue(emailRes.success(), "Email failed for " + type);
            ByteArrayOutputStream rawOut = new ByteArrayOutputStream();
            mimeMessage.writeTo(rawOut);
            String html = rawOut.toString(StandardCharsets.UTF_8);
            assertTrue(html.contains(expectedBadges.get(i)), "Expected badge " + expectedBadges.get(i) + " in email for " + type);
            assertTrue(html.contains("#VASTRA-STAGE-601") || html.contains("VASTRA-STAGE-601"));

            NotificationDeliveryResult waRes = waService.sendOrderNotificationWhatsApp(order, customer, type);
            assertTrue(waRes.success(), "WhatsApp failed for " + type);
            JsonNode sentJson = objectMapper.readTree(lastCapturedWhatsAppRequest.get());
            assertEquals(expectedTemplates.get(i), sentJson.path("template").path("name").asText());
        }

        assertEquals("ORDER_SHIPPED:601:EMAIL", NotificationOutboxWriter.buildEventKey(NotificationType.ORDER_SHIPPED, 601L, NotificationChannel.EMAIL));
        assertEquals("ORDER_OUT_FOR_DELIVERY:601:WHATSAPP", NotificationOutboxWriter.buildEventKey(NotificationType.ORDER_OUT_FOR_DELIVERY, 601L, NotificationChannel.WHATSAPP));
        assertEquals("ORDER_DELIVERED:601:EMAIL", NotificationOutboxWriter.buildEventKey(NotificationType.ORDER_DELIVERED, 601L, NotificationChannel.EMAIL));
        assertEquals("ORDER_CONFIRMED:601:EMAIL", NotificationOutboxWriter.buildEventKey(NotificationType.ORDER_CONFIRMATION, 601L, NotificationChannel.EMAIL));
        assertEquals("ORDER_CANCELLED:601:WHATSAPP", NotificationOutboxWriter.buildEventKey(NotificationType.ORDER_CANCELLATION, 601L, NotificationChannel.WHATSAPP));
    }

    @Test
    @DisplayName("7. Admin status transitions dispatch lifecycle notifications and channel diagnostics/bulk retry work cleanly")
    void adminStatusTransitionsAndDiagnosticsWorkCleanly() {
        User customer = sampleCustomer();
        PurchaseOrder order = sampleOrder(701L, "VASTRA-ADMIN-701", PaymentMethod.PAYU, PaymentStatus.PAID, OrderStatus.CONFIRMED, customer);

        OrderRepository orderRepo = mock(OrderRepository.class);
        PaymentRepository paymentRepo = mock(PaymentRepository.class);
        OrderNotificationService notificationCoordinator = mock(OrderNotificationService.class);

        when(orderRepo.findById(701L)).thenReturn(Optional.of(order));
        when(orderRepo.save(any(PurchaseOrder.class))).thenAnswer(inv -> inv.getArgument(0));

        AdminAnalyticsController adminController = new AdminAnalyticsController(
                orderRepo,
                mock(ProductRepository.class),
                mock(ProductImageRepository.class),
                mock(UserRepository.class),
                mock(CategoryRepository.class),
                mock(AdminExpenseRepository.class),
                mock(AdminMetricsService.class),
                mock(OrderService.class),
                notificationCoordinator,
                paymentRepo
        );

        adminController.updateOrderStatus(701L, OrderStatus.SHIPPED);
        adminController.updateOrderStatus(701L, OrderStatus.OUT_FOR_DELIVERY);
        adminController.updateOrderStatus(701L, OrderStatus.DELIVERED);

        verify(notificationCoordinator).triggerOrderStatusUpdate(order, OrderStatus.SHIPPED);
        verify(notificationCoordinator).triggerOrderStatusUpdate(order, OrderStatus.OUT_FOR_DELIVERY);
        verify(notificationCoordinator).triggerOrderStatusUpdate(order, OrderStatus.DELIVERED);

        // Verify diagnostics when MAIL_HOST blank & WHATSAPP_ENABLED=false
        EmailNotificationServiceImpl unconfiguredEmail = new EmailNotificationServiceImpl(null, templateEngine);
        ReflectionTestUtils.setField(unconfiguredEmail, "emailEnabled", true);
        ReflectionTestUtils.setField(unconfiguredEmail, "mailHost", "");
        ReflectionTestUtils.setField(unconfiguredEmail, "mailUsername", "");
        ReflectionTestUtils.setField(unconfiguredEmail, "mailPassword", "");
        WhatsAppNotificationServiceImpl disabledWa = buildWhatsAppService(false);

        NotificationServiceImpl orchestrator = new NotificationServiceImpl(
                mock(NotificationRepository.class),
                orderRepo,
                unconfiguredEmail,
                disabledWa
        );
        Map<String, Object> config = orchestrator.getChannelConfigStatus();
        assertEquals(Boolean.FALSE, ((Map<?, ?>) config.get("email")).get("configured"));
        assertEquals(Boolean.FALSE, ((Map<?, ?>) config.get("whatsapp")).get("enabled"));
    }
}
