package com.landrycarroll.javarestfulservicekata.storemanagement.domain.converters;

import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.Slug;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class SlugConverter implements AttributeConverter<Slug, String> {

    @Override
    public String convertToDatabaseColumn(Slug attribute) {
        return attribute.value();
    }

    @Override
    public Slug convertToEntityAttribute(String dbData) {
        return Slug.parse(dbData);
    }
}
