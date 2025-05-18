package eapli.shodrone.drones.domain;

import eapli.shodrone.customermanagement.domain.VatNumber;
import eapli.shodrone.dronemanagement.domain.SerialNumber;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SerialNumberTest {

    @Test
    void ensureValidVatNumberIsAccepted() {
        SerialNumber serialNumber = new SerialNumber("CFA13AP20");
        assertEquals("CFA13AP20", serialNumber.toString());
    }

    @Test
    void ensureInvalidVatNumberThrowsException() {
        // empty String
        assertThrows(IllegalArgumentException.class, () -> new SerialNumber(""));
        // using spaces is illegal
        assertThrows(IllegalArgumentException.class, () -> new SerialNumber("A1G5 A0R2"));
        // lowercase Letters are illegal
        assertThrows(IllegalArgumentException.class, () -> new SerialNumber("a1g5a0r2"));
        assertThrows(IllegalArgumentException.class, () -> new SerialNumber(null));
    }
}
