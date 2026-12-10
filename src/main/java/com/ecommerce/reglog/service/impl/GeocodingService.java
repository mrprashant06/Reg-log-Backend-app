package com.ecommerce.reglog.service.impl;

import com.ecommerce.reglog.exception.BadRequestException;
import com.ecommerce.reglog.exception.GeocodingUnavailableException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * OpenStreetMap Nominatim forward & reverse geocoding client adhering to Nominatim's
 * Usage Policy (custom User-Agent, short response caching, strict non-fabrication of fields).
 */
@Service
public class GeocodingService {

    private static final Logger logger = LoggerFactory.getLogger(GeocodingService.class);
    private static final Pattern INDIAN_PIN_PATTERN = Pattern.compile("\\b([1-9][0-9]{5})\\b");
    private static final long CACHE_TTL_MS = 15 * 60 * 1000L;
    private static final int MAX_CACHE_ENTRIES = 200;

    private record CacheEntry<T>(T value, long createdAtMs) {
        boolean isExpired() {
            return System.currentTimeMillis() - createdAtMs > CACHE_TTL_MS;
        }
    }

    private final ObjectMapper objectMapper;
    private final HttpClient httpClient;
    private final Map<String, CacheEntry<Map<String, Object>>> reverseCache = new ConcurrentHashMap<>();
    private final Map<String, CacheEntry<List<Map<String, Object>>>> searchCache = new ConcurrentHashMap<>();

    @Value("${app.geocoding.base-url:https://nominatim.openstreetmap.org}")
    private String baseUrl = "https://nominatim.openstreetmap.org";

    @Value("${app.geocoding.user-agent:VASTRA-Atelier-Ecommerce/1.0 (concierge@vastra-atelier.com)}")
    private String userAgent = "VASTRA-Atelier-Ecommerce/1.0 (concierge@vastra-atelier.com)";

    public GeocodingService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(6))
                .build();
    }

    public Map<String, Object> reverseGeocode(double lat, double lon) {
        if (!Double.isFinite(lat) || !Double.isFinite(lon) || lat < -90.0 || lat > 90.0 || lon < -180.0 || lon > 180.0) {
            throw new BadRequestException("Invalid latitude or longitude coordinates.");
        }

        String cacheKey = String.format(Locale.ENGLISH, "%.5f,%.5f", lat, lon);
        CacheEntry<Map<String, Object>> cached = reverseCache.get(cacheKey);
        if (cached != null && !cached.isExpired()) {
            return cached.value();
        }

        String cleanBase = trimTrailingSlash(baseUrl);
        String url = String.format(
                Locale.ENGLISH,
                "%s/reverse?format=jsonv2&addressdetails=1&zoom=18&lat=%.6f&lon=%.6f",
                cleanBase, lat, lon
        );

        String body = executeNominatimGet(url);
        try {
            JsonNode root = objectMapper.readTree(body);
            if (root.has("error")) {
                throw new GeocodingUnavailableException("No address could be found for these coordinates. Please enter address manually.");
            }
            Map<String, Object> mapped = parseNominatimPlace(root, lat, lon);
            cachePut(reverseCache, cacheKey, mapped);
            return mapped;
        } catch (GeocodingUnavailableException | BadRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            logger.warn("Failed to parse reverse geocode response: {}", ex.getMessage());
            throw new GeocodingUnavailableException("Unable to read location details right now. You can enter your address manually.", ex);
        }
    }

    public List<Map<String, Object>> searchPlaces(String rawQuery) {
        String query = rawQuery != null ? rawQuery.trim() : "";
        if (query.length() < 2) {
            throw new BadRequestException("Please enter at least 2 characters to search a location.");
        }
        if (query.length() > 160) {
            query = query.substring(0, 160);
        }

        String cacheKey = query.toLowerCase(Locale.ENGLISH);
        CacheEntry<List<Map<String, Object>>> cached = searchCache.get(cacheKey);
        if (cached != null && !cached.isExpired()) {
            return cached.value();
        }

        String cleanBase = trimTrailingSlash(baseUrl);
        String encoded = URLEncoder.encode(query, StandardCharsets.UTF_8);
        String url = String.format(
                Locale.ENGLISH,
                "%s/search?format=jsonv2&addressdetails=1&limit=6&q=%s",
                cleanBase, encoded
        );

        String body = executeNominatimGet(url);
        try {
            JsonNode root = objectMapper.readTree(body);
            List<Map<String, Object>> results = new ArrayList<>();
            if (root.isArray()) {
                for (JsonNode item : root) {
                    double itemLat = item.path("lat").asDouble(Double.NaN);
                    double itemLon = item.path("lon").asDouble(Double.NaN);
                    if (Double.isFinite(itemLat) && Double.isFinite(itemLon)) {
                        results.add(parseNominatimPlace(item, itemLat, itemLon));
                    }
                }
            }
            cachePut(searchCache, cacheKey, results);
            return results;
        } catch (GeocodingUnavailableException | BadRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            logger.warn("Failed to parse location search response: {}", ex.getMessage());
            throw new GeocodingUnavailableException("Location search service returned an unexpected response.", ex);
        }
    }

    private String executeNominatimGet(String url) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .timeout(Duration.ofSeconds(8))
                    .header("User-Agent", userAgent)
                    .header("Accept", "application/json")
                    .header("Accept-Language", "en")
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            int status = response.statusCode();
            if (status == 429) {
                throw new GeocodingUnavailableException("Map lookup service is temporarily busy. Please drag the marker or type your address manually.");
            }
            if (status < 200 || status >= 300 || response.body() == null || response.body().isBlank()) {
                throw new GeocodingUnavailableException("Map lookup provider is currently unavailable (HTTP " + status + ").");
            }
            return response.body();
        } catch (GeocodingUnavailableException ex) {
            throw ex;
        } catch (Exception ex) {
            logger.warn("Nominatim request failed for {}: {}", url, ex.getMessage());
            throw new GeocodingUnavailableException("Unable to reach OpenStreetMap location service. Please check your internet or enter the address manually.", ex);
        }
    }

    private Map<String, Object> parseNominatimPlace(JsonNode root, double fallbackLat, double fallbackLon) {
        JsonNode addr = root.path("address");

        double lat = root.path("lat").isNumber() || root.path("lat").isTextual()
                ? parseDoubleOr(root.path("lat").asText(), fallbackLat)
                : fallbackLat;
        double lon = root.path("lon").isNumber() || root.path("lon").isTextual()
                ? parseDoubleOr(root.path("lon").asText(), fallbackLon)
                : fallbackLon;

        String houseNumber = firstNonBlank(addr, "house_number");
        String buildingName = firstNonBlank(addr, "building", "office", "commercial", "residential");
        String road = firstNonBlank(addr, "road", "pedestrian", "footway", "path");
        String area = firstNonBlank(addr, "suburb", "neighbourhood", "quarter", "city_district", "locality", "village");
        String city = firstNonBlank(addr, "city", "town", "municipality", "village", "state_district", "county");
        if (city.endsWith(" District")) {
            city = city.substring(0, city.length() - " District".length()).trim();
        }
        String state = firstNonBlank(addr, "state", "region");
        String rawPostcode = firstNonBlank(addr, "postcode");
        String postalCode = normalizePostalCode(rawPostcode);
        String country = firstNonBlank(addr, "country");
        String displayName = root.path("display_name").asText("").trim();

        // Build clean Street/Area line solely from returned Nominatim values
        List<String> streetParts = new ArrayList<>();
        if (!road.isBlank()) streetParts.add(road);
        if (!area.isBlank() && !area.equalsIgnoreCase(city) && !streetParts.contains(area)) {
            streetParts.add(area);
        }
        String streetAddress = String.join(", ", streetParts);

        String landmark = firstNonBlank(addr, "amenity", "shop", "tourism", "leisure");
        if (landmark.equalsIgnoreCase(buildingName) || landmark.equalsIgnoreCase(road)) {
            landmark = "";
        }

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("latitude", round6(lat));
        result.put("longitude", round6(lon));
        result.put("displayName", displayName);
        result.put("houseNumber", houseNumber);
        result.put("buildingName", buildingName);
        result.put("streetAddress", streetAddress);
        result.put("area", area);
        result.put("landmark", landmark);
        result.put("city", city);
        result.put("state", state);
        result.put("postalCode", postalCode);
        result.put("country", country);
        result.put("source", "NOMINATIM_OSM");
        return result;
    }

    private String firstNonBlank(JsonNode node, String... keys) {
        if (node == null || node.isMissingNode() || node.isNull()) return "";
        for (String key : keys) {
            String val = node.path(key).asText("").trim();
            if (!val.isBlank()) return val;
        }
        return "";
    }

    private String normalizePostalCode(String raw) {
        if (raw == null || raw.isBlank()) return "";
        Matcher m = INDIAN_PIN_PATTERN.matcher(raw.replaceAll("\\s+", ""));
        if (m.find()) {
            return m.group(1);
        }
        return raw.trim();
    }

    private double parseDoubleOr(String raw, double fallback) {
        try {
            return Double.parseDouble(raw);
        } catch (Exception e) {
            return fallback;
        }
    }

    private double round6(double value) {
        return Math.round(value * 1_000_000.0) / 1_000_000.0;
    }

    private String trimTrailingSlash(String raw) {
        if (raw == null || raw.isBlank()) return "https://nominatim.openstreetmap.org";
        return raw.endsWith("/") ? raw.substring(0, raw.length() - 1) : raw;
    }

    private <V> void cachePut(Map<String, CacheEntry<V>> map, String key, V value) {
        if (map.size() >= MAX_CACHE_ENTRIES) {
            map.entrySet().removeIf(e -> e.getValue().isExpired());
            if (map.size() >= MAX_CACHE_ENTRIES) {
                map.clear();
            }
        }
        map.put(key, new CacheEntry<>(value, System.currentTimeMillis()));
    }
}
