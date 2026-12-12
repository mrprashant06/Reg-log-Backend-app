package com.ecommerce.reglog.controller;

import com.ecommerce.reglog.dto.request.*;
import com.ecommerce.reglog.entity.OtpVerification;
import com.ecommerce.reglog.entity.User;
import com.ecommerce.reglog.repository.OtpVerificationRepository;
import com.ecommerce.reglog.repository.UserRepository;
import com.ecommerce.reglog.security.JwtTokenProvider;
import com.ecommerce.reglog.security.UserPrincipal;
import com.ecommerce.reglog.service.EmailService;
import com.ecommerce.reglog.service.TokenBlacklistService;
import com.ecommerce.reglog.service.WhatsAppNotificationService;
import com.ecommerce.reglog.service.impl.CustomerNotificationService;
import com.ecommerce.reglog.service.impl.UserSessionService;
import com.ecommerce.reglog.util.ValidationUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(originPatterns = "*", allowCredentials = "true")
@Tag(name = "VASTRA Auth & OTP API", description = "Endpoints for Registration, Login, Forgot Password, Change Password, and Email/WhatsApp OTP Verification")
public class AuthApiController {

    private static final Logger logger = LoggerFactory.getLogger(AuthApiController.class);
    private static final SecureRandom secureRandom = new SecureRandom();

    private final UserRepository userRepository;
    private final OtpVerificationRepository otpVerificationRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final TokenBlacklistService tokenBlacklistService;
    private final EmailService emailService;
    private final WhatsAppNotificationService whatsAppNotificationService;
    private final UserSessionService userSessionService;
    private final CustomerNotificationService customerNotificationService;

    public AuthApiController(UserRepository userRepository,
                             OtpVerificationRepository otpVerificationRepository,
                             PasswordEncoder passwordEncoder,
                             JwtTokenProvider jwtTokenProvider,
                             TokenBlacklistService tokenBlacklistService,
                             EmailService emailService,
                             WhatsAppNotificationService whatsAppNotificationService) {
        this(userRepository, otpVerificationRepository, passwordEncoder, jwtTokenProvider,
                tokenBlacklistService, emailService, whatsAppNotificationService, null, null);
    }

    @org.springframework.beans.factory.annotation.Autowired
    public AuthApiController(UserRepository userRepository,
                             OtpVerificationRepository otpVerificationRepository,
                             PasswordEncoder passwordEncoder,
                             JwtTokenProvider jwtTokenProvider,
                             TokenBlacklistService tokenBlacklistService,
                             EmailService emailService,
                             WhatsAppNotificationService whatsAppNotificationService,
                             UserSessionService userSessionService,
                             CustomerNotificationService customerNotificationService) {
        this.userRepository = userRepository;
        this.otpVerificationRepository = otpVerificationRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
        this.tokenBlacklistService = tokenBlacklistService;
        this.emailService = emailService;
        this.whatsAppNotificationService = whatsAppNotificationService;
        this.userSessionService = userSessionService;
        this.customerNotificationService = customerNotificationService;
    }

    private Map<String, Object> buildUserMap(User user) {
        Map<String, Object> userMap = new HashMap<>();
        userMap.put("id", user.getId());
        userMap.put("fullName", user.getFullName());
        userMap.put("firstName", user.getFirstName());
        userMap.put("lastName", user.getLastName());
        userMap.put("email", user.getEmail());
        userMap.put("phone", user.getPhone());
        userMap.put("phoneNumber", user.getPhone());
        userMap.put("gender", user.getGender());
        userMap.put("dateOfBirth", user.getDateOfBirth());
        userMap.put("profileImageUrl", user.getProfileImageUrl());
        userMap.put("authPreference", user.getAuthPreference());
        userMap.put("isEmailVerified", user.getIsEmailVerified());
        userMap.put("isPhoneVerified", user.getIsPhoneVerified());
        userMap.put("preferredPaymentMethod", user.getPreferredPaymentMethod());
        userMap.put("whatsappOrderUpdatesOptIn", user.getWhatsappOrderUpdatesOptIn());
        userMap.put("whatsappMarketingOptIn", user.getWhatsappMarketingOptIn());
        userMap.put("marketingEmailOptIn", user.getMarketingEmailOptIn());
        userMap.put("securityAlertsOptIn", user.getSecurityAlertsOptIn());
        userMap.put("role", user.getRole());
        userMap.put("roles", java.util.List.of(user.getRole() != null ? user.getRole() : "ROLE_CUSTOMER"));
        userMap.put("status", user.getStatus());
        userMap.put("lastLoginAt", user.getLastLoginAt());
        userMap.put("createdAt", user.getCreatedAt());
        return userMap;
    }

    private ResponseEntity<Map<String, Object>> errorResponse(HttpStatus status, String message) {
        Map<String, Object> err = new HashMap<>();
        err.put("success", false);
        err.put("message", message);
        return ResponseEntity.status(status).body(err);
    }

    private String normalizeOtpIdentifier(String raw) {
        if (raw == null) return "";
        String trimmed = raw.trim();
        if (trimmed.contains("@")) {
            return trimmed.toLowerCase();
        }
        String indianMobile = ValidationUtils.normalizeIndianMobile(trimmed);
        if (indianMobile != null) {
            return indianMobile;
        }
        String cleaned = ValidationUtils.cleanPhone(trimmed);
        return cleaned != null ? cleaned : trimmed;
    }

    private String alternatePhoneIdentifier(String raw) {
        if (raw == null || raw.contains("@")) return null;
        String indian = ValidationUtils.normalizeIndianMobile(raw);
        if (indian != null) {
            return indian.substring(3); // 10-digit variant for legacy DB / OTP rows
        }
        return ValidationUtils.cleanPhone(raw);
    }

    private Optional<User> findUserByFlexibleIdentifier(String rawIdentifier) {
        if (!StringUtils.hasText(rawIdentifier)) return Optional.empty();
        String trimmed = rawIdentifier.trim();
        String normalized = normalizeOtpIdentifier(trimmed);

        Optional<User> match = userRepository.findByIdentifier(normalized);
        if (match.isPresent()) return match;

        if (!normalized.equals(trimmed)) {
            match = userRepository.findByIdentifier(trimmed);
            if (match.isPresent()) return match;
        }

        String alt = alternatePhoneIdentifier(trimmed);
        if (StringUtils.hasText(alt) && !alt.equals(normalized) && !alt.equals(trimmed)) {
            return userRepository.findByIdentifier(alt);
        }
        return Optional.empty();
    }

    private String normalizeOtpPurpose(String rawPurpose) {
        String p = rawPurpose != null ? rawPurpose.toUpperCase().trim() : "REGISTRATION";
        return "RESET_PASSWORD".equals(p) ? "PASSWORD_RESET" : p;
    }

    private ResponseEntity<Map<String, Object>> dispatchOtpAndRespond(
            boolean isEmailChannel,
            String storageIdentifier,
            String targetContact,
            String recipientName,
            String purpose,
            String successMessage) {

        int code = 100000 + secureRandom.nextInt(900000);
        String otpCode = String.valueOf(code);

        Instant expiresAt = Instant.now().plusSeconds(300);
        OtpVerification otpVerification = new OtpVerification(storageIdentifier, otpCode, purpose, expiresAt);
        OtpVerification savedOtp = otpVerificationRepository.save(otpVerification);

        try {
            if (isEmailChannel) {
                emailService.sendOtpEmail(targetContact, recipientName, otpCode, purpose, 5);
            } else {
                whatsAppNotificationService.sendOtpWhatsApp(targetContact, recipientName, otpCode, purpose, 5);
            }
        } catch (IllegalArgumentException ex) {
            otpVerificationRepository.delete(savedOtp);
            return errorResponse(HttpStatus.BAD_REQUEST, ex.getMessage());
        } catch (Exception ex) {
            otpVerificationRepository.delete(savedOtp);
            return errorResponse(HttpStatus.SERVICE_UNAVAILABLE, ex.getMessage());
        }

        String channel = isEmailChannel ? "EMAIL" : "WHATSAPP";
        logger.info("Dispatched {} verification OTP via {} to {}", purpose, channel, targetContact);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("channel", channel);
        response.put("message", successMessage);
        response.put("identifier", targetContact);
        response.put("purpose", purpose);
        response.put("expiresInSeconds", 300);
        return ResponseEntity.ok(response);
    }

    /**
     * Dispatch a 6-digit OTP code via Email (for email addresses) or WhatsApp (for mobile numbers).
     */
    @PostMapping("/send-otp")
    @Operation(summary = "Generate and Send 6-digit OTP", description = "Generates a cryptographically secure 6-digit OTP and dispatches it via Email or WhatsApp.")
    public ResponseEntity<Map<String, Object>> sendOtp(@Valid @RequestBody SendOtpDto dto) {
        String rawIdentifier = dto.getIdentifier().trim();
        String lookupKey = normalizeOtpIdentifier(rawIdentifier);
        String purpose = normalizeOtpPurpose(dto.getPurpose());
        boolean isEmail = lookupKey.contains("@");

        String targetContact;
        String recipientName = "Valued Member";

        if (isEmail) {
            if (!ValidationUtils.isValidEmail(lookupKey)) {
                return errorResponse(HttpStatus.BAD_REQUEST, "Please enter a valid email address.");
            }
            if ("LOGIN".equals(purpose)) {
                Optional<User> optUser = userRepository.findByIdentifier(lookupKey);
                if (optUser.isEmpty()) {
                    return errorResponse(HttpStatus.NOT_FOUND, "No account registered with email: " + lookupKey);
                }
                User user = optUser.get();
                targetContact = ValidationUtils.isValidEmail(user.getEmail()) ? user.getEmail().trim() : lookupKey;
                recipientName = user.getFullName();
            } else {
                if (userRepository.existsByEmailIgnoreCase(lookupKey)) {
                    return errorResponse(HttpStatus.CONFLICT, "An account with email " + lookupKey + " already exists. Please sign in.");
                }
                targetContact = lookupKey;
            }
            return dispatchOtpAndRespond(
                    true,
                    lookupKey,
                    targetContact,
                    recipientName,
                    purpose,
                    "6-digit verification code sent to " + targetContact + ". Please check your email inbox."
            );
        } else {
            if (!ValidationUtils.isValidPhone(lookupKey)) {
                return errorResponse(HttpStatus.BAD_REQUEST, "Please enter a valid 10-digit mobile number.");
            }
            if ("LOGIN".equals(purpose)) {
                Optional<User> optUser = findUserByFlexibleIdentifier(rawIdentifier);
                if (optUser.isEmpty()) {
                    return errorResponse(HttpStatus.NOT_FOUND, "No account registered with mobile number: " + rawIdentifier);
                }
                User user = optUser.get();
                targetContact = StringUtils.hasText(user.getPhone()) ? user.getPhone().trim() : lookupKey;
                recipientName = user.getFullName();
            } else {
                if (findUserByFlexibleIdentifier(rawIdentifier).isPresent()) {
                    return errorResponse(HttpStatus.CONFLICT, "An account with mobile number " + rawIdentifier + " already exists. Please sign in.");
                }
                targetContact = lookupKey;
            }
            return dispatchOtpAndRespond(
                    false,
                    lookupKey,
                    targetContact,
                    recipientName,
                    purpose,
                    "6-digit verification code sent via WhatsApp to " + targetContact + ". Please check your WhatsApp."
            );
        }
    }

    private record OtpCheckResult(OtpVerification record, ResponseEntity<Map<String, Object>> error) {}

    private OtpCheckResult checkActiveOtp(
            String lookupKey,
            String altEmailKey,
            String purpose,
            String submittedCode,
            String missingMessage) {

        Optional<OtpVerification> optOtp = otpVerificationRepository
                .findTopByIdentifierAndPurposeAndIsConsumedFalseOrderByCreatedAtDesc(lookupKey, purpose);

        if (optOtp.isEmpty() && altEmailKey != null && !altEmailKey.equals(lookupKey)) {
            optOtp = otpVerificationRepository
                    .findTopByIdentifierAndPurposeAndIsConsumedFalseOrderByCreatedAtDesc(altEmailKey, purpose);
        }

        if (optOtp.isEmpty()) {
            return new OtpCheckResult(null, errorResponse(HttpStatus.BAD_REQUEST, missingMessage));
        }

        OtpVerification record = optOtp.get();
        if (record.getExpiresAt().isBefore(Instant.now())) {
            return new OtpCheckResult(null, errorResponse(HttpStatus.BAD_REQUEST, "The OTP code has expired. Please request a new OTP."));
        }

        if (record.getAttemptsCount() >= 5) {
            return new OtpCheckResult(null, errorResponse(HttpStatus.BAD_REQUEST, "Maximum verification attempts exceeded. Please generate a new OTP."));
        }

        if (!record.getOtpCode().equals(submittedCode)) {
            record.setAttemptsCount(record.getAttemptsCount() + 1);
            otpVerificationRepository.save(record);
            return new OtpCheckResult(null, errorResponse(HttpStatus.BAD_REQUEST, "Invalid 6-digit OTP code. Please try again."));
        }

        return new OtpCheckResult(record, null);
    }

    /**
     * Verify an OTP code before finalizing action.
     */
    @PostMapping("/verify-otp")
    @Operation(summary = "Verify OTP Code", description = "Verifies the 6-digit OTP code against the database record.")
    public ResponseEntity<Map<String, Object>> verifyOtp(@Valid @RequestBody VerifyOtpDto dto) {
        String lookupKey = normalizeOtpIdentifier(dto.getIdentifier());
        String altKey = alternatePhoneIdentifier(dto.getIdentifier());
        String purpose = normalizeOtpPurpose(dto.getPurpose());
        String otpCode = dto.getOtpCode().trim();

        OtpCheckResult check = checkActiveOtp(
                lookupKey,
                altKey,
                purpose,
                otpCode,
                "No active OTP request found for " + dto.getIdentifier().trim() + ". Please request a new OTP."
        );
        if (check.error() != null) {
            return check.error();
        }

        // Keep PASSWORD_RESET active for the subsequent reset-password submission; consume one-step OTPs immediately.
        if (!"PASSWORD_RESET".equals(purpose)) {
            check.record().setIsConsumed(true);
            otpVerificationRepository.save(check.record());
        }

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "OTP verified successfully!");
        return ResponseEntity.ok(response);
    }

    /**
     * User Sign Up endpoint with strict validation rules:
     * - Full name: min 3, max 100 characters
     * - Email / Mobile number: unique, valid format
     * - Password: min 8 characters, 1 uppercase, 1 lowercase, 1 numeric, 1 special character
     * - Confirmed password must match
     * - Password encrypted via BCrypt
     */
    @PostMapping("/register")
    @Operation(summary = "Register User Account", description = "Registers user into MySQL database using Password or OTP with comprehensive validation.")
    public ResponseEntity<Map<String, Object>> register(@Valid @RequestBody RegisterUserDto dto) {
        // 1. Validate Full Name
        if (!ValidationUtils.isValidFullName(dto.getFullName())) {
            Map<String, Object> err = new HashMap<>();
            err.put("success", false);
            err.put("message", "Full Name must be between 3 and 100 characters long.");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
        }

        String identifier = dto.getIdentifier().trim();
        String authPreference = dto.getAuthPreference() != null ? dto.getAuthPreference().toUpperCase().trim() : "PASSWORD";
        boolean isEmail = identifier.contains("@");

        String email = null;
        String phone = null;

        // 2. Validate Contact Format & Uniqueness
        if (isEmail) {
            email = identifier.toLowerCase();
            if (!ValidationUtils.isValidEmail(email)) {
                Map<String, Object> err = new HashMap<>();
                err.put("success", false);
                err.put("message", "Please enter a valid email address (e.g. name@domain.com).");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
            }
            if (userRepository.existsByEmailIgnoreCase(email)) {
                Map<String, Object> err = new HashMap<>();
                err.put("success", false);
                err.put("message", "An account with email " + email + " already exists. Please log in.");
                return ResponseEntity.status(HttpStatus.CONFLICT).body(err);
            }
        } else {
            String indianMobile = ValidationUtils.normalizeIndianMobile(identifier);
            phone = indianMobile != null ? indianMobile : ValidationUtils.cleanPhone(identifier);
            if (!ValidationUtils.isValidPhone(phone)) {
                Map<String, Object> err = new HashMap<>();
                err.put("success", false);
                err.put("message", "Mobile number must contain between 10 and 15 digits.");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
            }
            if (findUserByFlexibleIdentifier(identifier).isPresent()) {
                Map<String, Object> err = new HashMap<>();
                err.put("success", false);
                err.put("message", "An account with mobile number " + phone + " already exists. Please log in.");
                return ResponseEntity.status(HttpStatus.CONFLICT).body(err);
            }
        }

        String passwordHash = null;

        // 3. Validate Password Security Requirements
        if ("PASSWORD".equals(authPreference)) {
            if (!StringUtils.hasText(dto.getPassword())) {
                Map<String, Object> err = new HashMap<>();
                err.put("success", false);
                err.put("message", "Password is required for Password verification mode.");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
            }

            String passwordError = ValidationUtils.getPasswordValidationError(dto.getPassword());
            if (passwordError != null) {
                Map<String, Object> err = new HashMap<>();
                err.put("success", false);
                err.put("message", passwordError);
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
            }

            if (dto.getConfirmPassword() == null || !dto.getPassword().equals(dto.getConfirmPassword())) {
                Map<String, Object> err = new HashMap<>();
                err.put("success", false);
                err.put("message", "Confirmed password does not match the password.");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
            }

            passwordHash = passwordEncoder.encode(dto.getPassword());
        } else if ("OTP".equals(authPreference)) {
            if (!StringUtils.hasText(dto.getOtpCode())) {
                return errorResponse(HttpStatus.BAD_REQUEST, "Please enter the 6-digit OTP code to complete sign up.");
            }

            String otpKey = normalizeOtpIdentifier(identifier);
            String altKey = isEmail ? email : alternatePhoneIdentifier(identifier);
            OtpCheckResult check = checkActiveOtp(
                    otpKey,
                    altKey,
                    "REGISTRATION",
                    dto.getOtpCode().trim(),
                    "No active verification OTP found. Please click 'Send Code' and enter the code sent to your " + (isEmail ? "email." : "WhatsApp.")
            );
            if (check.error() != null) {
                return check.error();
            }
            check.record().setIsConsumed(true);
            otpVerificationRepository.save(check.record());
            passwordHash = passwordEncoder.encode("OTP_AUTH_" + secureRandom.nextInt(1000000));
        }

        // 4. Save User in Database
        User user = new User();
        user.setFullName(dto.getFullName().trim());
        user.setEmail(email);
        user.setPhone(phone);
        user.setPasswordHash(passwordHash);
        user.setAuthPreference(authPreference);
        user.setIsEmailVerified(isEmail);
        user.setIsPhoneVerified(!isEmail);
        user.setRole("ROLE_CUSTOMER");
        user.setStatus("ACTIVE");

        User savedUser = userRepository.save(user);
        if (ValidationUtils.isValidEmail(savedUser.getEmail())) {
            emailService.sendWelcomeEmail(savedUser.getEmail(), savedUser.getFullName());
        }
        logger.info("New User registered successfully in MySQL: ID={}, Name={}, Contact={}",
                savedUser.getId(), savedUser.getFullName(), identifier);

        Map<String, Object> userMap = new HashMap<>();
        userMap.put("id", savedUser.getId());
        userMap.put("fullName", savedUser.getFullName());
        userMap.put("email", savedUser.getEmail());
        userMap.put("phone", savedUser.getPhone());
        userMap.put("authPreference", savedUser.getAuthPreference());
        userMap.put("role", savedUser.getRole());
        userMap.put("status", savedUser.getStatus());

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Account created successfully! Redirecting to login...");
        response.put("user", userMap);
        response.put("registeredIdentifier", identifier);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * User Login endpoint.
     */
    @PostMapping("/login")
    @Operation(summary = "User Login", description = "Authenticates user using Password or OTP and returns session JWT.")
    public ResponseEntity<Map<String, Object>> login(@Valid @RequestBody LoginUserDto dto, HttpServletRequest request) {
        String rawIdentifier = dto.getIdentifier().trim();
        String lookupKey = normalizeOtpIdentifier(rawIdentifier);
        String authMode = dto.getAuthMode() != null ? dto.getAuthMode().toUpperCase().trim() : "PASSWORD";

        Optional<User> optUser = findUserByFlexibleIdentifier(rawIdentifier);
        if (optUser.isEmpty()) {
            return errorResponse(HttpStatus.NOT_FOUND, "No account registered with identifier: " + rawIdentifier);
        }

        User user = optUser.get();

        if ("PASSWORD".equals(authMode)) {
            if (!StringUtils.hasText(dto.getPassword())) {
                return errorResponse(HttpStatus.BAD_REQUEST, "Password is required for login.");
            }
            if (user.getPasswordHash() == null || !passwordEncoder.matches(dto.getPassword(), user.getPasswordHash())) {
                return errorResponse(HttpStatus.UNAUTHORIZED, "Invalid credentials. Please verify your password.");
            }
        } else if ("OTP".equals(authMode)) {
            if (!StringUtils.hasText(dto.getOtpCode())) {
                return errorResponse(HttpStatus.BAD_REQUEST, "Please enter the 6-digit OTP code to log in.");
            }

            String altKey = lookupKey.contains("@")
                    ? (user.getEmail() != null ? user.getEmail().trim().toLowerCase() : null)
                    : (StringUtils.hasText(user.getPhone()) ? normalizeOtpIdentifier(user.getPhone()) : alternatePhoneIdentifier(rawIdentifier));
            OtpCheckResult check = checkActiveOtp(
                    lookupKey,
                    altKey,
                    "LOGIN",
                    dto.getOtpCode().trim(),
                    "No active OTP found. Please click 'Send OTP' first."
            );
            if (check.error() != null) {
                return check.error();
            }

            check.record().setIsConsumed(true);
            otpVerificationRepository.save(check.record());
        }

        user.setLastLoginAt(Instant.now());
        userRepository.save(user);

        // Generate Session & JWT Access Token
        String sid = userSessionService != null ? userSessionService.createSession(user, request) : null;
        UserPrincipal principal = UserPrincipal.create(user);
        String token = jwtTokenProvider.generateTokenFromUserPrincipal(principal, sid);

        Map<String, Object> userMap = buildUserMap(user);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Welcome back, " + user.getFullName() + "!");
        response.put("token", token);
        response.put("user", userMap);

        return ResponseEntity.ok(response);
    }

    /**
     * Forgot Password Step 1: Send Password Reset OTP via email
     * Accepts registered email (or mobile linked to an email account), validates existence, emails 6-digit OTP.
     */
    @PostMapping("/forgot-password")
    @Operation(summary = "Forgot Password - Send OTP", description = "Sends 6-digit OTP to registered email address or WhatsApp mobile number for password reset.")
    public ResponseEntity<Map<String, Object>> forgotPassword(@Valid @RequestBody ForgotPasswordDto dto) {
        String rawIdentifier = dto.getIdentifier().trim();
        String lookupKey = normalizeOtpIdentifier(rawIdentifier);

        Optional<User> optUser = findUserByFlexibleIdentifier(rawIdentifier);
        if (optUser.isEmpty()) {
            return errorResponse(HttpStatus.NOT_FOUND, "No registered account found with that email or mobile number.");
        }

        User user = optUser.get();
        if (lookupKey.contains("@")) {
            String targetEmail = ValidationUtils.isValidEmail(lookupKey) ? lookupKey : user.getEmail();
            if (!ValidationUtils.isValidEmail(targetEmail)) {
                return errorResponse(HttpStatus.BAD_REQUEST, "No valid email address is linked to this account for password reset.");
            }
            return dispatchOtpAndRespond(
                    true,
                    lookupKey,
                    targetEmail.trim(),
                    user.getFullName(),
                    "PASSWORD_RESET",
                    "6-digit password reset code sent to " + targetEmail.trim() + ". Please check your inbox."
            );
        }

        String targetPhone = StringUtils.hasText(user.getPhone()) ? user.getPhone().trim() : lookupKey;
        if (ValidationUtils.isValidPhone(targetPhone)) {
            return dispatchOtpAndRespond(
                    false,
                    lookupKey,
                    targetPhone,
                    user.getFullName(),
                    "PASSWORD_RESET",
                    "6-digit password reset code sent via WhatsApp to " + targetPhone + ". Please check your WhatsApp."
            );
        }

        if (ValidationUtils.isValidEmail(user.getEmail())) {
            return dispatchOtpAndRespond(
                    true,
                    lookupKey,
                    user.getEmail().trim(),
                    user.getFullName(),
                    "PASSWORD_RESET",
                    "6-digit password reset code sent to " + user.getEmail().trim() + ". Please check your inbox."
            );
        }

        return errorResponse(HttpStatus.BAD_REQUEST, "No valid WhatsApp number or email address is linked to this account.");
    }

    /**
     * Forgot Password Step 2: Reset / Restart Password with verified OTP
     * Validates OTP, verifies new password complexity, confirms match, hashes with BCrypt, updates MySQL database.
     */
    @PostMapping("/reset-password")
    @Operation(summary = "Forgot Password - Reset Password", description = "Resets user password after verifying OTP with strict password validation.")
    public ResponseEntity<Map<String, Object>> resetPasswordWithOtp(@Valid @RequestBody ResetPasswordWithOtpDto dto) {
        String rawIdentifier = dto.getIdentifier().trim();
        String lookupKey = normalizeOtpIdentifier(rawIdentifier);

        Optional<User> optUser = findUserByFlexibleIdentifier(rawIdentifier);
        if (optUser.isEmpty()) {
            return errorResponse(HttpStatus.NOT_FOUND, "No account found matching: " + rawIdentifier);
        }

        User user = optUser.get();

        // 1. Verify OTP code
        String altKey = lookupKey.contains("@")
                ? (user.getEmail() != null ? user.getEmail().trim().toLowerCase() : null)
                : alternatePhoneIdentifier(rawIdentifier);
        OtpCheckResult check = checkActiveOtp(
                lookupKey,
                altKey,
                "PASSWORD_RESET",
                dto.getOtpCode().trim(),
                "No active password reset OTP request found. Please request a new code."
        );
        if (check.error() != null) {
            return check.error();
        }
        OtpVerification record = check.record();

        // 2. Validate New Password Requirements
        String passwordError = ValidationUtils.getPasswordValidationError(dto.getNewPassword());
        if (passwordError != null) {
            return errorResponse(HttpStatus.BAD_REQUEST, passwordError);
        }

        if (dto.getConfirmPassword() == null || !dto.getNewPassword().equals(dto.getConfirmPassword())) {
            return errorResponse(HttpStatus.BAD_REQUEST, "Confirmed password does not match the new password.");
        }

        // 3. Ensure new password is not identical to current password
        if (user.getPasswordHash() != null && passwordEncoder.matches(dto.getNewPassword(), user.getPasswordHash())) {
            return errorResponse(HttpStatus.BAD_REQUEST, "New password cannot be the same as your current password.");
        }

        // 4. Update Password in MySQL
        user.setPasswordHash(passwordEncoder.encode(dto.getNewPassword()));
        userRepository.save(user);

        if (customerNotificationService != null) {
            customerNotificationService.recordNotification(
                    user,
                    CustomerNotificationService.CAT_ACCOUNT_SECURITY,
                    "Password Updated Successfully",
                    "Your VASTRA Atelier account password was changed cleanly.",
                    "IN_APP",
                    "SEC_PW_" + Instant.now().toEpochMilli(),
                    null,
                    "/account/security"
            );
        }

        // Mark OTP consumed
        record.setIsConsumed(true);
        otpVerificationRepository.save(record);

        logger.info("Password successfully reset for user: {}", user.getEmail() != null ? user.getEmail() : rawIdentifier);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Password has been reset successfully! Please log in with your new password.");
        return ResponseEntity.ok(response);
    }

    /**
     * Change Password for Authenticated User
     * Verifies current password, validates new password complexity, confirms match, hashes with BCrypt, updates MySQL database.
     */
    @PostMapping("/change-password")
    @Operation(summary = "Change Password (Authenticated)", description = "Updates password when providing valid current password.")
    public ResponseEntity<Map<String, Object>> changePassword(
            @AuthenticationPrincipal UserPrincipal principal,
            @Valid @RequestBody ChangePasswordDto dto) {

        if (principal == null) {
            Map<String, Object> err = new HashMap<>();
            err.put("success", false);
            err.put("message", "Unauthorized. Please log in first.");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(err);
        }

        Optional<User> optUser = userRepository.findById(principal.getId());
        if (optUser.isEmpty()) {
            Map<String, Object> err = new HashMap<>();
            err.put("success", false);
            err.put("message", "User account not found.");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(err);
        }

        User user = optUser.get();

        // 1. Verify current password
        if (user.getPasswordHash() != null && !passwordEncoder.matches(dto.getCurrentPassword(), user.getPasswordHash())) {
            Map<String, Object> err = new HashMap<>();
            err.put("success", false);
            err.put("message", "Current password entered is incorrect.");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
        }

        // 2. Validate new password complexity
        String passwordError = ValidationUtils.getPasswordValidationError(dto.getNewPassword());
        if (passwordError != null) {
            Map<String, Object> err = new HashMap<>();
            err.put("success", false);
            err.put("message", passwordError);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
        }

        if (dto.getConfirmPassword() == null || !dto.getNewPassword().equals(dto.getConfirmPassword())) {
            Map<String, Object> err = new HashMap<>();
            err.put("success", false);
            err.put("message", "Confirmed password does not match the new password.");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
        }

        // 3. Ensure new password != old password
        if (user.getPasswordHash() != null && passwordEncoder.matches(dto.getNewPassword(), user.getPasswordHash())) {
            Map<String, Object> err = new HashMap<>();
            err.put("success", false);
            err.put("message", "New password cannot be the same as your old password.");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
        }

        // 4. Update Password in MySQL
        user.setPasswordHash(passwordEncoder.encode(dto.getNewPassword()));
        userRepository.save(user);

        if (customerNotificationService != null) {
            customerNotificationService.recordNotification(
                    user,
                    CustomerNotificationService.CAT_ACCOUNT_SECURITY,
                    "Password Updated Successfully",
                    "Your VASTRA Atelier account password was changed cleanly.",
                    "IN_APP",
                    "SEC_PW_" + Instant.now().toEpochMilli(),
                    null,
                    "/account/security"
            );
        }

        logger.info("Password successfully changed for user ID: {}", user.getId());

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Password changed successfully!");
        return ResponseEntity.ok(response);
    }

    /**
     * Get details of currently authenticated user.
     */
    @GetMapping("/me")
    @Operation(summary = "Get Profile", description = "Returns profile details for the authenticated user.")
    public ResponseEntity<Map<String, Object>> getProfile(@AuthenticationPrincipal UserPrincipal principal) {
        if (principal == null) {
            Map<String, Object> err = new HashMap<>();
            err.put("success", false);
            err.put("message", "Unauthorized. Please log in.");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(err);
        }

        Optional<User> optUser = userRepository.findById(principal.getId());
        if (optUser.isEmpty()) {
            Map<String, Object> err = new HashMap<>();
            err.put("success", false);
            err.put("message", "User account not found.");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(err);
        }

        User user = optUser.get();
        Map<String, Object> userMap = buildUserMap(user);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("user", userMap);
        return ResponseEntity.ok(response);
    }

    /**
     * Sign Out and blacklist JWT token so it cannot be reused.
     */
    @PostMapping("/logout")
    @Operation(summary = "Sign Out", description = "Terminates the active session and invalidates the JWT access token.")
    public ResponseEntity<Map<String, Object>> logout(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            String token = bearerToken.substring(7);
            try {
                Date expirationDate = jwtTokenProvider.getExpirationDateFromToken(token);
                tokenBlacklistService.revokeToken(token, expirationDate.toInstant());
                if (userSessionService != null) {
                    String sid = jwtTokenProvider.getSessionIdFromToken(token);
                    userSessionService.deactivateSessionBySid(sid);
                }
            } catch (Exception e) {
                logger.warn("Could not parse token expiration for blacklist revocation: {}", e.getMessage());
            }
        }

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Signed out successfully. Token invalidated.");
        return ResponseEntity.ok(response);
    }
}
