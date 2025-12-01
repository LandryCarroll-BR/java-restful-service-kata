package com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects;

import com.fasterxml.jackson.annotation.JsonValue;

public record LongText(@JsonValue String value) {
    private static final int MAXIMUM_LENGTH = 200;

    public static LongText parse( String value) {
        if (value.length() > MAXIMUM_LENGTH) {
            throw new IllegalArgumentException("Text is too long");
        }

        return new LongText(value);
    }
}
