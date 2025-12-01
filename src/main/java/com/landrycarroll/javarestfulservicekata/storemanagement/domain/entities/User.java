package com.landrycarroll.javarestfulservicekata.storemanagement.domain.entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.landrycarroll.javarestfulservicekata.common.domain.entities.BaseEntity;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.converters.EmailConverter;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.converters.PasswordHashConverter;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.converters.PhoneConverter;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.converters.ShortTextConverter;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.Email;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.PasswordHash;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.Phone;
import com.landrycarroll.javarestfulservicekata.storemanagement.domain.valueobjects.ShortText;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
public class User extends BaseEntity {

    @Convert(converter = EmailConverter.class)
    @Column(name = "email", unique = true, nullable = false)
    private Email email;

    @Convert(converter = PasswordHashConverter.class)
    @Column(name = "password_hash", nullable = false)
    private PasswordHash passwordHash;

    @Convert(converter = ShortTextConverter.class)
    @Column(name = "first_name", nullable = false)
    private ShortText firstName;

    @Convert(converter = ShortTextConverter.class)
    @Column(name = "last_name", nullable = false)
    private ShortText lastName;

    @Convert(converter = PhoneConverter.class)
    @Column(name ="phone")
    private Phone phone;

    @JsonManagedReference
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "user_id")
    private Set<Address> addresses = new HashSet<>();

    public static User create(Email email, PasswordHash passwordHash, ShortText firstName, ShortText lastName, Phone phone) {
        User user = new User();
        user.email = email;
        user.passwordHash = passwordHash;
        user.firstName = firstName;
        user.lastName = lastName;
        user.phone = phone;
        return user;
    }

    public void addAddress(Address address) {
        addresses.add(address);
    }

    public void removeAddress(Address address) {
        addresses.remove(address);
    }

    public Email getEmail() {
        return email;
    }

    public ShortText getFirstName() {
        return firstName;
    }

    public ShortText getLastName() {
        return lastName;
    }

    public Phone getPhone() {
        return phone;
    }

    public Set<Address> getAddresses() {
        return addresses;
    }
}
