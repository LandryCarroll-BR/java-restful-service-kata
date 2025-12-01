package com.landrycarroll.javarestfulservicekata.storemanagement.controllers;

import com.landrycarroll.javarestfulservicekata.storemanagement.assemblers.OrderModelAssembler;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.entities.Order;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.enumns.OrderStatus;
import com.landrycarroll.javarestfulservicekata.storemanagement.dtos.OrderDto;
import com.landrycarroll.javarestfulservicekata.storemanagement.services.OrderService;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;
    private final OrderModelAssembler assembler;

    public OrderController(OrderService orderService, OrderModelAssembler assembler) {
        this.orderService = orderService;
        this.assembler = assembler;
    }

    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<Order>>> getOrders() {
        return ResponseEntity.ok(
                assembler.toCollectionModel(orderService.getOrders())
                        .add(linkTo(methodOn(OrderController.class).getOrders()).withSelfRel())
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOrder(@PathVariable UUID id) {
        return ResponseEntity.ok(assembler.toModel(orderService.getOrderById(id)));
    }

    @PostMapping
    public ResponseEntity<EntityModel<Order>> createOrder(@RequestBody OrderDto.Request request) {
        Order saved = orderService.createOrder(request);

        return ResponseEntity
                .created(linkTo(methodOn(OrderController.class).getOrder(saved.getId())).toUri())
                .body(assembler.toModel(saved));
    }

}
