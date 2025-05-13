package eapli.shodrone.customermanagement.domain;

import eapli.framework.general.domain.model.Designation;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CustomerTest {

    @Test
    void ensureValidCustomerIsCreated() {
        PhoneNumber phoneNumber = new PhoneNumber("912345678");
        VatNumber vatNumber = new VatNumber("123456789");
        Address address = new Address("Street", "1234-567");
        Designation name = Designation.valueOf("John Doe");

        Customer customer = new Customer(name, vatNumber, address, BaseCustomerStatus.CREATED, phoneNumber);

        assertEquals(name, customer.name());
        assertEquals(vatNumber, customer.vatNumber());
        assertEquals(address, customer.address());
        assertEquals(BaseCustomerStatus.CREATED, customer.status());
        assertEquals(phoneNumber, customer.phoneNumber());
    }

    @Test
    void ensureInvalidCustomerThrowsException() {
        PhoneNumber phoneNumber = new PhoneNumber("912345678");
        VatNumber vatNumber = new VatNumber("123456789");
        Address address = new Address("Street", "1234-567");
        Designation name = Designation.valueOf("John Doe");

        assertThrows(IllegalArgumentException.class, () -> new Customer(null, vatNumber, address, BaseCustomerStatus.CREATED, phoneNumber));
        assertThrows(IllegalArgumentException.class, () -> new Customer(name, null, address, BaseCustomerStatus.CREATED, phoneNumber));
    }
}