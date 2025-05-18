package eapli.shodrone.drones.domain;

import eapli.shodrone.dronemanagement.domain.Manufacturer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ManufacturerTest {
    @Test
    void ensureValidManufacturerTestIsAccepted() {
        Manufacturer serialNumber = new Manufacturer("Shodrone");
        assertEquals("Shodrone", serialNumber.toString());
    }

    @Test
    void ensureInvalidManufacturerTestThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Manufacturer(""));
        assertThrows(IllegalArgumentException.class, () -> new Manufacturer(null));
    }
}
