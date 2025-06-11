# US311 - Add drones to a proposal
=======================================

# 1. Requirements

US311 - As a CRM Collaborator, I want to configure the list of drone models (number of drones and model) for a show proposal.

- The drones in the proposal must be compatible with the drones in Shodrone's inventory.
- The number of drones of a specific model in a proposal cannot exceed the total number of active drones of that model in the inventory.
- It is not necessary to verify whether these drones are being used in another show on the same date.

### 1.1 Specifications and client feedback

> **Question:** The drones in the proposal must be compatible with the drones existing in Shodrone's inventory. The number of drones of a specific model in a proposal cannot exceed the total number of active drones of that model in the inventory. It is not necessary to ensure exclusivity of drones by show date at this stage.<br>

# 2. Analysis

## 2.1 Domain Model Excerpt

![Domain Model](svg/US311-DM.svg)

## 2.2 System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US311-SSD.svg)

# 3. Design

## 3.1 Sequence Diagram

![Sequence Diagram](svg/US311-SD.svg)

## 3.2 Tests

```java
@Test
public void testDroneQuantityValidation() {
    // Mock do modelo de drone
    DroneModel model = new DroneModel();
    List<Drone> availableDrones = new ArrayList<>();

    // Adiciona drones disponíveis
    for (int i = 0; i < 10; i++) {
        availableDrones.add(new Drone(new SerialNumber("SN" + i), Status.ACTIVE, model));
    }

    // Mock do número de drones permitido no ShowRequest
    ShowRequest showRequest = showRequestTemplate();
    int inventoryLimit = showRequest.numberDrones().numberDrones();

    // Testa quantidade inválida (maior que disponível)
    int invalidQuantity = availableDrones.size() + 1;
    assertTrue(invalidQuantity > availableDrones.size() || invalidQuantity > inventoryLimit);

    // Testa quantidade válida
    int validQuantity = Math.min(availableDrones.size(), inventoryLimit);
    assertFalse(validQuantity <= 0 || validQuantity > availableDrones.size() || validQuantity > inventoryLimit);
}

@Test
public void testRegisterShowProposalExceedingDroneLimitThrowsException() {
    LocalDate date = LocalDate.now().plusDays(1);
    LocalTime time = LocalTime.of(14, 30);
    ShowRequest showRequest = showRequestTemplate();
    List<Drone> drones = validDroneList();
    List<Drone> extraDrones = new ArrayList<>();

    // Adiciona drones suficientes para exceder o limite
    for (int i = 0; i < showRequest.numberDrones().numberDrones() + 1; i++) {
        extraDrones.add(new Drone(new SerialNumber("SN_EXTRA" + i), Status.ACTIVE, new DroneModel()));
    }
    drones.addAll(extraDrones);

    String collaboratorName = "Test Collaborator";

    assertThrows(IllegalArgumentException.class, () ->
        new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, drones, collaboratorName)
    );
}