# US246 - Edit figure category

\=======================================

# 1. Requirements

US246 Edit figure category - As a Show Designer, I want to edit an existente figure category in the figure category catalogue.

### 1.1 Specifications and feedback from client

> **Question:** "Quando um drone é adicionado ao inventário podemos assumir sempre um estado como, por exemplo, o estado ativo, ou também pode ser de outro estado ao adicionar?"

> **Answer:** Fará sentido adicionar um drone desactivado ao sistema? Acho que seria perder tempo. Adicionar um drone em manutenção ao sistema seria um problema muito complexo, pois teria que incluir também o processo de manutenção. Esqueça...

# 2. Analysis

## 2.1 Excerpt from Domain Model

![Domain Model](svg/US241-DM.svg)

# 3. Design

## 3.1. Rationale

## 3.1.1 System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US241-SSD.svg)

## 3.2. Tests


```java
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
```

