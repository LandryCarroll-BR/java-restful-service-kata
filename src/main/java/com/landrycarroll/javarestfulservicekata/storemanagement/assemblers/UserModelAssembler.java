package com.landrycarroll.javarestfulservicekata.storemanagement.assemblers;

import com.landrycarroll.javarestfulservicekata.storemanagement.controllers.UserController;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.entities.User;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import java.util.UUID;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class UserModelAssembler implements RepresentationModelAssembler<User, EntityModel<User>> {

    @Override
    public EntityModel<User> toModel(User user) {

        UUID userId = user.getId();

        return EntityModel.of(
                user,
                linkTo(methodOn(UserController.class).getUser(userId)).withSelfRel(),
                linkTo(methodOn(UserController.class).getUsers()).withRel("users")
        );
    }
}
