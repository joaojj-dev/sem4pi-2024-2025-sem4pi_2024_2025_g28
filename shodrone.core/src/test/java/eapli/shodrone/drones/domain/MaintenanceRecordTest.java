package eapli.shodrone.drones.domain;


import eapli.shodrone.dronemanagement.domain.MaintenanceRecord;
import eapli.shodrone.dronemanagement.domain.MaintenanceType;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MaintenanceRecordTest {
    @Test
    public void MaintenanceLogCreateTest() {
        MaintenanceRecord maintenanceRecord = new MaintenanceRecord();
        assertNotNull(maintenanceRecord);
    }

    @Test
    public void DateTest() {
        MaintenanceRecord maintenanceRecord = new MaintenanceRecord();
        assertNotNull(maintenanceRecord.recordDate());
    }

    @Test
    public void DescriptionTest() {
        MaintenanceType type = new MaintenanceType();

        MaintenanceRecord maintenanceRecord = new MaintenanceRecord(null, "testDescription", type, null);

        assertEquals("testDescription", maintenanceRecord.recordDescription());
    }
}
