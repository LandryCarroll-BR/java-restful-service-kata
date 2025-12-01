package com.landrycarroll.javarestfulservicekata.storemanagement.dtos;

import com.landrycarroll.javarestfulservicekata.storemanagement.domain.entities.Product;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.LongText;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.ShortText;

import java.util.Set;
import java.util.UUID;

public class ProductDto {

    public record Request(
            String name,
            String description,
            String brand,
            Set<UUID> categoryIds // now UUID collection instead of String/Long
    ) {}

    public static Product toDomain(Request request) {
        if (request == null) {
            throw new IllegalArgumentException("Product request cannot be null");
        }

        if (request.name == null || request.name.isBlank()) {
            throw new IllegalArgumentException("Product name is required");
        }

        if (request.brand == null || request.brand.isBlank()) {
            throw new IllegalArgumentException("Product brand is required");
        }

        Product product = new Product();

        product.setName(ShortText.parse(request.name()));
        product.setBrand(ShortText.parse(request.brand()));

        if (request.description != null && !request.description.isBlank()) {
            product.setDescription(new LongText(request.description));
        }

        if (request.categoryIds() != null && !request.categoryIds().isEmpty()) {
            product.setCategoryIds(request.categoryIds());
        }

        return product;
    }
}
