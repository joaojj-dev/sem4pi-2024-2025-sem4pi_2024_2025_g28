package eapli.shodrone.drones.domain;

import eapli.shodrone.dronemanagement.domain.DroneModel;
import eapli.shodrone.dronemanagement.domain.Manufacturer;
import eapli.shodrone.dronemanagement.domain.ModelName;
import eapli.shodrone.dronemanagement.domain.ProgrammingLanguage;
import org.junit.Test;
import org.junit.jupiter.api.function.Executable;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DroneModelTest {

    @Test
    public void ensureValidDroneModelIsCreated() {
        DroneModel droneModel = new DroneModel(
                new Manufacturer("Test Manufacturer"),
                new ModelName("Test Model Name"),
                new ProgrammingLanguage("Test Programming Language")
        );


        assertEquals("Test Manufacturer", droneModel.Manufacturer().toString());
        assertEquals("Test Model Name", droneModel.ModelName().toString());
        assertEquals("Test Programming Language", droneModel.ProgrammingLanguage().toString());
    }

    @Test
    public void ensureInvalidDroneModelThrowsException() {

        assertThrows(IllegalArgumentException.class, () -> new DroneModel(null, null, null));
        assertThrows(IllegalArgumentException.class, () -> new DroneModel(null, new ModelName("Test Model Name"), new ProgrammingLanguage("Test Programming Language")));
        assertThrows(IllegalArgumentException.class, () -> new DroneModel(new Manufacturer("Test Manufacturer"), null, new ProgrammingLanguage("Test Programming Language")));
        assertThrows(IllegalArgumentException.class, () -> new DroneModel(new Manufacturer("Test Manufacturer"), new ModelName("Test Model Name"), null));
    }

}
