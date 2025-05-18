package eapli.shodrone.drones.domain;

import eapli.shodrone.dronemanagement.domain.ModelName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ModelNameTest {
    @Test
    void ensureValidModelNameIsAccepted() {
        ModelName serialNumber = new ModelName("Drone Pro Max 17");
        assertEquals("Drone Pro Max 17", serialNumber.toString());
    }

    @Test
    void ensureInvalidModelNameThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new ModelName(""));
        assertThrows(IllegalArgumentException.class, () -> new ModelName(null));
    }
}
