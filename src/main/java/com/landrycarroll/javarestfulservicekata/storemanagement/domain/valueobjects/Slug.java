package com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects;

import com.fasterxml.jackson.annotation.JsonValue;

import java.util.regex.Pattern;

public record Slug(@JsonValue String value) {
    public static final String SLUG_REGEX = "^[a-z0-9]+(?:-[a-z0-9]+)*$";
    private static final Pattern SLUG_PATTERN = Pattern.compile(SLUG_REGEX);

    public static Slug parse(String value) {
        if (!SLUG_PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException("Invalid email format");
        }

        return new Slug(value);
    }
}