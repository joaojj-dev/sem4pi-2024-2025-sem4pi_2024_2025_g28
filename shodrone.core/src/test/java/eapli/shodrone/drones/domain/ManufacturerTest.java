package eapli.shodrone.drones.domain;

import eapli.shodrone.dronemanagement.domain.ProgrammingLanguage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ManufacturerTest {
    @Test
    void ensureValidProgrammingLanguageIsAccepted() {
        ProgrammingLanguage serialNumber = new ProgrammingLanguage("Shodrone");
        assertEquals("Shodrone", serialNumber.toString());
    }

    @Test
    void ensureInvalidProgrammingLanguageThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new ProgrammingLanguage(""));
        assertThrows(IllegalArgumentException.class, () -> new ProgrammingLanguage(null));
    }
}
