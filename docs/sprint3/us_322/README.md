# US318 - Templates for show proposals
=======================================

# 1. Requirements

US322 - As a Drone Tech, I want to list all maintenance types in the system.

# 2. Analysis

## 2.1 Excerpt from Domain Model

![Domain Model](svg/US322-DM.svg)

## 2.2 System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US322-SSD.svg)


# 3. Design

## 3.1 Sequence Diagram

![Sequence Diagram](svg/US322-SD.svg)

## 3.2 Tests
### Unit Tests
```java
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
```

### Acceptance Tests

![Acceptance Test](acctest1.png)

# 4. Patterns Adopted

|     Design Pattern     | Where It Was Applied                                       | Benefits                                                                   |
|:----------------------:|:-----------------------------------------------------------|:---------------------------------------------------------------------------|
|  **Factory Pattern**   | `JpaRepositoryFactory`                                     | Centralized creation of repositories; facilitates testing and substitution |
| **Repository Pattern** | `ProposalTemplateRepository`                               | Abstracts data access; promotes decoupling and reuse                       |
|  **Command (Action)**  | `ListMaintenanceTypeAction`                                | Encapsulates UI actions as reusable objects                                |
| **Information Expert** | `MaintenanceType`                                          | Responsible for data and logic related to the proposal template            |
|      **Service**       | `ListMaintenanceTypeService`                               | Centralises business logic, separating it from the Controller and the UI   |
|    **Low Coupling**    | Separation between UI, Controller, Domain, and Persistence | Facilitates maintenance, testing, and system evolution                     |
|   **High Cohesion**    | Each class has well-defined responsibilities               | Improves readability and maintainability                                   |
|    **Indirection**     | `JpaRepositoryFactory`, `PersistenceContext`               | Avoids direct coupling; facilitates replacement of implementations         |