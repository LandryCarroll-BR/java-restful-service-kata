package com.landrycarroll.javarestfulservicekata.storemanagement.services;

import com.landrycarroll.javarestfulservicekata.storemanagement.domain.entities.Address;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.entities.Order;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.entities.User;
import com.landrycarroll.javarestfulservicekata.storemanagement.dtos.AddressDto;
import com.landrycarroll.javarestfulservicekata.storemanagement.dtos.OrderDto;
import com.landrycarroll.javarestfulservicekata.storemanagement.repositories.AddressRepository;
import com.landrycarroll.javarestfulservicekata.storemanagement.repositories.OrderRepository;
import com.landrycarroll.javarestfulservicekata.storemanagement.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final AddressRepository addressRepository;

    public OrderService(OrderRepository orderRepository,
                        UserRepository userRepository,
                        AddressRepository addressRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.addressRepository = addressRepository;
    }

    public List<Order> getOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(UUID id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));
    }

    public Order createOrder(OrderDto.Request request) {

        // Convert string UUIDs into actual objects used by the domain
        UUID userId = UUID.fromString(request.userId());
        UUID shippingId = UUID.fromString(request.shippingAddressId());
        UUID billingId = UUID.fromString(request.billingAddressId());

        // Load referenced objects and validate existence
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + request.userId()));

        Address shipping = addressRepository.findById(shippingId)
                .orElseThrow(() -> new IllegalArgumentException("Shipping address not found: " + request.shippingAddressId()));

        Address billing = addressRepository.findById(billingId)
                .orElseThrow(() -> new IllegalArgumentException("Billing address not found: " + request.billingAddressId()));

        // Build domain object using DTO mapping logic
        Order order = OrderDto.toDomain(request, user, shipping, billing);

        // Persist and return
        return orderRepository.save(order);
    }

    public Address setBillingAddress(UUID orderId, UUID addressId) {
        Order order = getOrderById(orderId);
        Address address = addressRepository.findById(addressId)
                .orElseThrow(() -> new IllegalArgumentException("Address not found"));

        // Ensure address belongs to the same user as the order
        if (!address.getUser().getId().equals(order.getUser().getId())) {
            throw new IllegalArgumentException("Address does not belong to this user");
        }

        order.setBillingAddress(address);
        orderRepository.save(order);

        return address;
    }

    public Address setShippingAddress(UUID orderId, UUID addressId) {
        Order order = getOrderById(orderId);
        Address address = addressRepository.findById(addressId)
                .orElseThrow(() -> new IllegalArgumentException("Address not found"));

        // Validate ownership
        if (!address.getUser().getId().equals(order.getUser().getId())) {
            throw new IllegalArgumentException("Address does not belong to this user");
        }

        order.setShippingAddress(address);
        orderRepository.save(order);

        return address;
    }

}
