package com.landrycarroll.javarestfulservicekata.storemanagement.domain.converters;

import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.LongText;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class LongTextConverter implements AttributeConverter<LongText, String> {

    @Override
    public String convertToDatabaseColumn(LongText attribute) {
        return attribute.value();
    }

    @Override
    public LongText convertToEntityAttribute(String dbData) {
        return LongText.parse(dbData);
    }
}
