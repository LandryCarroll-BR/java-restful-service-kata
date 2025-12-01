package com.landrycarroll.javarestfulservicekata.storemanagement.dtos;

import com.landrycarroll.javarestfulservicekata.storemanagement.domain.entities.Address;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.entities.Order;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.entities.User;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.enumns.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class OrderDto {

    /** Raw request payload from API */
    public record Request(
            String userId,
            String shippingAddressId,
            String billingAddressId,
            String status,
            BigDecimal totalAmount
    ) {}

    /**
     * Converts the DTO request into a domain Order entity.
     * -> Handles UUID conversion
     * -> Validates values
     * -> Makes errors human-friendly
     */
    public static Order toDomain(Request request, User user, Address shipping, Address billing) {

        if (request == null) {
            throw new IllegalArgumentException("Order request cannot be null");
        }

        UUID userUuid = parseUUID(request.userId(), "userId");
        UUID shippingUuid = parseUUID(request.shippingAddressId(), "shippingAddressId");
        UUID billingUuid = parseUUID(request.billingAddressId(), "billingAddressId");

        OrderStatus orderStatus;
        try {
            orderStatus = OrderStatus.valueOf(request.status().toUpperCase());
        } catch (Exception ex) {
            throw new IllegalArgumentException("Invalid order status: " + request.status());
        }

        if (request.totalAmount() == null || request.totalAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Total amount must be greater than 0");
        }

        // Construct final domain object
        Order order = new Order();
        order.setUser(user);
        order.setShippingAddress(shipping);
        order.setBillingAddress(billing);
        order.setStatus(orderStatus);
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(request.totalAmount());

        return order;
    }


    /** Helper to produce nice readable errors instead of UUID stacktrace garbage */
    private static UUID parseUUID(String value, String fieldName) {
        try {
            return UUID.fromString(value);
        } catch (Exception e) {
            throw new IllegalArgumentException(fieldName + " must be a valid UUID (received: " + value + ")");
        }
    }
}
