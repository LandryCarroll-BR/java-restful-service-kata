package com.landrycarroll.javarestfulservicekata.storemanagement.domain.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.landrycarroll.javarestfulservicekata.common.domain.entities.BaseEntity;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.converters.PostalCodeConverter;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.converters.ShortTextConverter;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.converters.StateConverter;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.PostalCode;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.ShortText;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.State;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "addresses")
public class Address extends BaseEntity {

    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Convert(converter = ShortTextConverter.class)
    @Column(nullable = false)
    private ShortText street;

    @Convert(converter = ShortTextConverter.class)
    @Column(nullable = false)
    private ShortText city;

    @Convert(converter = StateConverter.class)
    @Column(nullable = false, length = 2)
    private State state;

    @Convert(converter = PostalCodeConverter.class)
    @Column(name= "postal_code", nullable = false)
    private PostalCode postalCode;

    public static Address create(ShortText street, ShortText city, State state, PostalCode postalCode, User user) {
        Address address = new Address();
        address.street = street;
        address.city = city;
        address.state = state;
        address.postalCode = postalCode;
        address.user = user;
        return address;
    }


    public void setUser(User user) {
        this.user = user;
    }

    public UUID getUserId() {
        return user != null ? user.getId() : null;
    }

    public User getUser() {
        return user;
    }

    public PostalCode getPostalCode() {
        return postalCode;
    }

    public ShortText getCity() {
        return city;
    }

    public ShortText getStreet() {
        return street;
    }

    public State getState() {
        return state;
    }
}

