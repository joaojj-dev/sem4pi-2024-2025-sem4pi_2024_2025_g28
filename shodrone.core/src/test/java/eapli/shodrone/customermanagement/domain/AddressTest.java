package eapli.shodrone.customermanagement.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AddressTest {

    @Test
    void ensureValidAddressIsCreated() {
        Address address = new Address("Street", "1234-567");
        assertEquals("Street", address.street());
        assertEquals("1234-567", address.zipCode());
    }

    @Test
    void ensureInvalidAddressThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Address("", "1234-567"));
        assertThrows(IllegalArgumentException.class, () -> new Address("Street", ""));
    }
}