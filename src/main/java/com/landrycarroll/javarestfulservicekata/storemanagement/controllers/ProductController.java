package com.landrycarroll.javarestfulservicekata.storemanagement.controllers;

import com.landrycarroll.javarestfulservicekata.storemanagement.assemblers.ProductModelAssembler;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.entities.Product;
import com.landrycarroll.javarestfulservicekata.storemanagement.dtos.ProductDto;
import com.landrycarroll.javarestfulservicekata.storemanagement.services.ProductService;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;
    private final ProductModelAssembler assembler;

    public ProductController(ProductService productService, ProductModelAssembler assembler) {
        this.productService = productService;
        this.assembler = assembler;
    }

    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<Product>>> getProducts() {
        return ResponseEntity.ok(
                assembler.toCollectionModel(productService.getProducts())
                        .add(linkTo(methodOn(ProductController.class).getProducts()).withSelfRel())
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProduct(@PathVariable UUID id) {
        Product product = productService.getProductById(id);

        if (product == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(assembler.toModel(product));
    }

    @PostMapping
    public ResponseEntity<EntityModel<Product>> createProduct(@RequestBody ProductDto.Request request) {
        Product saved = productService.createProduct(request);

        return ResponseEntity
                .created(linkTo(methodOn(ProductController.class).getProduct(saved.getId())).toUri())
                .body(assembler.toModel(saved));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable UUID id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}
