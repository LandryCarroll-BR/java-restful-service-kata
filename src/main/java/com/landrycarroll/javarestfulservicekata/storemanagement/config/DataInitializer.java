package com.landrycarroll.javarestfulservicekata.storemanagement.config;

import com.landrycarroll.javarestfulservicekata.storemanagement.domain.entities.Category;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.entities.Product;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.*;
import com.landrycarroll.javarestfulservicekata.storemanagement.repositories.CategoryRepository;
import com.landrycarroll.javarestfulservicekata.storemanagement.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.util.Set;

@Configuration
public class DataInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public DataInitializer(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void run(String... args) {

        if (categoryRepository.count() > 0 || productRepository.count() > 0) {
            System.out.println("➡ Seed data skipped (database not empty).");
            return;
        }

        System.out.println("➡ Seeding initial product + category data...");

        // Create Categories
        Category electronics = new Category();
        electronics.setName(ShortText.parse("Electronics"));
        electronics.setSlug(new Slug("electronics"));

        Category books = new Category();
        books.setName(ShortText.parse("Books"));
        books.setSlug(new Slug("books"));

        Category clothing = new Category();
        clothing.setName(ShortText.parse("Clothing"));
        clothing.setSlug(new Slug("clothing"));

        categoryRepository.saveAll(Set.of(electronics, books, clothing));

        // Create Products
        Product laptop = new Product();
        laptop.setName(ShortText.parse("Laptop Pro 15"));
        laptop.setBrand(ShortText.parse("TechPro"));
        laptop.setDescription(new LongText("High performance laptop with 16GB RAM and 512GB SSD."));
        laptop.setCategoryIds(Set.of(electronics.getId()));

        Product hoodie = new Product();
        hoodie.setName(ShortText.parse("Premium Hoodie"));
        hoodie.setBrand(ShortText.parse("CozyWear"));
        hoodie.setDescription(new LongText("Soft cotton hoodie available in multiple sizes."));
        hoodie.setCategoryIds(Set.of(clothing.getId()));

        Product fantasyBook = new Product();
        fantasyBook.setName(ShortText.parse("The Last Kingdom"));
        fantasyBook.setBrand(ShortText.parse("EpicPress"));
        fantasyBook.setDescription(new LongText("A fantasy novel full of dragons, battles, and lore."));
        fantasyBook.setCategoryIds(Set.of(books.getId()));

        productRepository.saveAll(Set.of(laptop, hoodie, fantasyBook));

        System.out.println("✔ Seed data loaded.");
    }
}
