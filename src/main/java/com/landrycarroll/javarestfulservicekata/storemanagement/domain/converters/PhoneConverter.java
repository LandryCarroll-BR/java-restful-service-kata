package com.landrycarroll.javarestfulservicekata.storemanagement.domain.converters;

import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.Phone;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = false)
public class PhoneConverter implements AttributeConverter<Phone, String> {

    @Override
    public String convertToDatabaseColumn(Phone attribute) {
        return attribute == null ? null : attribute.value();
    }

    @Override
    public Phone convertToEntityAttribute(String dbData) {
        return dbData == null ? null : Phone.parse(dbData);
    }
}
