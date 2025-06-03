package eapli.shodrone.drones.domain;

import eapli.shodrone.dronemanagement.domain.Drone;
import eapli.shodrone.dronemanagement.domain.MaintenanceLog;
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
        assertEquals(true, maintenanceType.isEditable());
        MaintenanceLog log = new MaintenanceLog();
        maintenanceType.addLog(log);
        assertEquals(false, maintenanceType.isEditable());
    }

    @Test
    public void TestLogs() {
        MaintenanceType maintenanceType = new MaintenanceType();
        assertEquals(0, maintenanceType.numLogs());
        MaintenanceLog log1 = new MaintenanceLog(null, "log1");
        maintenanceType.addLog(log1);
        assertEquals(1, maintenanceType.numLogs());
        assertEquals("log1", maintenanceType.latestLog().logDescription());
        MaintenanceLog log2 = new MaintenanceLog(null, "log2");
        maintenanceType.addLog(log2);
        assertEquals(2, maintenanceType.numLogs());
        assertEquals("log2", maintenanceType.latestLog().logDescription());
        MaintenanceLog log3 = new MaintenanceLog(null, "log3");
        maintenanceType.addLog(log3);
        assertEquals(3, maintenanceType.numLogs());
        assertEquals("log3", maintenanceType.latestLog().logDescription());
    }

    @Test
    public void TestTypeDescription() {
        assertThrows(IllegalArgumentException.class, () -> new MaintenanceType(null));
        assertThrows(IllegalArgumentException.class, () -> new MaintenanceType(""));
    }
}
