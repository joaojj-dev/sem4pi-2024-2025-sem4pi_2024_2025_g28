package eapli.shodrone.customermanagement.domain;

import eapli.framework.general.domain.model.Designation;
import eapli.framework.general.domain.model.EmailAddress;
import eapli.framework.infrastructure.authz.domain.model.Name;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RepresentativeTest {

    @Test
    void ensureValidRepresentativeIsCreated() {
        Customer customer = new Customer(
                Designation.valueOf("John Doe"),
                new VatNumber("123456789"),
                new Address("Street", "1234-567"),
                BaseCustomerStatus.CREATED,
                new PhoneNumber("912345678")
        );
        Name name = Name.valueOf("John", "Doe");
        EmailAddress email = EmailAddress.valueOf("email@example.com");
        PhoneNumber phoneNumber = new PhoneNumber("912345678");
        Designation position = Designation.valueOf("Manager");

        Representative representative = new Representative(customer, name, email, phoneNumber, position);

        assertEquals(customer, representative.customer());
        assertEquals(name, representative.name());
        assertEquals(email, representative.email());
        assertEquals(phoneNumber, representative.phoneNumber());
        assertEquals(position, representative.position());
    }

    @Test
    void ensureInvalidRepresentativeThrowsException() {
        Customer customer = new Customer(
                Designation.valueOf("John Doe"),
                new VatNumber("123456789"),
                new Address("Street", "1234-567"),
                BaseCustomerStatus.CREATED,
                new PhoneNumber("912345678")
        );
        Name name = Name.valueOf("John", "Doe");
        EmailAddress email = EmailAddress.valueOf("email@example.com");
        PhoneNumber phoneNumber = new PhoneNumber("912345678");
        Designation position = Designation.valueOf("Manager");

        assertThrows(IllegalArgumentException.class, () -> new Representative(null, name, email, phoneNumber, position));
        assertThrows(IllegalArgumentException.class, () -> new Representative(customer, null, email, phoneNumber, position));
        assertThrows(IllegalArgumentException.class, () -> new Representative(customer, name, null, phoneNumber, position));
        assertThrows(IllegalArgumentException.class, () -> new Representative(customer, name, email, null, position));
        assertThrows(IllegalArgumentException.class, () -> new Representative(customer, name, email, phoneNumber, null));
    }
}