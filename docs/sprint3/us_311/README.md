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
    List<Drone> drones = new ArrayList<>();
    String collaboratorName = "Test Collaborator";

    assertThrows(IllegalArgumentException.class, () -> new ShowProposal(null, time, ShowProposalStatus.PENDING, showRequest, drones, collaboratorName));
    assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, null, ShowProposalStatus.PENDING, showRequest, drones, collaboratorName));
    assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, time, null, showRequest, drones, collaboratorName));
    assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, time, ShowProposalStatus.PENDING, null, drones, collaboratorName));
    assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, null, collaboratorName));
    assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, drones, null));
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
    List<Drone> drones2 = anotherValidDroneList();
    String collaboratorName1 = "Collaborator 1";
    String collaboratorName2 = "Collaborator 2";

    ShowProposal proposal1 = new ShowProposal(date1, time, ShowProposalStatus.ACCEPTED, showRequest1, drones1, collaboratorName1);
    ShowProposal proposal2 = new ShowProposal(date2, time, ShowProposalStatus.REJECTED, showRequest2, drones2, collaboratorName2);

    assertNotEquals(proposal1, proposal2);
}

@Test
public void testValidFutureDate() {
    LocalDate futureDate = LocalDate.now().plusDays(1);
    LocalTime time = LocalTime.of(14, 30);
    ShowRequest showRequest = showRequestTemplate();
    List<Drone> drones = validDroneList();
    String collaboratorName = "Test Collaborator";

    ShowProposal proposal = new ShowProposal(futureDate, time, ShowProposalStatus.PENDING, showRequest, drones, collaboratorName);

    assertEquals(futureDate, proposal.date());
}

@Test
public void testPastDateThrowsException() {
    LocalDate pastDate = LocalDate.now().minusDays(1);
    LocalTime time = LocalTime.of(14, 30);
    ShowRequest showRequest = showRequestTemplate();
    List<Drone> drones = validDroneList();
    String collaboratorName = "Test Collaborator";

    assertThrows(IllegalArgumentException.class, () -> new ShowProposal(pastDate, time, ShowProposalStatus.PENDING, showRequest, drones, collaboratorName));
}