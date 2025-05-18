package eapli.shodrone.drones.domain;

import eapli.shodrone.dronemanagement.domain.*;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DroneTest {
    @Test
    public void ensureValidDroneIsCreated() {
        DroneModel droneModel = new DroneModel(
                new Manufacturer("Test Manufacturer"),
                new ModelName("Test Model Name"),
                new ProgrammingLanguage("Test Programming Language")
        );

        Drone drone = new Drone(
                new SerialNumber("A7BS1"),
                Status.ACTIVE,
                droneModel
        );

        assertEquals("A7BS1", drone.serialNumber().toString());
        assertEquals("ACTIVE", drone.status().toString());
        assertEquals(droneModel, drone.droneModel());
    }

    @Test
    public void ensureInvalidDroneThrowsException() {
        DroneModel droneModel = new DroneModel(
                new Manufacturer("Test Manufacturer"),
                new ModelName("Test Model Name"),
                new ProgrammingLanguage("Test Programming Language")
        );

        assertThrows(IllegalArgumentException.class, () -> new Drone(null, null, null));
        assertThrows(IllegalArgumentException.class, () -> new Drone(null, Status.ACTIVE, droneModel));
        assertThrows(IllegalArgumentException.class, () -> new Drone(new SerialNumber("A7BS1"), null, droneModel));
        assertThrows(IllegalArgumentException.class, () -> new Drone(new SerialNumber("A7BS1"), Status.ACTIVE, null));
    }
}
