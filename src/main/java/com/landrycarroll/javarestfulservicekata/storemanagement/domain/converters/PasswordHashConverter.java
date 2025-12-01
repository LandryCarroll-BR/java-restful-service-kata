package com.landrycarroll.javarestfulservicekata.storemanagement.domain.converters;

import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.PasswordHash;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class PasswordHashConverter implements AttributeConverter<PasswordHash, String> {

    @Override
    public String convertToDatabaseColumn(PasswordHash passwordHash) {
        return passwordHash == null ? null : passwordHash.value();
    }

    @Override
    public PasswordHash convertToEntityAttribute(String storedValue) {
        return PasswordHash.parse(storedValue);
    }
}
