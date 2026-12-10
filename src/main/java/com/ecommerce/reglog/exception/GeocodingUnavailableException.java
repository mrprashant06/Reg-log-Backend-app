package com.ecommerce.reglog.exception;

/**
 * Thrown when an external geocoding provider (e.g. Nominatim) is unreachable or rate-limited.
 */
public class GeocodingUnavailableException extends RuntimeException {
    public GeocodingUnavailableException(String message) {
        super(message);
    }

    public GeocodingUnavailableException(String message, Throwable cause) {
        super(message, cause);
    }
}
