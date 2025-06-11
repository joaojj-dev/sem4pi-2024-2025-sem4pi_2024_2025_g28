package eapli.shodrone.drones.domain;

import eapli.shodrone.dronemanagement.domain.MaintenanceRecord;
import eapli.shodrone.dronemanagement.domain.MaintenanceType;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MaintenanceTypeTest {
    @Test
    public void MaintenanceTypeCreateTest() {
        MaintenanceType maintenancetype = new MaintenanceType();
        assertNotNull(maintenancetype);
        assertEquals("No Description", maintenancetype.Description());
    }

    @Test
    public void TestEditability() {
        MaintenanceType maintenanceType = new MaintenanceType();
        assertTrue(maintenanceType.isEditable());
        maintenanceType.Edited();
        assertFalse(maintenanceType.isEditable());
    }

    @Test
    public void TestTypeDescription() {
        assertThrows(IllegalArgumentException.class, () -> new MaintenanceType(null));
        assertThrows(IllegalArgumentException.class, () -> new MaintenanceType(""));
    }
}
