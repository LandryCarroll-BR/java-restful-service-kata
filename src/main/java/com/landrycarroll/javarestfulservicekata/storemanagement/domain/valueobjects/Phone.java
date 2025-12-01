package com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects;

import com.fasterxml.jackson.annotation.JsonValue;

import java.util.regex.Pattern;

public record Phone(@JsonValue String value) {
    private static final String PHONE_REGEX = "^[0-9]{10}$";
    private static final Pattern PHONE_PATTERN = Pattern.compile(PHONE_REGEX);

    public static Phone parse(String value) {
        if (!PHONE_PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException("Invalid phone number");
        }

        return new Phone(value);
    }
}
