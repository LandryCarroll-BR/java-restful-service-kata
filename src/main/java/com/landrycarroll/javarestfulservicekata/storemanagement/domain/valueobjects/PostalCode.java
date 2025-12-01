package com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects;

import com.fasterxml.jackson.annotation.JsonValue;

import java.util.regex.Pattern;

public record PostalCode(@JsonValue String value) {

    // Matches:
    //  - 12345
    //  - 12345-6789 (ZIP+4)
    private static final Pattern ZIP_CODE_PATTERN =
            Pattern.compile("^\\d{5}(?:-\\d{4})?$");

    public PostalCode {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Postal code cannot be empty");
        }

        String normalized = value.trim();

        if (!ZIP_CODE_PATTERN.matcher(normalized).matches()) {
            throw new IllegalArgumentException("Invalid postal code format: " + value);
        }

        // Assign normalized validated string to record field
        value = normalized;
    }

    public static PostalCode parse(String input) {
        return new PostalCode(input);
    }

    @Override
    public String toString() {
        return value;
    }
}
