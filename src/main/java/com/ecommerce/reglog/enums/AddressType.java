package com.ecommerce.reglog.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

import java.util.Locale;

public enum AddressType {
    HOME,
    WORK,
    OFFICE,
    OTHER,
    SHIPPING,
    BILLING;

    /**
     * Parses incoming address type strings case-insensitively and preserves backward
     * compatibility between WORK and OFFICE labels.
     */
    @JsonCreator
    public static AddressType fromValue(String raw) {
        if (raw == null || raw.isBlank()) {
            return HOME;
        }
        String normalized = raw.trim().toUpperCase(Locale.ENGLISH);
        if ("WORK / OFFICE".equals(normalized)) {
            return WORK;
        }
        return AddressType.valueOf(normalized);
    }
}
