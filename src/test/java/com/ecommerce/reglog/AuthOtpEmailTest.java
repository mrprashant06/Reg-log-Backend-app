package com.ecommerce.reglog;

import com.ecommerce.reglog.controller.AuthApiController;
import com.ecommerce.reglog.dto.request.*;
import com.ecommerce.reglog.entity.OtpVerification;
import com.ecommerce.reglog.entity.User;
import com.ecommerce.reglog.repository.OtpVerificationRepository;
import com.ecommerce.reglog.repository.UserRepository;
import com.ecommerce.reglog.security.JwtTokenProvider;
import com.ecommerce.reglog.service.EmailService;
import com.ecommerce.reglog.service.TokenBlacklistService;
import com.ecommerce.reglog.service.WhatsAppNotificationService;
import com.ecommerce.reglog.service.impl.EmailServiceImpl;
import com.ecommerce.reglog.service.impl.WhatsAppNotificationServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.mail.Session;
import jakarta.mail.internet.MimeMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.util.ReflectionTestUtils;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.templatemode.TemplateMode;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class AuthOtpEmailTest {

    private SpringTemplateEngine templateEngine;

    @BeforeEach
    void setUp() {
        ClassLoaderTemplateResolver resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("templates/");
        resolver.setSuffix(".html");
        resolver.setTemplateMode(TemplateMode.HTML);
        resolver.setCharacterEncoding(StandardCharsets.UTF_8.name());

        templateEngine = new SpringTemplateEngine();
        templateEngine.setTemplateResolver(resolver);
    }

    private EmailServiceImpl buildEmailService(JavaMailSender mailSender, String host) {
        EmailServiceImpl svc = new EmailServiceImpl(mailSender, templateEngine);
        ReflectionTestUtils.setField(svc, "mailHost", host);
        ReflectionTestUtils.setField(svc, "mailUsername", "concierge@vastra.in");
        ReflectionTestUtils.setField(svc, "fromEmail", "concierge@vastra.in");
        ReflectionTestUtils.setField(svc, "fromName", "VASTRA Atelier");
        ReflectionTestUtils.setField(svc, "storeName", "VASTRA");
        ReflectionTestUtils.setField(svc, "supportEmail", "concierge@vastra-atelier.com");
        ReflectionTestUtils.setField(svc, "supportPhone", "+91 80 4920 1800");
        return svc;
    }

    @Test
    @DisplayName("EmailServiceImpl renders HTML OTP email cleanly and sends via SMTP without falling back silently when unconfigured")
    void emailServiceSendsHtmlOtpAndRejectsMissingSmtp() throws Exception {
        JavaMailSender mailSender = mock(JavaMailSender.class);
        MimeMessage mimeMessage = new MimeMessage((Session) null);
        when(mailSender.createMimeMessage()).thenReturn(mimeMessage);

        EmailServiceImpl configured = buildEmailService(mailSender, "smtp.gmail.com");
        configured.sendOtpEmail("customer@vastra.in", "Prashant", "497109", "LOGIN", 5);

        verify(mailSender, times(1)).send(mimeMessage);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        mimeMessage.writeTo(out);
        String rawMime = out.toString(StandardCharsets.UTF_8);
        assertTrue(rawMime.contains("497109"));
        assertTrue(rawMime.contains("Prashant"));
        assertTrue(rawMime.contains("SIGN-IN VERIFICATION CODE"));

        EmailServiceImpl unconfigured = buildEmailService(null, "");
        assertThrows(IllegalStateException.class,
                () -> unconfigured.sendOtpEmail("customer@vastra.in", "Prashant", "497109", "PASSWORD_RESET", 5));
    }

    @Test
    @DisplayName("Login send-otp sends real email to entered address, never returns OTP in API JSON, and cleans up on SMTP failure")
    void sendOtpEmailsEnteredAddressAndNeverExposesOtpInJson() {
        UserRepository userRepo = mock(UserRepository.class);
        OtpVerificationRepository otpRepo = mock(OtpVerificationRepository.class);
        PasswordEncoder encoder = new BCryptPasswordEncoder();
        JwtTokenProvider jwt = mock(JwtTokenProvider.class);
        TokenBlacklistService blacklist = mock(TokenBlacklistService.class);
        EmailService emailService = mock(EmailService.class);

        User member = new User();
        member.setId(10L);
        member.setFullName("Member User");
        member.setEmail("member@vastra.test");
        when(userRepo.findByIdentifier("member@vastra.test")).thenReturn(Optional.of(member));

        AtomicReference<OtpVerification> savedRef = new AtomicReference<>();
        when(otpRepo.save(any(OtpVerification.class))).thenAnswer(inv -> {
            OtpVerification o = inv.getArgument(0);
            o.setId(1L);
            savedRef.set(o);
            return o;
        });

        AuthApiController controller = new AuthApiController(
                userRepo, otpRepo, encoder, jwt, blacklist, emailService, mock(WhatsAppNotificationService.class)
        );

        ResponseEntity<Map<String, Object>> okResp = controller.sendOtp(new SendOtpDto("Member@vastra.test", "LOGIN"));
        assertEquals(HttpStatus.OK, okResp.getStatusCode());
        assertNotNull(okResp.getBody());
        assertEquals(true, okResp.getBody().get("success"));
        assertEquals("EMAIL", okResp.getBody().get("channel"));
        assertFalse(okResp.getBody().containsKey("otp"), "OTP must never be leaked in API JSON");
        assertNotNull(savedRef.get());
        verify(emailService).sendOtpEmail("member@vastra.test", "Member User", savedRef.get().getOtpCode(), "LOGIN", 5);

        // When SMTP fails, saved OTP must be deleted and HTTP 503 returned
        doThrow(new IllegalStateException("SMTP mail server not configured"))
                .when(emailService).sendOtpEmail(anyString(), anyString(), anyString(), anyString(), anyInt());

        ResponseEntity<Map<String, Object>> errResp = controller.sendOtp(new SendOtpDto("member@vastra.test", "LOGIN"));
        assertEquals(HttpStatus.SERVICE_UNAVAILABLE, errResp.getStatusCode());
        verify(otpRepo, times(1)).delete(any(OtpVerification.class));
    }

    @Test
    @DisplayName("Forgot-password emails OTP without exposing code and preserves code across step-2 verify to step-3 reset")
    void forgotPasswordVerifyAndResetWorksEndToEnd() {
        UserRepository userRepo = mock(UserRepository.class);
        OtpVerificationRepository otpRepo = mock(OtpVerificationRepository.class);
        PasswordEncoder encoder = new BCryptPasswordEncoder();
        JwtTokenProvider jwt = mock(JwtTokenProvider.class);
        TokenBlacklistService blacklist = mock(TokenBlacklistService.class);
        EmailService emailService = mock(EmailService.class);

        User member = new User();
        member.setId(20L);
        member.setFullName("Reset User");
        member.setEmail("reset@vastra.test");
        member.setPasswordHash(encoder.encode("OldPass@123"));
        when(userRepo.findByIdentifier("reset@vastra.test")).thenReturn(Optional.of(member));

        AtomicReference<OtpVerification> activeOtp = new AtomicReference<>();
        when(otpRepo.save(any(OtpVerification.class))).thenAnswer(inv -> {
            OtpVerification o = inv.getArgument(0);
            activeOtp.set(o);
            return o;
        });
        when(otpRepo.findTopByIdentifierAndPurposeAndIsConsumedFalseOrderByCreatedAtDesc("reset@vastra.test", "PASSWORD_RESET"))
                .thenAnswer(inv -> Optional.ofNullable(activeOtp.get()).filter(o -> !Boolean.TRUE.equals(o.getIsConsumed())));

        AuthApiController controller = new AuthApiController(
                userRepo, otpRepo, encoder, jwt, blacklist, emailService, mock(WhatsAppNotificationService.class)
        );

        ResponseEntity<Map<String, Object>> forgotResp = controller.forgotPassword(new ForgotPasswordDto("reset@vastra.test"));
        assertEquals(HttpStatus.OK, forgotResp.getStatusCode());
        assertFalse(forgotResp.getBody().containsKey("otp"));
        String issuedCode = activeOtp.get().getOtpCode();
        verify(emailService).sendOtpEmail("reset@vastra.test", "Reset User", issuedCode, "PASSWORD_RESET", 5);

        // Step 2: verify-otp (including legacy RESET_PASSWORD purpose) succeeds without prematurely consuming
        ResponseEntity<Map<String, Object>> verifyResp = controller.verifyOtp(new VerifyOtpDto("reset@vastra.test", issuedCode, "RESET_PASSWORD"));
        assertEquals(HttpStatus.OK, verifyResp.getStatusCode());
        assertFalse(activeOtp.get().getIsConsumed());

        // Step 3: reset-password verifies and consumes OTP atomically
        ResetPasswordWithOtpDto resetDto = new ResetPasswordWithOtpDto("reset@vastra.test", issuedCode, "NewSecure@2026", "NewSecure@2026");
        ResponseEntity<Map<String, Object>> resetResp = controller.resetPasswordWithOtp(resetDto);
        assertEquals(HttpStatus.OK, resetResp.getStatusCode());
        assertTrue(activeOtp.get().getIsConsumed());
        assertTrue(encoder.matches("NewSecure@2026", member.getPasswordHash()));
    }

    @Test
    @DisplayName("OTP signup strictly blocks registration if no valid active OTP exists")
    void otpRegistrationStrictlyRequiresValidOtp() {
        UserRepository userRepo = mock(UserRepository.class);
        OtpVerificationRepository otpRepo = mock(OtpVerificationRepository.class);
        EmailService emailService = mock(EmailService.class);

        when(userRepo.existsByEmailIgnoreCase("newuser@vastra.in")).thenReturn(false);
        when(otpRepo.findTopByIdentifierAndPurposeAndIsConsumedFalseOrderByCreatedAtDesc("newuser@vastra.in", "REGISTRATION"))
                .thenReturn(Optional.empty());

        AuthApiController controller = new AuthApiController(
                userRepo, otpRepo, new BCryptPasswordEncoder(), mock(JwtTokenProvider.class), mock(TokenBlacklistService.class),
                emailService, mock(WhatsAppNotificationService.class)
        );

        RegisterUserDto dto = new RegisterUserDto();
        dto.setFullName("New Member");
        dto.setIdentifier("newuser@vastra.in");
        dto.setAuthPreference("OTP");
        dto.setOtpCode("123456");

        ResponseEntity<Map<String, Object>> resp = controller.register(dto);
        assertEquals(HttpStatus.BAD_REQUEST, resp.getStatusCode());
        verify(userRepo, never()).save(any());
    }

    @Test
    @DisplayName("Mobile OTP login and reset dispatch via WhatsApp without exposing OTP and roll back on 503 failure")
    void mobileOtpDispatchesViaWhatsAppAndRollsBackOnFailure() {
        UserRepository userRepo = mock(UserRepository.class);
        OtpVerificationRepository otpRepo = mock(OtpVerificationRepository.class);
        PasswordEncoder encoder = new BCryptPasswordEncoder();
        EmailService emailService = mock(EmailService.class);
        WhatsAppNotificationService whatsAppService = mock(WhatsAppNotificationService.class);

        User member = new User();
        member.setId(33L);
        member.setFullName("Rohan Verma");
        member.setPhone("+919876543210");
        when(userRepo.findByIdentifier("+919876543210")).thenReturn(Optional.of(member));

        AtomicReference<OtpVerification> activeOtp = new AtomicReference<>();
        when(otpRepo.save(any(OtpVerification.class))).thenAnswer(inv -> {
            OtpVerification o = inv.getArgument(0);
            activeOtp.set(o);
            return o;
        });

        AuthApiController controller = new AuthApiController(
                userRepo, otpRepo, encoder, mock(JwtTokenProvider.class), mock(TokenBlacklistService.class),
                emailService, whatsAppService
        );

        ResponseEntity<Map<String, Object>> loginOtpResp = controller.sendOtp(new SendOtpDto("9876543210", "LOGIN"));
        assertEquals(HttpStatus.OK, loginOtpResp.getStatusCode());
        assertEquals("WHATSAPP", loginOtpResp.getBody().get("channel"));
        assertFalse(loginOtpResp.getBody().containsKey("otp"));
        verify(whatsAppService).sendOtpWhatsApp("+919876543210", "Rohan Verma", activeOtp.get().getOtpCode(), "LOGIN", 5);
        verifyNoInteractions(emailService);

        ResponseEntity<Map<String, Object>> forgotOtpResp = controller.forgotPassword(new ForgotPasswordDto("9876543210"));
        assertEquals(HttpStatus.OK, forgotOtpResp.getStatusCode());
        assertEquals("WHATSAPP", forgotOtpResp.getBody().get("channel"));
        verify(whatsAppService).sendOtpWhatsApp("+919876543210", "Rohan Verma", activeOtp.get().getOtpCode(), "PASSWORD_RESET", 5);

        doThrow(new IllegalStateException("WhatsApp OTP service is not configured"))
                .when(whatsAppService).sendOtpWhatsApp(anyString(), anyString(), anyString(), anyString(), anyInt());

        ResponseEntity<Map<String, Object>> errResp = controller.sendOtp(new SendOtpDto("9876543210", "LOGIN"));
        assertEquals(HttpStatus.SERVICE_UNAVAILABLE, errResp.getStatusCode());
        verify(otpRepo, times(1)).delete(any(OtpVerification.class));
    }

    @Test
    @DisplayName("WhatsAppNotificationServiceImpl validates phone & credentials before sending OTP")
    void whatsAppOtpValidatesPhoneAndMissingConfig() {
        WhatsAppNotificationServiceImpl svc = new WhatsAppNotificationServiceImpl(new ObjectMapper());
        ReflectionTestUtils.setField(svc, "defaultCountryCode", "91");
        ReflectionTestUtils.setField(svc, "whatsappEnabled", false);

        assertThrows(IllegalArgumentException.class,
                () -> svc.sendOtpWhatsApp("123", "Member", "123456", "LOGIN", 5));
        assertThrows(IllegalStateException.class,
                () -> svc.sendOtpWhatsApp("9876543210", "Member", "123456", "LOGIN", 5));
    }
}
