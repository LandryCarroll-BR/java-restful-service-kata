package com.landrycarroll.javarestfulservicekata.storemanagement.domain.converters;

import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.ShortText;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class ShortTextConverter implements AttributeConverter<ShortText, String> {

    @Override
    public String convertToDatabaseColumn(ShortText attribute) {
        return attribute.value();
    }

    @Override
    public ShortText convertToEntityAttribute(String dbData) {
        return ShortText.parse(dbData);
    }
}
