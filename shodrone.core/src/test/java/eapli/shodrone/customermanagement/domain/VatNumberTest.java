package eapli.shodrone.customermanagement.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VatNumberTest {

    @Test
    void ensureValidVatNumberIsAccepted() {
        VatNumber vatNumber = new VatNumber("123456789");
        assertEquals("123456789", vatNumber.toString());
    }

    @Test
    void ensureInvalidVatNumberThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new VatNumber("invalid"));
        assertThrows(IllegalArgumentException.class, () -> new VatNumber(""));
        assertThrows(IllegalArgumentException.class, () -> new VatNumber(null));
    }
}