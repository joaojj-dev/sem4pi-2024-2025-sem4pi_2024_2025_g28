# US312 - Add figures to a proposal


\=======================================

# 1. Requirements

US312 Add figures to a proposal - As a CRM Collaborator, I want to add one of the available figures to a show proposal.


# 2. Analysis

## 2.1 Excerpt from Domain Model

![Domain Model](svg/US312-DM.svg)

## 2.2 System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US312-SSD.svg)

# 3. Design

## 3.1 Sequence Diagram (SSD)

![Sequence Diagram](svg/US312-SD.svg)

## 3.2. Tests


```java

public class ShowProposalTest {

    private Customer customerTemplate() {
        return new Customer(
                Designation.valueOf("customer n1"),
                new VatNumber("123456789"),
                new Address("Test Street", "4000-000"),
                CustomerStatus.valueOf("CREATED"),
                new PhoneNumber("962345678")
        );
    }

    private ShowRequest showRequestTemplate() {
        Customer customer = customerTemplate();
        Description description = new Description("Test TDD");
        NumberDrones numberDrones = new NumberDrones(100);
        Duration duration = new Duration(1, 0);
        Place place = new Place("Test Place");
        Time time = new Time(14, 0);
        ShowRequestStatus status = ShowRequestStatus.PENDING;

        return new ShowRequest(customer, description, numberDrones, duration, place, time, status);
    }

    private List<Drone> validDroneList() {
        DroneModel model = new DroneModel();
        List<Drone> drones = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            drones.add(new Drone(new SerialNumber("SN" + i), Status.ACTIVE, model));
        }
        return drones;
    }

    private List<Drone> extraDroneList() {
        DroneModel model = new DroneModel();
        List<Drone> drones = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            drones.add(new Drone(new SerialNumber("SN_EXTRA" + i), Status.ACTIVE, model));
        }
        return drones;
    }

    @Test
    public void testValidShowProposal() {
        LocalDate date = LocalDate.now().plusDays(1);
        LocalTime time = LocalTime.of(14, 30);
        ShowRequest showRequest = showRequestTemplate();
        List<Drone> drones = validDroneList();
        String collaboratorName = "Test Collaborator";

        ShowProposal proposal = new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, drones, collaboratorName);

        assertEquals(date, proposal.date());
        assertEquals(time, proposal.time());
        assertEquals(ShowProposalStatus.PENDING, proposal.status());
        assertEquals(showRequest, proposal.showRequest());
        assertEquals(drones, proposal.drones());
        assertEquals(collaboratorName, proposal.collaboratorName());
    }

    @Test
    public void testInvalidShowProposal() {
        LocalDate date = LocalDate.of(2025, 5, 23);
        LocalTime time = LocalTime.of(14, 30);
        ShowRequest showRequest = showRequestTemplate();
        List<Drone> drones = validDroneList();
        String collaboratorName = "Test Collaborator";

        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(null, time, ShowProposalStatus.PENDING, showRequest, drones, collaboratorName));
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, null, ShowProposalStatus.PENDING, showRequest, drones, collaboratorName));
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, time, null, showRequest, drones, collaboratorName));
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, time, ShowProposalStatus.PENDING, null, drones, collaboratorName));
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, null, collaboratorName));
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, drones, ""));
    }

    @Test
    public void testEquality() {
        LocalDate date = LocalDate.now().plusDays(1);
        LocalTime time = LocalTime.of(14, 30);
        ShowRequest showRequest = showRequestTemplate();
        List<Drone> drones = validDroneList();
        String collaboratorName = "Test Collaborator";

        ShowProposal proposal1 = new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, drones, collaboratorName);
        ShowProposal proposal2 = new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, drones, collaboratorName);

        assertEquals(proposal1, proposal2);
    }

    @Test
    public void testInequality() {
        LocalDate date1 = LocalDate.now().plusDays(1);
        LocalDate date2 = LocalDate.now().plusDays(2);
        LocalTime time = LocalTime.of(14, 30);
        ShowRequest showRequest1 = showRequestTemplate();
        ShowRequest showRequest2 = new ShowRequest(
                customerTemplate(),
                new Description("Test TDD 2"),
                new NumberDrones(50),
                new Duration(2, 0),
                new Place("Test Place 2"),
                new Time(15, 0),
                ShowRequestStatus.PENDING
        );
        List<Drone> drones1 = validDroneList();
        List<Drone> drones2 = extraDroneList();
        String collaboratorName1 = "Collaborator 1";
        String collaboratorName2 = "Collaborator 2";

        ShowProposal proposal1 = new ShowProposal(date1, time, ShowProposalStatus.ACCEPTED, showRequest1, drones1, collaboratorName1);
        ShowProposal proposal2 = new ShowProposal(date2, time, ShowProposalStatus.REJECTED, showRequest2, drones2, collaboratorName2);

        assertNotEquals(proposal1, proposal2);
    }


    @Test
    public void testAddZeroOrNegativeDronesThrowsException() {
        LocalDate date = LocalDate.now().plusDays(1);
        LocalTime time = LocalTime.of(14, 30);
        ShowRequest showRequest = showRequestTemplate();
        List<Drone> drones = new ArrayList<>();
        String collaboratorName = "Test Collaborator";

        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, drones, collaboratorName));
    }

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


}


```
### Acceptance Criteria Tests

![Validation](Validation1.png)
![Validation1](Validation2.png)

# 4. Patterns Adopted

|        Design Pattern        | Where It Was Applied                                       | Benefits                                                                   |
|:----------------------------:|:-----------------------------------------------------------|:---------------------------------------------------------------------------|
|     **Factory Pattern**      | `JpaRepositoryFactory`                                     | Centralized creation of repositories; facilitates testing and substitution |
|    **Repository Pattern**    | `ShowProposalRepository`, `FigureRepository`               | Abstracts data access; promotes decoupling and reuse                       |
|     **Command (Action)**     | `AddFigureToShowProposalAction`                            | Encapsulates UI actions as reusable objects                                |
|    **Information Expert**    | `ShowProposal`                                             | Responsible for data and logic related to the proposal                     |
|         **Creator**          | `AddFigureToShowProposalController`                        | Controls creation of the `ShowProposal` object                             |
|        **Controller**        | `AddFigureToShowProposalController`                        | Coordinates the flow of the use case                                       |
|       **Low Coupling**       | Separation between UI, Controller, Domain, and Persistence | Facilitates maintenance, testing, and system evolution                     |
|      **High Cohesion**       | Each class has well-defined responsibilities               | Improves readability and maintainability                                   |
|       **Indirection**        | `JpaRepositoryFactory`, `PersistenceContext`               | Avoids direct coupling; facilitates replacement of implementations         |
| **Service Layer**      | `AddFigureToShowProposalService`                           | Centralizes application logic and business rules                    |
