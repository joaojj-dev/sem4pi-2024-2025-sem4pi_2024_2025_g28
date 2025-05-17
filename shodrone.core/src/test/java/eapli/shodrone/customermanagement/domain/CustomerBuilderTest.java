package eapli.shodrone.customermanagement.domain;

import eapli.framework.general.domain.model.Designation;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerBuilderTest {

    @Test
    void testBuildCustomerWithAllFields() {
        Designation name = Designation.valueOf("John Doe");
        VatNumber vatNumber = new VatNumber("123456789");
        Address address = new Address("123 Main Streeet", "1234-123");
        CustomerStatus status = CustomerStatus.valueOf("ACTIVE");
        PhoneNumber phoneNumber = new PhoneNumber("919191919");

        CustomerBuilder builder = new CustomerBuilder();

        Customer customer = builder
                .withName(name)
                .withVatNumber(vatNumber)
                .withAddress(address)
                .withStatus(status)
                .withPhoneNumber(phoneNumber)
                .build();

        assertNotNull(customer);
        assertEquals(name, customer.name());
        assertEquals(vatNumber, customer.vatNumber());
        assertEquals(address, customer.address());
        assertEquals(status, customer.status());
        assertEquals(phoneNumber, customer.phoneNumber());
    }

    @Test
    void testBuildCustomerWithMissingFields() {
        Designation name = Designation.valueOf("John Doe");
        VatNumber vatNumber = new VatNumber("123456789");

        CustomerBuilder builder = new CustomerBuilder();

        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                builder.withName(name)
                        .withVatNumber(vatNumber)
                        .build()
        );

        assertEquals("At least one of the required method parameters is null", exception.getMessage());
    }
}