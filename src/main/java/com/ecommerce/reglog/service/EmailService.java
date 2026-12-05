package com.ecommerce.reglog.service;

public interface EmailService {

    void sendPasswordResetEmail(String toEmail, String resetToken);

    void sendWelcomeEmail(String toEmail, String firstName);

    void sendOtpEmail(String toEmail, String recipientName, String otpCode, String purpose, int expiryMinutes);
}
