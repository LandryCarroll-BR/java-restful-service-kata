package com.landrycarroll.javarestfulservicekata.storemanagement.domain.converters;

import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.State;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class StateConverter implements AttributeConverter<State, String> {

    @Override
    public String convertToDatabaseColumn(State state) {
        return state.value();
    }

    @Override
    public State convertToEntityAttribute(String s) {
        return State.parse(s);
    }
}
