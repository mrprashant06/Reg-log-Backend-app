package com.ecommerce.reglog.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Optional HTTPS email relay (Resend or Brevo on port 443) for cloud free-tier hosts
 * such as Render Free where outbound SMTP ports (25/465/587) are blocked.
 */
@Component
public class HttpsEmailRelay {

    private static final Logger logger = LoggerFactory.getLogger(HttpsEmailRelay.class);

    private final ObjectMapper objectMapper;
    private final HttpClient httpClient;

    @Value("${notification.email.provider:smtp}")
    private String provider;

    @Value("${notification.email.api-key:}")
    private String apiKey;

    public HttpsEmailRelay(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
    }

    public boolean isActive() {
        String normalized = normalizeProvider();
        return ("resend".equals(normalized) || "brevo".equals(normalized))
                && apiKey != null && !apiKey.isBlank();
    }

    public String getProviderName() {
        return normalizeProvider();
    }

    public RelayResult send(String fromEmail, String fromName, String toEmail, String subject, String plainText, String htmlBody) {
        String normalized = normalizeProvider();
        if (!isActive()) {
            return new RelayResult(false, null, "HTTPS email provider is not configured (set EMAIL_PROVIDER and EMAIL_API_KEY).", false);
        }

        try {
            String endpoint;
            HttpRequest.Builder reqBuilder = HttpRequest.newBuilder().timeout(Duration.ofSeconds(15));
            Map<String, Object> payload = new LinkedHashMap<>();

            String safeFromEmail = (fromEmail != null && !fromEmail.isBlank()) ? fromEmail.trim() : "onboarding@resend.dev";
            String safeFromName = (fromName != null && !fromName.isBlank()) ? fromName.trim() : "VASTRA Atelier";

            if ("brevo".equals(normalized)) {
                endpoint = "https://api.brevo.com/v3/smtp/email";
                reqBuilder.header("api-key", apiKey.trim());
                payload.put("sender", Map.of("name", safeFromName, "email", safeFromEmail));
                payload.put("to", List.of(Map.of("email", toEmail.trim())));
                payload.put("subject", subject);
                payload.put("htmlContent", htmlBody);
                payload.put("textContent", plainText);
            } else {
                endpoint = "https://api.resend.com/emails";
                reqBuilder.header("Authorization", "Bearer " + apiKey.trim());
                payload.put("from", safeFromName + " <" + safeFromEmail + ">");
                payload.put("to", List.of(toEmail.trim()));
                payload.put("subject", subject);
                payload.put("html", htmlBody);
                payload.put("text", plainText);
            }

            reqBuilder.uri(URI.create(endpoint))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(objectMapper.writeValueAsString(payload)));

            HttpResponse<String> resp = httpClient.send(reqBuilder.build(), HttpResponse.BodyHandlers.ofString());
            int status = resp.statusCode();
            JsonNode json = objectMapper.readTree(resp.body() != null ? resp.body() : "{}");

            if (status >= 200 && status < 300) {
                String msgId = json.hasNonNull("id") ? json.get("id").asText()
                        : (json.hasNonNull("messageId") ? json.get("messageId").asText() : normalized + "-accepted");
                logger.info("Sent email via {} HTTPS relay to {} (id: {})", normalized, toEmail, msgId);
                return new RelayResult(true, msgId, null, false);
            }

            String err = json.path("message").asText("");
            if (err.isBlank()) {
                err = normalized + " HTTP " + status + ": " + resp.body();
            }
            logger.error("HTTPS email relay ({}) failed for {}: {}", normalized, toEmail, err);
            return new RelayResult(false, null, err, status >= 500 || status == 429);
        } catch (Exception ex) {
            String err = ex.getMessage() != null ? ex.getMessage() : ex.getClass().getSimpleName();
            logger.error("HTTPS email relay exception for {}: {}", toEmail, err);
            return new RelayResult(false, null, err, true);
        }
    }

    private String normalizeProvider() {
        return provider != null ? provider.trim().toLowerCase(Locale.ENGLISH) : "smtp";
    }

    public record RelayResult(boolean success, String messageId, String errorMessage, boolean retryable) {}
}
