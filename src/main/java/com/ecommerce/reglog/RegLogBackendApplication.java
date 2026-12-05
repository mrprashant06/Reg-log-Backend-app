package com.ecommerce.reglog;

import com.ecommerce.reglog.entity.User;
import com.ecommerce.reglog.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.util.StringUtils;

@SpringBootApplication
@EnableScheduling
public class RegLogBackendApplication {

    private static final Logger logger = LoggerFactory.getLogger(RegLogBackendApplication.class);

    @Value("${app.admin.default-password:}")
    private String adminDefaultPassword;

    public static void main(String[] args) {
        SpringApplication.run(RegLogBackendApplication.class, args);
        logger.info("""
                ====================================================================
                E-Commerce Authentication & Database Management Backend Initialized!
                API Documentation (Swagger UI): http://localhost:8080/swagger-ui.html
                OpenAPI JSON Spec:             http://localhost:8080/v3/api-docs
                ====================================================================
                """);
    }

    /**
     * Bootstraps default administrator accounts when ADMIN_DEFAULT_PASSWORD is configured.
     */
    @Bean
    public CommandLineRunner bootstrapData(UserRepository userRepository,
                                           PasswordEncoder passwordEncoder) {
        return args -> {
            if (!StringUtils.hasText(adminDefaultPassword)) {
                return;
            }
            String[] adminEmails = {"admin@ecommerce.com", "admin@aura.com", "admin@vastra.com"};
            for (String email : adminEmails) {
                User adminUser = userRepository.findByEmailIgnoreCase(email).orElse(null);
                if (adminUser == null) {
                    adminUser = new User();
                    adminUser.setFullName("Store Administrator");
                    adminUser.setEmail(email);
                    String phone = email.contains("vastra") ? "+919876543211" : (email.contains("aura") ? "+919876543210" : "+1234567890");
                    adminUser.setPhone(phone);
                    adminUser.setAuthPreference("PASSWORD");
                    adminUser.setIsEmailVerified(true);
                    adminUser.setIsPhoneVerified(true);
                }
                adminUser.setPasswordHash(passwordEncoder.encode(adminDefaultPassword));
                adminUser.setRole("ROLE_ADMIN");
                adminUser.setStatus("ACTIVE");

                userRepository.save(adminUser);
                logger.info("Default Admin account ready in MySQL: {} [ROLE_ADMIN]", email);
            }
        };
    }
}
