package com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects;

import java.util.regex.Pattern;

import com.fasterxml.jackson.annotation.JsonValue;

public record Email(@JsonValue String value) {
    private static final String EMAIL_REGEX = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

    public static Email parse(String value) {
        if (!EMAIL_PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException("Invalid email format");
        }
        return new Email(value);
    }
}
