package com.landrycarroll.javarestfulservicekata.storemanagement.controllers;

import com.landrycarroll.javarestfulservicekata.storemanagement.assemblers.AddressModelAssembler;
import com.landrycarroll.javarestfulservicekata.storemanagement.assemblers.UserModelAssembler;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.entities.Address;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.entities.User;
import com.landrycarroll.javarestfulservicekata.storemanagement.dtos.AddressDto;
import com.landrycarroll.javarestfulservicekata.storemanagement.dtos.UserDto;
import com.landrycarroll.javarestfulservicekata.storemanagement.services.UserService;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final UserModelAssembler assembler;
    private final AddressModelAssembler addressModelAssembler;

    public UserController(UserService userService) {
        this.userService = userService;
        this.assembler = new UserModelAssembler();
        this.addressModelAssembler = new AddressModelAssembler();
    }

    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<User>>> getUsers() {
        return ResponseEntity.ok(
                assembler.toCollectionModel(userService.getUsers())
                        .add(linkTo(methodOn(UserController.class).getUsers()).withSelfRel())
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUser(@PathVariable UUID id) {
        return ResponseEntity.ok(assembler.toModel(userService.getUserById(id)));
    }

    @PostMapping
    public ResponseEntity<EntityModel<User>> createUser(@RequestBody UserDto.Request request) {
        User saved = userService.createUser(request);

        return ResponseEntity
                .created(linkTo(methodOn(UserController.class).getUser(saved.getId())).toUri())
                .body(assembler.toModel(saved));
    }

    @PostMapping("/{userId}/addresses")
    public ResponseEntity<?> addAddress(
            @PathVariable UUID userId,
            @RequestBody AddressDto.Request request
    ) {
        User updatedUser = userService.addAddress(userId, request);

        // Get the most recently added address (the one returned from service)
        Address newAddress = updatedUser.getAddresses()
                .stream()
                .reduce((first, second) -> second) // pick last added (simple approach)
                .orElseThrow(() -> new IllegalStateException("Address failed to persist"));

        return ResponseEntity
                .created(linkTo(methodOn(UserController.class).getAddress(userId, newAddress.getId())).toUri())
                .body(addressModelAssembler.toModel(newAddress));
    }

    @GetMapping("/{userId}/addresses/{addressId}")
    public ResponseEntity<?> getAddress(
            @PathVariable UUID userId,
            @PathVariable UUID addressId
    ) {
        Address address = userService.getAddressForUser(userId, addressId);
        return ResponseEntity.ok(addressModelAssembler.toModel(address));
    }
}
