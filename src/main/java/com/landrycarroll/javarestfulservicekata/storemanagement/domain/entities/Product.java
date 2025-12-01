package com.landrycarroll.javarestfulservicekata.storemanagement.domain.entities;

import com.landrycarroll.javarestfulservicekata.common.domain.entities.BaseEntity;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.converters.LongTextConverter;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.converters.ShortTextConverter;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.LongText;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.ShortText;
import jakarta.persistence.*;

import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "products")
public class Product extends BaseEntity {

    @Convert(converter = ShortTextConverter.class)
    @Column(name = "name")
    private ShortText name;

    @Convert(converter = LongTextConverter.class)
    @Column(name = "description")
    private LongText description;

    @Convert(converter = ShortTextConverter.class)
    @Column(name = "brand")
    private ShortText brand;

    @ElementCollection
    @CollectionTable(name = "product_category", joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "category_id")
    private Set<UUID> categoryIds;

    public void setName(ShortText name) {
        this.name = name;
    }

    public void setDescription(LongText description) {
        this.description = description;
    }

    public void setBrand(ShortText brand) {
        this.brand = brand;
    }

    public void setCategoryIds(Set<UUID> categoryIds) {
        this.categoryIds = categoryIds;
    }

    public ShortText getName() {
        return name;
    }

    public LongText getDescription() {
        return description;
    }

    public Set<UUID> getCategoryIds() {
        return categoryIds;
    }
}
