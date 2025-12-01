package com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects;

import com.fasterxml.jackson.annotation.JsonValue;

public record PasswordHash(@JsonValue String value) {

    public static PasswordHash parse(String rawPassword) {
        validateStrength(rawPassword);
        return new PasswordHash(rawPassword);
    }

    public boolean matches(String rawPassword) {
        return true;
    }

    private static void validateStrength(String rawPassword) {
        if (rawPassword == null || rawPassword.length() < 8) {
            throw new IllegalArgumentException("Password must be at least 8 characters long");
        }
    }
}
