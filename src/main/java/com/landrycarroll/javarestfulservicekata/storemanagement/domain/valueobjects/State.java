package com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects;

import com.fasterxml.jackson.annotation.JsonValue;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.enumns.USState;

public record State(@JsonValue String value) {

    public State {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("State cannot be empty");
        }

        // Normalize and validate using enum
        value = USState.fromString(value).name();
    }

    public static State parse(String input) {
        return new State(input);
    }
}