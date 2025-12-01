package com.landrycarroll.javarestfulservicekata.storemanagement.dtos;

import com.landrycarroll.javarestfulservicekata.storemanagement.domain.entities.User;

import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.*;

public class UserDto {

    public record Request(
            String email,
            String password,
            String firstName,
            String lastName,
            String phone
    ) {}

    public static User toDomain(Request request) {

        if (request == null) {
            throw new IllegalArgumentException("Request cannot be null");
        }

        if (request.password == null) {
            throw new IllegalArgumentException("Password must be hashed before creating domain object");
        }

        return  User.create(
                Email.parse(request.email()),
                PasswordHash.parse(request.password()),
                ShortText.parse(request.firstName()),
                ShortText.parse(request.lastName()),
                (request.phone() != null && !request.phone().isBlank())
                        ? new Phone(request.phone())
                        : null
        );
    }
}
