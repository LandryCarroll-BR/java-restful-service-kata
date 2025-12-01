package com.landrycarroll.javarestfulservicekata.storemanagement.assemblers;

import com.landrycarroll.javarestfulservicekata.storemanagement.controllers.OrderController;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.entities.Order;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class OrderModelAssembler implements RepresentationModelAssembler<Order, EntityModel<Order>> {

    @Override
    public EntityModel<Order> toModel(Order order) {
        return EntityModel.of(order,
                linkTo(methodOn(OrderController.class).getOrder(order.getId())).withSelfRel(),
                linkTo(methodOn(OrderController.class).getOrders()).withRel("orders")
        );
    }
}
