package com.ecommerce.reglog.controller;

import com.ecommerce.reglog.dto.response.ApiResponse;
import com.ecommerce.reglog.entity.CustomerNotification;
import com.ecommerce.reglog.entity.CustomerPaymentPreference;
import com.ecommerce.reglog.entity.SupportTicket;
import com.ecommerce.reglog.security.JwtTokenProvider;
import com.ecommerce.reglog.security.UserPrincipal;
import com.ecommerce.reglog.service.impl.AccountService;
import com.ecommerce.reglog.service.impl.CustomerNotificationService;
import com.ecommerce.reglog.service.impl.UserSessionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/account")
@CrossOrigin(origins = "*")
@Tag(name = "Customer My Account Hub", description = "Endpoints for verified contact updates, sessions, coupons, reviews, notifications, payment preferences, privacy, and support tickets")
public class AccountController {

    private final AccountService accountService;
    private final CustomerNotificationService notificationService;
    private final UserSessionService sessionService;
    private final JwtTokenProvider tokenProvider;

    public AccountController(AccountService accountService,
                             CustomerNotificationService notificationService,
                             UserSessionService sessionService,
                             JwtTokenProvider tokenProvider) {
        this.accountService = accountService;
        this.notificationService = notificationService;
        this.sessionService = sessionService;
        this.tokenProvider = tokenProvider;
    }

    // ----------------------------------------------------------------------
    // Contact Verification (Email / Mobile OTP Change)
    // ----------------------------------------------------------------------

    @PostMapping("/contact-change/send-otp")
    @Operation(summary = "Send OTP for Email or Mobile Change")
    public ResponseEntity<ApiResponse<Map<String, Object>>> sendContactChangeOtp(
            @AuthenticationPrincipal UserPrincipal principal,
            @RequestBody Map<String, String> body) {
        Map<String, Object> result = accountService.sendContactChangeOtp(
                principal.getId(),
                body.get("type"),
                body.get("newValue")
        );
        return ResponseEntity.ok(ApiResponse.success(String.valueOf(result.get("message")), result));
    }

    @PostMapping("/contact-change/verify")
    @Operation(summary = "Verify OTP & Update Email or Mobile")
    public ResponseEntity<ApiResponse<Map<String, Object>>> verifyContactChangeOtp(
            @AuthenticationPrincipal UserPrincipal principal,
            @RequestBody Map<String, String> body,
            HttpServletRequest request) {
        Map<String, Object> result = accountService.verifyContactChangeOtp(
                principal.getId(),
                body.get("type"),
                body.get("newValue"),
                body.get("otpCode"),
                request
        );
        return ResponseEntity.ok(ApiResponse.success(String.valueOf(result.get("message")), result));
    }

    // ----------------------------------------------------------------------
    // Security, Sessions & Privacy
    // ----------------------------------------------------------------------

    @PutMapping("/security-settings")
    @Operation(summary = "Update Sign-In & Security Preferences")
    public ResponseEntity<ApiResponse<Map<String, Object>>> updateSecuritySettings(
            @AuthenticationPrincipal UserPrincipal principal,
            @RequestBody Map<String, Object> body) {
        String authPreference = body.get("authPreference") != null ? String.valueOf(body.get("authPreference")) : null;
        Boolean securityAlertsOptIn = body.get("securityAlertsOptIn") instanceof Boolean b ? b : null;
        Map<String, Object> updated = accountService.updateSecuritySettings(principal.getId(), authPreference, securityAlertsOptIn);
        return ResponseEntity.ok(ApiResponse.success("Security settings updated", updated));
    }

    @PutMapping("/privacy")
    @Operation(summary = "Update Privacy & Communication Consents")
    public ResponseEntity<ApiResponse<Map<String, Object>>> updatePrivacySettings(
            @AuthenticationPrincipal UserPrincipal principal,
            @RequestBody Map<String, Object> body) {
        Boolean marketingEmailOptIn = body.get("marketingEmailOptIn") instanceof Boolean b ? b : null;
        Boolean whatsappMarketingOptIn = body.get("whatsappMarketingOptIn") instanceof Boolean b ? b : null;
        Boolean whatsappOrderUpdatesOptIn = body.get("whatsappOrderUpdatesOptIn") instanceof Boolean b ? b : null;
        Boolean securityAlertsOptIn = body.get("securityAlertsOptIn") instanceof Boolean b ? b : null;

        Map<String, Object> updated = accountService.updatePrivacySettings(
                principal.getId(),
                marketingEmailOptIn,
                whatsappMarketingOptIn,
                whatsappOrderUpdatesOptIn,
                securityAlertsOptIn
        );
        return ResponseEntity.ok(ApiResponse.success("Privacy preferences updated", updated));
    }

    @GetMapping("/sessions")
    @Operation(summary = "List Active & Recent Sessions")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> getSessions(
            @AuthenticationPrincipal UserPrincipal principal,
            HttpServletRequest request) {
        String sid = extractCurrentSid(request);
        List<Map<String, Object>> sessions = sessionService.getActiveAndRecentSessions(principal.getId(), sid, request);
        return ResponseEntity.ok(ApiResponse.success("Sessions retrieved", sessions));
    }

    @DeleteMapping("/sessions/{sessionId}")
    @Operation(summary = "Revoke Specific Session")
    public ResponseEntity<ApiResponse<Void>> revokeSession(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable Long sessionId,
            HttpServletRequest request) {
        sessionService.revokeSession(principal.getId(), sessionId, extractCurrentSid(request));
        return ResponseEntity.ok(ApiResponse.success("Session revoked"));
    }

    @PostMapping("/sessions/logout-others")
    @Operation(summary = "Sign Out From All Other Sessions")
    public ResponseEntity<ApiResponse<Map<String, Object>>> logoutOtherSessions(
            @AuthenticationPrincipal UserPrincipal principal,
            HttpServletRequest request) {
        Map<String, Object> res = sessionService.logoutOtherSessions(principal.getId(), extractCurrentSid(request), request);
        return ResponseEntity.ok(ApiResponse.success(String.valueOf(res.get("message")), res));
    }

    // ----------------------------------------------------------------------
    // Verified-Purchase Reviews & Ratings
    // ----------------------------------------------------------------------

    @GetMapping("/reviews")
    @Operation(summary = "Get Customer Reviews & Eligible Delivered Items")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getReviewsWorkspace(
            @AuthenticationPrincipal UserPrincipal principal) {
        return ResponseEntity.ok(ApiResponse.success("Reviews loaded", accountService.getCustomerReviewsWorkspace(principal.getId())));
    }

    @PostMapping("/reviews")
    @Operation(summary = "Submit Verified-Purchaser Review")
    public ResponseEntity<ApiResponse<Map<String, Object>>> createReview(
            @AuthenticationPrincipal UserPrincipal principal,
            @RequestBody Map<String, Object> body) {
        Long productId = body.get("productId") instanceof Number n ? n.longValue() : null;
        Integer rating = body.get("rating") instanceof Number n ? n.intValue() : null;
        String comment = body.get("comment") != null ? String.valueOf(body.get("comment")) : "";
        Map<String, Object> created = accountService.createVerifiedReview(principal.getId(), productId, rating, comment);
        return new ResponseEntity<>(ApiResponse.success("Review submitted", created), HttpStatus.CREATED);
    }

    @PutMapping("/reviews/{reviewId}")
    @Operation(summary = "Edit Own Review")
    public ResponseEntity<ApiResponse<Map<String, Object>>> updateReview(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable Long reviewId,
            @RequestBody Map<String, Object> body) {
        Integer rating = body.get("rating") instanceof Number n ? n.intValue() : null;
        String comment = body.get("comment") != null ? String.valueOf(body.get("comment")) : "";
        Map<String, Object> updated = accountService.updateOwnReview(principal.getId(), reviewId, rating, comment);
        return ResponseEntity.ok(ApiResponse.success("Review updated", updated));
    }

    @DeleteMapping("/reviews/{reviewId}")
    @Operation(summary = "Delete Own Review")
    public ResponseEntity<ApiResponse<Void>> deleteReview(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable Long reviewId) {
        accountService.deleteOwnReview(principal.getId(), reviewId);
        return ResponseEntity.ok(ApiResponse.success("Review deleted"));
    }

    // ----------------------------------------------------------------------
    // Coupons & Offers
    // ----------------------------------------------------------------------

    @GetMapping("/coupons")
    @Operation(summary = "Get Available, Used, and Expired Coupons")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getCoupons(
            @AuthenticationPrincipal UserPrincipal principal) {
        return ResponseEntity.ok(ApiResponse.success("Coupons retrieved", accountService.getCustomerCoupons(principal.getId())));
    }

    // ----------------------------------------------------------------------
    // Notifications Centre
    // ----------------------------------------------------------------------

    @GetMapping("/notifications")
    @Operation(summary = "Get Customer Notification Feed")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getNotifications(
            @AuthenticationPrincipal UserPrincipal principal,
            @RequestParam(required = false) String category) {
        return ResponseEntity.ok(ApiResponse.success("Notifications retrieved", notificationService.getNotificationsFeed(principal.getId(), category)));
    }

    @PatchMapping("/notifications/{id}/read")
    @Operation(summary = "Mark Notification as Read")
    public ResponseEntity<ApiResponse<CustomerNotification>> markNotificationRead(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success("Notification marked as read", notificationService.markAsRead(principal.getId(), id)));
    }

    @PatchMapping("/notifications/read-all")
    @Operation(summary = "Mark All Notifications as Read")
    public ResponseEntity<ApiResponse<Map<String, Object>>> markAllNotificationsRead(
            @AuthenticationPrincipal UserPrincipal principal) {
        long remaining = notificationService.markAllAsRead(principal.getId());
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("unreadCount", remaining);
        return ResponseEntity.ok(ApiResponse.success("All notifications marked as read", res));
    }

    // ----------------------------------------------------------------------
    // Saved Payment Preferences (Strictly Safe / Non-Sensitive)
    // ----------------------------------------------------------------------

    @GetMapping("/payment-preferences")
    @Operation(summary = "Get Payment Methods & Non-Sensitive Preferences")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getPaymentOverview(
            @AuthenticationPrincipal UserPrincipal principal) {
        return ResponseEntity.ok(ApiResponse.success("Payment preferences retrieved", accountService.getPaymentOverview(principal.getId())));
    }

    @PutMapping("/payment-preferences/preferred-method")
    @Operation(summary = "Set Preferred Checkout Payment Method")
    public ResponseEntity<ApiResponse<Map<String, Object>>> updatePreferredMethod(
            @AuthenticationPrincipal UserPrincipal principal,
            @RequestBody Map<String, String> body) {
        String method = accountService.updatePreferredPaymentMethod(principal.getId(), body.get("preferredPaymentMethod"));
        return ResponseEntity.ok(ApiResponse.success("Preferred payment method saved", Map.of("preferredPaymentMethod", method)));
    }

    @PostMapping("/payment-preferences")
    @Operation(summary = "Add Non-Sensitive Saved Payment Preference")
    public ResponseEntity<ApiResponse<CustomerPaymentPreference>> addPaymentPreference(
            @AuthenticationPrincipal UserPrincipal principal,
            @RequestBody Map<String, Object> body) {
        String methodType = body.get("methodType") != null ? String.valueOf(body.get("methodType")) : "PAYU_UPI";
        String label = body.get("label") != null ? String.valueOf(body.get("label")) : "";
        String maskedReference = body.get("maskedReference") != null ? String.valueOf(body.get("maskedReference")) : "";
        boolean isDefault = Boolean.TRUE.equals(body.get("isDefault"));

        CustomerPaymentPreference created = accountService.addPaymentPreference(
                principal.getId(), methodType, label, maskedReference, isDefault);
        return new ResponseEntity<>(ApiResponse.success("Payment preference saved", created), HttpStatus.CREATED);
    }

    @PatchMapping("/payment-preferences/{id}/default")
    @Operation(summary = "Set Default Payment Preference")
    public ResponseEntity<ApiResponse<Void>> setDefaultPaymentPref(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable Long id) {
        accountService.setDefaultPaymentPreference(principal.getId(), id);
        return ResponseEntity.ok(ApiResponse.success("Default payment preference updated"));
    }

    @DeleteMapping("/payment-preferences/{id}")
    @Operation(summary = "Remove Payment Preference")
    public ResponseEntity<ApiResponse<Void>> deletePaymentPref(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable Long id) {
        accountService.deletePaymentPreference(principal.getId(), id);
        return ResponseEntity.ok(ApiResponse.success("Payment preference removed"));
    }

    // ----------------------------------------------------------------------
    // Support Centre & Tickets
    // ----------------------------------------------------------------------

    @GetMapping("/support")
    @Operation(summary = "Get Support Workspace (FAQs, Tickets, Store Contact Info)")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getSupportWorkspace(
            @AuthenticationPrincipal UserPrincipal principal) {
        return ResponseEntity.ok(ApiResponse.success("Support hub loaded", accountService.getSupportWorkspace(principal.getId())));
    }

    @PostMapping("/support/tickets")
    @Operation(summary = "Submit Customer Support Request")
    public ResponseEntity<ApiResponse<SupportTicket>> createSupportTicket(
            @AuthenticationPrincipal UserPrincipal principal,
            @RequestBody Map<String, String> body) {
        SupportTicket saved = accountService.createSupportTicket(
                principal.getId(),
                body.get("category"),
                body.get("subject"),
                body.get("orderNumber"),
                body.get("message")
        );
        return new ResponseEntity<>(ApiResponse.success("Support request submitted", saved), HttpStatus.CREATED);
    }

    private String extractCurrentSid(HttpServletRequest request) {
        if (request == null) return null;
        String auth = request.getHeader("Authorization");
        if (StringUtils.hasText(auth) && auth.startsWith("Bearer ")) {
            try {
                return tokenProvider.getSessionIdFromToken(auth.substring(7));
            } catch (Exception ignored) {}
        }
        return null;
    }
}
