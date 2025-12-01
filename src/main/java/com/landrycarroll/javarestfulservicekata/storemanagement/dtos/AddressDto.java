package com.landrycarroll.javarestfulservicekata.storemanagement.dtos;

public class AddressDto {

    public record Request(
            String street,
            String city,
            String state,
            String postalCode
    ) {}
}
