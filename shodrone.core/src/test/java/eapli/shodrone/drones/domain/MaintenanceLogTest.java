package eapli.shodrone.drones.domain;


import eapli.shodrone.dronemanagement.domain.MaintenanceLog;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MaintenanceLogTest {
    @Test
    public void MaintenanceLogCreateTest() {
        MaintenanceLog maintenanceLog = new MaintenanceLog();
        assertNotNull(maintenanceLog);
    }

    @Test
    public void DateTest() {
        MaintenanceLog maintenanceLog = new MaintenanceLog();
        assertNotNull(maintenanceLog.logDate());
    }

    @Test
    public void DescriptionTest() {
        MaintenanceLog maintenanceLog = new MaintenanceLog(null, "testDescription");

        assertEquals("testDescription", maintenanceLog.logDescription());
    }
}
