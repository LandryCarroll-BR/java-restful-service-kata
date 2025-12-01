package com.landrycarroll.javarestfulservicekata.storemanagement.domain.converters;

import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.PostalCode;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class PostalCodeConverter implements AttributeConverter<PostalCode, String> {

    @Override
    public String convertToDatabaseColumn(PostalCode postalCode) {
        return postalCode.value();
    }

    @Override
    public PostalCode convertToEntityAttribute(String postalCode) {
        return PostalCode.parse(postalCode);
    }
}
