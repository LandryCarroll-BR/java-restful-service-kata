package com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects;

import com.fasterxml.jackson.annotation.JsonValue;

public record ShortText(@JsonValue String value) {
    private static final int MAXIMUM_LENGTH = 50;

    public static ShortText parse(String value) {
        if (value.length() > MAXIMUM_LENGTH) {
            throw new IllegalArgumentException("Text is too long");
        }

        return new ShortText(value);
    }
}
