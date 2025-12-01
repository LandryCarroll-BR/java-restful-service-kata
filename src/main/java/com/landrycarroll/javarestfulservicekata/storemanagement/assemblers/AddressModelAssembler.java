package com.landrycarroll.javarestfulservicekata.storemanagement.assemblers;

import com.landrycarroll.javarestfulservicekata.storemanagement.controllers.UserController;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.entities.Address;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class AddressModelAssembler implements RepresentationModelAssembler<Address, EntityModel<Address>> {

    @Override
    public EntityModel<Address> toModel(Address address) {
        return EntityModel.of(
                address,
                linkTo(methodOn(UserController.class).getUser(address.getUserId())).withRel("user") // only if address stores FK
        );
    }
}
