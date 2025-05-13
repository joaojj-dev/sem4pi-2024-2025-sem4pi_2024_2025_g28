package eapli.shodrone.customermanagement.domain;

import jakarta.persistence.*;

@Entity
public class Customer {
    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private String email;

    @Embedded
    private PhoneNumber phoneNumber;

    @OneToOne(cascade = CascadeType.ALL)
    private Representative representative;

    @Embedded
    private VatNumber vatNumber;

    @Embedded
    private Position position;

    @Embedded
    private Address address;

    @Enumerated(EnumType.STRING)
    private CustomerStatus status;

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(PhoneNumber phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setRepresentative(Representative representative) {
        this.representative = representative;
    }

    public void setVatNumber(VatNumber vatNumber) {
        this.vatNumber = vatNumber;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public void setStatus(CustomerStatus status) {
        this.status = status;
    }
}