package com.ecommerce.reglog.service.impl;

import com.ecommerce.reglog.exception.BadRequestException;
import com.ecommerce.reglog.exception.ResourceNotFoundException;
import com.ecommerce.reglog.util.ValidationUtils;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Resolves 6-digit Indian PIN codes to City/District and State via the official India Post
 * directory with resilient offline fallback for major postal regions.
 */
@Service
public class PincodeLookupService {

    private static final Logger logger = LoggerFactory.getLogger(PincodeLookupService.class);
    private static final String INDIA_POST_PINCODE_URL = "https://api.postalpincode.in/pincode/";

    private record LocationFallback(String city, String state) {}

    private static final Map<String, LocationFallback> PREFIX_FALLBACKS = Map.ofEntries(
            Map.entry("110", new LocationFallback("New Delhi", "Delhi")),
            Map.entry("122", new LocationFallback("Gurugram", "Haryana")),
            Map.entry("160", new LocationFallback("Chandigarh", "Chandigarh")),
            Map.entry("201", new LocationFallback("Noida", "Uttar Pradesh")),
            Map.entry("226", new LocationFallback("Lucknow", "Uttar Pradesh")),
            Map.entry("302", new LocationFallback("Jaipur", "Rajasthan")),
            Map.entry("380", new LocationFallback("Ahmedabad", "Gujarat")),
            Map.entry("400", new LocationFallback("Mumbai", "Maharashtra")),
            Map.entry("411", new LocationFallback("Pune", "Maharashtra")),
            Map.entry("452", new LocationFallback("Indore", "Madhya Pradesh")),
            Map.entry("462", new LocationFallback("Bhopal", "Madhya Pradesh")),
            Map.entry("500", new LocationFallback("Hyderabad", "Telangana")),
            Map.entry("560", new LocationFallback("Bengaluru", "Karnataka")),
            Map.entry("600", new LocationFallback("Chennai", "Tamil Nadu")),
            Map.entry("682", new LocationFallback("Kochi", "Kerala")),
            Map.entry("700", new LocationFallback("Kolkata", "West Bengal")),
            Map.entry("751", new LocationFallback("Bhubaneswar", "Odisha")),
            Map.entry("800", new LocationFallback("Patna", "Bihar"))
    );

    private final ObjectMapper objectMapper;
    private final HttpClient httpClient;
    private String apiBaseUrl = INDIA_POST_PINCODE_URL;

    public PincodeLookupService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(4))
                .build();
    }

    public Map<String, Object> lookupPincode(String rawPincode) {
        String pincode = rawPincode != null ? rawPincode.trim() : "";
        if (!ValidationUtils.isValidIndianPincode(pincode)) {
            throw new BadRequestException("Pincode must be a valid 6-digit Indian postal code");
        }

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(apiBaseUrl + pincode))
                    .timeout(Duration.ofSeconds(4))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() >= 200 && response.statusCode() < 300 && response.body() != null) {
                JsonNode root = objectMapper.readTree(response.body());
                if (root.isArray() && !root.isEmpty()) {
                    JsonNode entry = root.get(0);
                    String status = entry.path("Status").asText("");
                    JsonNode offices = entry.path("PostOffice");

                    if ("Success".equalsIgnoreCase(status) && offices.isArray() && !offices.isEmpty()) {
                        JsonNode first = offices.get(0);
                        String state = first.path("State").asText("").trim();
                        String district = first.path("District").asText("").trim();
                        String block = first.path("Block").asText("").trim();
                        String division = first.path("Division").asText("").trim();
                        String area = first.path("Name").asText("").trim();
                        String city = resolveCleanCity(district, block, division, area);

                        Map<String, Object> result = new LinkedHashMap<>();
                        result.put("pincode", pincode);
                        result.put("city", city);
                        result.put("state", state);
                        result.put("district", district);
                        result.put("area", area);
                        result.put("source", "INDIAPOST");
                        return result;
                    }

                    if ("Error".equalsIgnoreCase(status) || "404".equalsIgnoreCase(status)) {
                        throw new ResourceNotFoundException("No location found for pincode " + pincode);
                    }
                }
            }
        } catch (ResourceNotFoundException | BadRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            logger.warn("India Post lookup unavailable for pincode {}: {}", pincode, ex.getMessage());
        }

        LocationFallback fallback = PREFIX_FALLBACKS.get(pincode.substring(0, 3));
        if (fallback != null) {
            Map<String, Object> result = new LinkedHashMap<>();
            result.put("pincode", pincode);
            result.put("city", fallback.city());
            result.put("state", fallback.state());
            result.put("district", fallback.city());
            result.put("area", "");
            result.put("source", "OFFLINE_CACHE");
            return result;
        }

        throw new ResourceNotFoundException("Unable to detect location for pincode " + pincode + ". Please verify the 6-digit code.");
    }

    static String resolveCleanCity(String district, String block, String division, String area) {
        String candidate = !district.isBlank() ? district : (!block.isBlank() && !"NA".equalsIgnoreCase(block) ? block : (!division.isBlank() ? division : area));
        if (candidate == null) return "";
        String trimmed = candidate.trim();
        String lower = trimmed.toLowerCase();
        if (lower.contains("delhi")) return "New Delhi";
        if (lower.startsWith("bengaluru") || lower.contains("bangalore")) return "Bengaluru";
        if (lower.startsWith("mumbai")) return "Mumbai";
        if (trimmed.endsWith(" Urban") || trimmed.endsWith(" Rural") || trimmed.endsWith(" Suburban")) {
            return trimmed.replaceAll("(?i)\\s+(Urban|Rural|Suburban)$", "").trim();
        }
        return trimmed;
    }
}
