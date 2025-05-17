package eapli.shodrone.customermanagement.domain;

import jakarta.persistence.*;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.general.domain.model.Designation;
import eapli.framework.validations.Preconditions;

import java.io.Serializable;

@Entity
public class Customer implements AggregateRoot<VatNumber>, Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    private VatNumber vatNumber;

    @Version
    private Long version;

    @Column
    private Designation name;

    @Column
    private Address address;

    @Column
    private CustomerStatus status;

    @Column
    private PhoneNumber phoneNumber;

    public Customer(final Designation name, final VatNumber vatNumber, final Address address, final CustomerStatus status, final PhoneNumber phoneNumber) {
        Preconditions.noneNull(name, vatNumber, address, status, phoneNumber, "All fields should be filled");
        this.name = name;
        this.vatNumber = vatNumber;
        this.address = address;
        this.status = status;
        this.phoneNumber = phoneNumber;
    }

    // Constructor created for testing purposes
    public Customer(final String name, final String email) {
        Preconditions.noneNull(name, email, "Name and email must not be null");
        this.name = Designation.valueOf(name);
        this.vatNumber = new VatNumber("000000000"); // Valor padrão ou ajuste conforme necessário
        this.address = new Address("Default Street", "0000-000"); // Valor padrão ou ajuste conforme necessário
        this.status = CustomerStatus.valueOf("ACTIVE"); // Status padrão
        this.phoneNumber = new PhoneNumber("913223309"); // Valor padrão ou ajuste conforme necessário
    }

    protected Customer() {}

    public Designation name() {
        return name;
    }

    public VatNumber vatNumber() {
        return vatNumber;
    }

    public Address address() {
        return address;
    }

    public CustomerStatus status() {
        return status;
    }

    public PhoneNumber phoneNumber() {
        return phoneNumber;
    }

    @Override
    public boolean equals(final Object o) {
        return DomainEntities.areEqual(this, o);
    }

    @Override
    public int hashCode() {
        return DomainEntities.hashCode(this);
    }

    @Override
    public boolean sameAs(Object other) {
        return DomainEntities.areEqual(this, other);
    }

    public VatNumber identity() {
        return this.vatNumber;
    }

    public String toString() {
        return "Customer:" +
                "\n  Name: '" + name + '\'' +
                "\n  VAT Number: '" + vatNumber + '\'' +
                "\n  Address: '" + address + '\'' +
                "\n  Status: '" + status + '\'' +
                "\n  Phone Number: '" + phoneNumber + '\'';
    }

}
