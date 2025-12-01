package com.landrycarroll.javarestfulservicekata.storemanagement.services;

import com.landrycarroll.javarestfulservicekata.storemanagement.domain.entities.Product;
import com.landrycarroll.javarestfulservicekata.storemanagement.dtos.ProductDto;
import com.landrycarroll.javarestfulservicekata.storemanagement.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(UUID id) {
        return productRepository.findById(id).orElse(null);
    }

    public Product createProduct(ProductDto.Request request) {
        Product product = ProductDto.toDomain(request);
        return productRepository.save(product);
    }

    public void deleteProduct(UUID id) {
        productRepository.deleteById(id);
    }
}
