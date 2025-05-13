package eapli.shodrone.customermanagement.domain;

import eapli.framework.general.domain.model.Designation;

public class CustomerBuilder {

    private Designation name;
    private VatNumber vatNumber;
    private Address address;
    private CustomerStatus status;
    private PhoneNumber phoneNumber;

    public CustomerBuilder withName(final Designation name) {
        this.name = name;
        return this;
    }

    public CustomerBuilder withAddress(final Address address) {
        this.address = address;
        return this;
    }

    public CustomerBuilder withVatNumber(final VatNumber vatNumber) {
        this.vatNumber = vatNumber;
        return this;
    }

    public CustomerBuilder withPhoneNumber(final PhoneNumber phoneNumber) {
        this.phoneNumber = phoneNumber;
        return this;
    }

    public CustomerBuilder withStatus(final CustomerStatus status) {
        this.status = status;
        return this;
    }

    public Customer build() {
        return new Customer(this.name, this.vatNumber, this.address, this.status, this.phoneNumber);
    }

}