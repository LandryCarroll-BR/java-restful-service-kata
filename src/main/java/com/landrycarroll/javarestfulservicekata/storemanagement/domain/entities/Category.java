package com.landrycarroll.javarestfulservicekata.storemanagement.domain.entities;

import com.landrycarroll.javarestfulservicekata.common.domain.entities.BaseEntity;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.converters.ShortTextConverter;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.converters.SlugConverter;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.ShortText;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.Slug;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;

@Entity
public class Category extends BaseEntity {

    @Convert(converter = ShortTextConverter.class)
    @Column(name = "name")
    private ShortText name;

    @Convert(converter = SlugConverter.class)
    @Column(name = "slug")
    private Slug slug;

    public void setName(ShortText name) {
        this.name = name;
    }

    public void setSlug(Slug slug) {
        this.slug = slug;
    }

    public ShortText getName() {
        return name;
    }

    public Slug getSlug() {
        return slug;
    }
}
