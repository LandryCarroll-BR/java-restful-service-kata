package com.landrycarroll.javarestfulservicekata.storemanagement.services;

import com.landrycarroll.javarestfulservicekata.storemanagement.domain.entities.Address;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.entities.User;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.PostalCode;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.ShortText;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.State;
import com.landrycarroll.javarestfulservicekata.storemanagement.dtos.AddressDto;
import com.landrycarroll.javarestfulservicekata.storemanagement.dtos.UserDto;
import com.landrycarroll.javarestfulservicekata.storemanagement.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public User getUserById(UUID id) {
        return userRepository.findById(id).orElse(null);
    }

    public User createUser(UserDto.Request request) {
        User user = UserDto.toDomain(request);
        return userRepository.save(user);
    }

    public User addAddress(UUID userId, AddressDto.Request request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        var address = Address.create(
                ShortText.parse(request.street()),
                ShortText.parse(request.city()),
                State.parse(request.state()),
                PostalCode.parse(request.postalCode()),
                user
        );

        address.setUser(user);
        user.addAddress(address);

        return userRepository.save(user);
    }

    public Address getAddressForUser(UUID userId, UUID addressId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("User not found: " + userId));

        return user.getAddresses().stream()
                .filter(address -> address.getId().equals(addressId))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException(
                        "Address not found for user: " + addressId
                ));
    }

}

