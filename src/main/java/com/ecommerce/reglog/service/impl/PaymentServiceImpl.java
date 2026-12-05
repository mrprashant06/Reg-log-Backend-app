package com.ecommerce.reglog.service.impl;

import com.ecommerce.reglog.dto.request.PayuVerifyRequest;
import com.ecommerce.reglog.dto.response.OrderResponse;
import com.ecommerce.reglog.dto.response.PaymentStatusResponse;
import com.ecommerce.reglog.dto.response.PayuInitiateResponse;
import com.ecommerce.reglog.entity.Cart;
import com.ecommerce.reglog.entity.Payment;
import com.ecommerce.reglog.entity.PurchaseOrder;
import com.ecommerce.reglog.enums.OrderStatus;
import com.ecommerce.reglog.enums.PaymentMethod;
import com.ecommerce.reglog.enums.PaymentStatus;
import com.ecommerce.reglog.exception.BadRequestException;
import com.ecommerce.reglog.exception.ResourceNotFoundException;
import com.ecommerce.reglog.repository.CartItemRepository;
import com.ecommerce.reglog.repository.CartRepository;
import com.ecommerce.reglog.repository.OrderRepository;
import com.ecommerce.reglog.repository.PaymentRepository;
import com.ecommerce.reglog.service.OrderNotificationService;
import com.ecommerce.reglog.service.PaymentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.EnumSet;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

@Service
public class PaymentServiceImpl implements PaymentService {

    private static final Logger logger = LoggerFactory.getLogger(PaymentServiceImpl.class);

    private final OrderRepository orderRepository;
    private final PaymentRepository paymentRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final OrderNotificationService orderNotificationService;

    @Value("${payu.mode:test}")
    private String payuMode;

    @Value("${payu.merchant-key:gtKFFx}")
    private String merchantKey;

    @Value("${payu.merchant-salt:4R38IvwiV57FwVpsgOvTXBdLE4tHUXFW}")
    private String merchantSalt;

    @Value("${payu.payment-url:https://test.payu.in/_payment}")
    private String paymentUrl;

    @Value("${payu.success-url:http://localhost:8080/api/payments/payu/response}")
    private String successUrl;

    @Value("${payu.failure-url:http://localhost:8080/api/payments/payu/response}")
    private String failureUrl;

    @Value("${payu.frontend-success-url:http://localhost:5173/payment/success}")
    private String frontendSuccessUrl;

    @Value("${payu.frontend-failure-url:http://localhost:5173/payment/failure}")
    private String frontendFailureUrl;

    @Value("${payu.currency:INR}")
    private String currency;

    public PaymentServiceImpl(OrderRepository orderRepository,
                              PaymentRepository paymentRepository,
                              CartRepository cartRepository,
                              CartItemRepository cartItemRepository,
                              OrderNotificationService orderNotificationService) {
        this.orderRepository = orderRepository;
        this.paymentRepository = paymentRepository;
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.orderNotificationService = orderNotificationService;
    }

    @Override
    @Transactional
    public PayuInitiateResponse initiatePayuPayment(Long userId, Long orderId) {
        PurchaseOrder order = orderRepository.findByIdAndUserId(orderId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));

        ensureOrderCanAcceptPayment(order);

        // Unique transaction ID for PayU: TXN_{timestamp}_{orderId}
        String txnid = "TXN_" + System.currentTimeMillis() + "_" + order.getId();
        String amountFormatted = String.format(Locale.US, "%.2f", order.getTotalAmount());
        String productInfo = "Order #" + (order.getOrderNumber() != null ? order.getOrderNumber() : order.getId());

        String firstname = "Customer";
        String email = "customer@example.com";
        String phone = "9876543210";

        if (order.getShippingFullName() != null && !order.getShippingFullName().isBlank()) {
            firstname = order.getShippingFullName().trim();
        } else if (order.getUser() != null && order.getUser().getFirstName() != null && !order.getUser().getFirstName().isBlank()) {
            firstname = order.getUser().getFirstName().trim();
        }

        if (order.getUser() != null && order.getUser().getEmail() != null && !order.getUser().getEmail().isBlank()) {
            email = order.getUser().getEmail().trim();
        }

        if (order.getShippingMobileNumber() != null && !order.getShippingMobileNumber().isBlank()) {
            phone = order.getShippingMobileNumber().trim();
        }

        String udf1 = String.valueOf(order.getId());
        String udf2 = "";
        String udf3 = "";
        String udf4 = "";
        String udf5 = "";

        // Standard PayU SHA-512 Hash format:
        // sha512(key|txnid|amount|productinfo|firstname|email|udf1|udf2|udf3|udf4|udf5|udf6|udf7|udf8|udf9|udf10|salt)
        String hashSequence = String.join("|",
                merchantKey,
                txnid,
                amountFormatted,
                productInfo,
                firstname,
                email,
                udf1,
                udf2,
                udf3,
                udf4,
                udf5,
                "", "", "", "", "", // udf6 to udf10 empty
                merchantSalt
        );

        String generatedHash = calculateSha512(hashSequence);
        String effectivePaymentUrl = resolvePaymentUrl();
        logger.info("Initiated PayU {} Payment for Order #{} with txnid: {}", payuMode.toUpperCase(Locale.ROOT), order.getOrderNumber(), txnid);

        // Record pending payment in database
        Payment payment = paymentRepository.findByOrderId(order.getId()).orElse(new Payment());
        payment.setOrder(order);
        payment.setUser(order.getUser());
        payment.setPaymentMethod("PAYU");
        payment.setPaymentProvider("PAYU");
        payment.setTransactionId(txnid);
        payment.setPayuHash(generatedHash);
        payment.setAmount(order.getTotalAmount());
        payment.setCurrency(currency != null ? currency : "INR");
        payment.setStatus(PaymentStatus.PENDING);
        payment.setUpdatedAt(Instant.now());
        paymentRepository.save(payment);

        return new PayuInitiateResponse(
                effectivePaymentUrl,
                merchantKey,
                txnid,
                amountFormatted,
                productInfo,
                firstname,
                email,
                phone,
                successUrl,
                failureUrl,
                generatedHash,
                udf1,
                order.getId(),
                order.getOrderNumber(),
                currency != null ? currency : "INR",
                resolveNormalizedMode()
        );
    }

    private static final EnumSet<OrderStatus> NON_PAYABLE_ORDER_STATUSES = EnumSet.of(
            OrderStatus.CANCELLED,
            OrderStatus.RETURNED,
            OrderStatus.DELIVERED,
            OrderStatus.OUT_FOR_DELIVERY,
            OrderStatus.SHIPPED
    );

    private void ensureOrderCanAcceptPayment(PurchaseOrder order) {
        if (NON_PAYABLE_ORDER_STATUSES.contains(order.getOrderStatus())) {
            throw new BadRequestException("Payment cannot be updated because order is already " + order.getOrderStatus().name().toLowerCase().replace('_', ' '));
        }
        if (order.getPaymentStatus() == PaymentStatus.PAID || order.getPaymentStatus() == PaymentStatus.SUCCESS) {
            throw new BadRequestException("Order is already paid");
        }
    }

    private String resolveNormalizedMode() {
        return ("live".equalsIgnoreCase(payuMode) || "prod".equalsIgnoreCase(payuMode) || "production".equalsIgnoreCase(payuMode))
                ? "live"
                : "test";
    }

    @Override
    @Transactional
    public OrderResponse verifyPayuPayment(Long userId, PayuVerifyRequest request) {
        PurchaseOrder order = orderRepository.findByIdAndUserId(request.getOrderId(), userId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", request.getOrderId()));

        if (order.getOrderStatus() == OrderStatus.CANCELLED || order.getOrderStatus() == OrderStatus.RETURNED) {
            throw new BadRequestException("Cannot verify payment for a cancelled or returned order");
        }

        if ("live".equals(resolveNormalizedMode()) && "success".equalsIgnoreCase(request.getStatus())) {
            // In production live mode, direct verification requires a valid PayU reverse signature if supplied
            if (request.getHash() != null && !request.getHash().isBlank()) {
                boolean valid = verifyReverseHash(Map.of(
                        "status", request.getStatus() != null ? request.getStatus() : "",
                        "txnid", request.getTxnid() != null ? request.getTxnid() : "",
                        "amount", request.getAmount() != null ? request.getAmount() : String.format(Locale.US, "%.2f", order.getTotalAmount()),
                        "udf1", String.valueOf(order.getId()),
                        "productinfo", "Order #" + (order.getOrderNumber() != null ? order.getOrderNumber() : order.getId()),
                        "firstname", order.getShippingFullName() != null ? order.getShippingFullName() : "",
                        "email", order.getUser() != null && order.getUser().getEmail() != null ? order.getUser().getEmail() : "",
                        "key", merchantKey
                ), request.getHash());
                if (!valid) {
                    throw new BadRequestException("Invalid PayU verification signature");
                }
            } else {
                throw new BadRequestException("Direct payment simulation is only available when PayU is in Test Mode");
            }
        }

        Payment payment = paymentRepository.findByOrderId(order.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Payment", "orderId", order.getId()));

        boolean isSuccess = "success".equalsIgnoreCase(request.getStatus());

        if (isSuccess) {
            payment.setStatus(PaymentStatus.SUCCESS);
            payment.setPayuStatus("success");
            payment.setPayuMihpayid(request.getMihpayid());
            payment.setPayuMode(request.getMode());
            payment.setPayuBankRefNum(request.getBankRefNum());
            if (request.getTxnid() != null) payment.setTransactionId(request.getTxnid());
            payment.setUpdatedAt(Instant.now());
            paymentRepository.save(payment);

            order.setPaymentStatus(PaymentStatus.PAID);
            order.setOrderStatus(OrderStatus.CONFIRMED);
            order.setUpdatedAt(Instant.now());
            PurchaseOrder savedOrder = orderRepository.save(order);

            clearCartAfterPayment(order.getUser().getId());
            orderNotificationService.triggerOrderConfirmation(savedOrder);
            logger.info("Direct PayU verification successful for Order #{}", order.getOrderNumber());
            return OrderResponse.fromEntity(savedOrder);
        } else {
            payment.setStatus(PaymentStatus.FAILED);
            payment.setPayuStatus(request.getStatus());
            payment.setErrorMessage(request.getErrorMessage() != null ? request.getErrorMessage() : "Payment rejected by gateway or user cancelled");
            payment.setUpdatedAt(Instant.now());
            paymentRepository.save(payment);

            order.setPaymentStatus(PaymentStatus.FAILED);
            order.setUpdatedAt(Instant.now());
            orderRepository.save(order);

            throw new BadRequestException("PayU payment verification failed: " + payment.getErrorMessage());
        }
    }

    @Override
    @Transactional
    public String processPayuCallback(Map<String, String> callbackParams) {
        String status = callbackParams.getOrDefault("status", "failure");
        String txnid = callbackParams.getOrDefault("txnid", "");
        String mihpayid = callbackParams.getOrDefault("mihpayid", "");
        String amount = callbackParams.getOrDefault("amount", "");
        String receivedHash = callbackParams.getOrDefault("hash", "");
        String errorMessage = callbackParams.getOrDefault("error_Message", callbackParams.getOrDefault("errorMessage", ""));
        String udf1 = callbackParams.getOrDefault("udf1", "");
        String mode = callbackParams.getOrDefault("mode", "");
        String bankRefNum = callbackParams.getOrDefault("bank_ref_num", "");

        logger.info("PayU Browser Callback received - Status: {}, txnid: {}, mihpayid: {}", status, txnid, mihpayid);

        // Find payment by txnid or udf1 (orderId)
        Optional<Payment> paymentOpt = paymentRepository.findByTransactionId(txnid);
        if (paymentOpt.isEmpty() && !udf1.isBlank()) {
            try {
                paymentOpt = paymentRepository.findByOrderId(Long.parseLong(udf1));
            } catch (NumberFormatException ignored) {}
        }

        if (paymentOpt.isEmpty()) {
            logger.warn("PayU Callback: Missing or unmatched txnid={}, udf1={}, status={}", txnid, udf1, status);
            String msg = txnid.isBlank()
                    ? "Payment session was cancelled or returned without transaction details. You can retry payment or switch to Cash on Delivery."
                    : "Transaction not found: " + txnid;
            return frontendFailureUrl + "?error=" + encodeParam(msg);
        }

        Payment payment = paymentOpt.get();
        PurchaseOrder order = payment.getOrder();
        Long orderId = order != null ? order.getId() : null;

        // Verify Hash Integrity
        boolean isHashValid = verifyReverseHash(callbackParams, receivedHash);
        if (!isHashValid) {
            logger.warn("PayU reverse hash verification failed for txnid: {}", txnid);
            payment.setStatus(PaymentStatus.FAILED);
            payment.setErrorMessage("Cryptographic signature tampered or invalid");
            payment.setUpdatedAt(Instant.now());
            paymentRepository.save(payment);

            if (order != null) {
                order.setPaymentStatus(PaymentStatus.FAILED);
                orderRepository.save(order);
            }
            return frontendFailureUrl + "?orderId=" + orderId + "&txnid=" + txnid + "&error=" + encodeParam("Invalid response signature");
        }

        if ("success".equalsIgnoreCase(status)) {
            payment.setStatus(PaymentStatus.SUCCESS);
            payment.setPayuStatus("success");
            payment.setPayuMihpayid(mihpayid);
            payment.setPayuMode(mode);
            payment.setPayuBankRefNum(bankRefNum);
            payment.setPayuHash(receivedHash);
            payment.setUpdatedAt(Instant.now());
            paymentRepository.save(payment);

            if (order != null) {
                order.setPaymentStatus(PaymentStatus.PAID);
                order.setOrderStatus(OrderStatus.CONFIRMED);
                order.setUpdatedAt(Instant.now());
                orderRepository.save(order);

                if (order.getUser() != null) {
                    clearCartAfterPayment(order.getUser().getId());
                }
                orderNotificationService.triggerOrderConfirmation(order);
            }

            logger.info("PayU Payment successful! Confirmed Order #{} for txnid: {}", order != null ? order.getOrderNumber() : orderId, txnid);
            return frontendSuccessUrl + "?orderId=" + orderId + "&txnid=" + txnid + "&amount=" + amount;
        } else {
            payment.setStatus(PaymentStatus.FAILED);
            payment.setPayuStatus(status);
            payment.setErrorMessage(errorMessage.isBlank() ? "Payment was cancelled or failed at PayU gateway" : errorMessage);
            payment.setUpdatedAt(Instant.now());
            paymentRepository.save(payment);

            if (order != null && order.getPaymentStatus() != PaymentStatus.PAID) {
                order.setPaymentStatus(PaymentStatus.FAILED);
                order.setUpdatedAt(Instant.now());
                orderRepository.save(order);
            }

            logger.warn("PayU Payment failed for Order #{}, reason: {}", order != null ? order.getOrderNumber() : orderId, payment.getErrorMessage());
            return frontendFailureUrl + "?orderId=" + orderId + "&txnid=" + txnid + "&error=" + encodeParam(payment.getErrorMessage());
        }
    }

    @Override
    @Transactional
    public OrderResponse processCodPayment(Long userId, Long orderId) {
        PurchaseOrder order = orderRepository.findByIdAndUserId(orderId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));

        ensureOrderCanAcceptPayment(order);

        Payment payment = paymentRepository.findByOrderId(order.getId()).orElse(new Payment());
        payment.setOrder(order);
        payment.setUser(order.getUser());
        payment.setPaymentMethod("COD");
        payment.setPaymentProvider("COD");
        payment.setAmount(order.getTotalAmount());
        payment.setCurrency("INR");
        payment.setStatus(PaymentStatus.PENDING);
        payment.setUpdatedAt(Instant.now());
        paymentRepository.save(payment);

        order.setPaymentMethod(PaymentMethod.COD);
        order.setPaymentStatus(PaymentStatus.PENDING);
        order.setOrderStatus(OrderStatus.ORDER_PLACED);
        order.setUpdatedAt(Instant.now());
        PurchaseOrder updatedOrder = orderRepository.save(order);

        clearCartAfterPayment(userId);
        orderNotificationService.triggerOrderConfirmation(updatedOrder);
        logger.info("Cash on Delivery order placed successfully: Order #{}", order.getOrderNumber());
        return OrderResponse.fromEntity(updatedOrder);
    }

    @Override
    @Transactional
    public void handlePayuWebhook(Map<String, String> webhookPayload) {
        String txnid = webhookPayload.get("txnid");
        String status = webhookPayload.get("status");
        String mihpayid = webhookPayload.get("mihpayid");
        String hash = webhookPayload.get("hash");

        logger.info("PayU Server Webhook received for txnid: {}, status: {}", txnid, status);

        if (txnid == null || txnid.isBlank()) return;

        Optional<Payment> paymentOpt = paymentRepository.findByTransactionId(txnid);
        if (paymentOpt.isPresent()) {
            Payment payment = paymentOpt.get();
            PurchaseOrder order = payment.getOrder();

            if ("success".equalsIgnoreCase(status) && payment.getStatus() != PaymentStatus.SUCCESS) {
                payment.setStatus(PaymentStatus.SUCCESS);
                payment.setPayuStatus("success");
                payment.setPayuMihpayid(mihpayid);
                payment.setPayuHash(hash);
                payment.setUpdatedAt(Instant.now());
                paymentRepository.save(payment);

                if (order != null) {
                    order.setPaymentStatus(PaymentStatus.PAID);
                    order.setOrderStatus(OrderStatus.CONFIRMED);
                    order.setUpdatedAt(Instant.now());
                    orderRepository.save(order);
                    if (order.getUser() != null) {
                        clearCartAfterPayment(order.getUser().getId());
                    }
                    orderNotificationService.triggerOrderConfirmation(order);
                }
                logger.info("PayU Webhook: Updated Order #{} to PAID", order != null ? order.getOrderNumber() : txnid);
            } else if ("failure".equalsIgnoreCase(status) && payment.getStatus() != PaymentStatus.SUCCESS) {
                payment.setStatus(PaymentStatus.FAILED);
                payment.setPayuStatus("failure");
                payment.setErrorMessage("Payment marked as failed by PayU webhook");
                payment.setUpdatedAt(Instant.now());
                paymentRepository.save(payment);

                if (order != null && order.getPaymentStatus() != PaymentStatus.PAID) {
                    order.setPaymentStatus(PaymentStatus.FAILED);
                    order.setUpdatedAt(Instant.now());
                    orderRepository.save(order);
                }
            }
        }
    }

    @Override
    @Transactional(readOnly = true)
    public PaymentStatusResponse getPaymentStatusByOrderId(Long userId, Long orderId) {
        PurchaseOrder order = orderRepository.findByIdAndUserId(orderId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));

        Payment payment = paymentRepository.findByOrderId(order.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Payment", "orderId", order.getId()));

        return mapToPaymentStatusResponse(payment, order);
    }

    @Override
    @Transactional(readOnly = true)
    public PaymentStatusResponse getPaymentStatusById(Long userId, Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment", "id", paymentId));

        if (!payment.getUser().getId().equals(userId)) {
            throw new BadRequestException("Unauthorized access to payment details");
        }

        return mapToPaymentStatusResponse(payment, payment.getOrder());
    }

    private PaymentStatusResponse mapToPaymentStatusResponse(Payment payment, PurchaseOrder order) {
        PaymentStatusResponse res = new PaymentStatusResponse();
        res.setPaymentId(payment.getId());
        if (order != null) {
            res.setOrderId(order.getId());
            res.setOrderNumber(order.getOrderNumber());
        }
        res.setStatus(payment.getStatus() != null ? payment.getStatus().name() : "PENDING");
        res.setPaymentMethod(payment.getPaymentMethod());
        res.setPaymentProvider(payment.getPaymentProvider());
        res.setTransactionId(payment.getTransactionId());
        res.setMihpayid(payment.getPayuMihpayid());
        res.setAmount(payment.getAmount());
        res.setCurrency(payment.getCurrency());
        res.setErrorMessage(payment.getErrorMessage());
        res.setCreatedAt(payment.getCreatedAt());
        return res;
    }

    private void clearCartAfterPayment(Long userId) {
        try {
            Optional<Cart> cartOpt = cartRepository.findByUserId(userId);
            if (cartOpt.isPresent()) {
                Cart cart = cartOpt.get();
                if (cart.getItems() != null && !cart.getItems().isEmpty()) {
                    cart.getItems().clear();
                    cartItemRepository.deleteByCartId(cart.getId());
                    cartItemRepository.flush();
                    logger.info("Cleared cart for user #{} following verified order confirmation", userId);
                }
            }
        } catch (Exception e) {
            logger.warn("Cart clearing after payment completed with non-fatal notice: {}", e.getMessage());
        }
    }

    private boolean verifyReverseHash(Map<String, String> params, String receivedHash) {
        if (receivedHash == null || receivedHash.isBlank()) {
            return false;
        }

        String salt = merchantSalt;
        String status = params.getOrDefault("status", "");
        String udf5 = params.getOrDefault("udf5", "");
        String udf4 = params.getOrDefault("udf4", "");
        String udf3 = params.getOrDefault("udf3", "");
        String udf2 = params.getOrDefault("udf2", "");
        String udf1 = params.getOrDefault("udf1", "");
        String email = params.getOrDefault("email", "");
        String firstname = params.getOrDefault("firstname", "");
        String productinfo = params.getOrDefault("productinfo", "");
        String amount = params.getOrDefault("amount", "");
        String txnid = params.getOrDefault("txnid", "");
        String key = params.getOrDefault("key", merchantKey);
        String additionalCharges = params.get("additionalCharges");

        // PayU Reverse Hash formula:
        // sha512(salt|status||||||udf5|udf4|udf3|udf2|udf1|email|firstname|productinfo|amount|txnid|key)
        String sequence = String.join("|",
                salt,
                status,
                "", "", "", "", "", // empty udf10 to udf6
                udf5,
                udf4,
                udf3,
                udf2,
                udf1,
                email,
                firstname,
                productinfo,
                amount,
                txnid,
                key
        );

        String calculatedHash = calculateSha512(sequence);
        if (calculatedHash.equalsIgnoreCase(receivedHash)) {
            return true;
        }

        // If additionalCharges was appended by PayU:
        if (additionalCharges != null && !additionalCharges.isBlank()) {
            String seqWithCharges = additionalCharges + "|" + sequence;
            return calculateSha512(seqWithCharges).equalsIgnoreCase(receivedHash);
        }

        return false;
    }

    private String resolvePaymentUrl() {
        if ("live".equalsIgnoreCase(payuMode) || "prod".equalsIgnoreCase(payuMode) || "production".equalsIgnoreCase(payuMode)) {
            return (paymentUrl != null && !paymentUrl.contains("test.payu.in"))
                    ? paymentUrl
                    : "https://secure.payu.in/_payment";
        }
        return (paymentUrl != null && !paymentUrl.isBlank())
                ? paymentUrl
                : "https://test.payu.in/_payment";
    }

    private String calculateSha512(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-512");
            byte[] messageDigest = md.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : messageDigest) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString().toLowerCase();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-512 cryptographic algorithm unavailable", e);
        }
    }

    private String encodeParam(String value) {
        try {
            return URLEncoder.encode(value, StandardCharsets.UTF_8.toString());
        } catch (Exception e) {
            return "";
        }
    }
}
