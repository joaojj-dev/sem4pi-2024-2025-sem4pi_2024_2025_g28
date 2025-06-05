package eapli.shodrone.showmanagement.domain.entities;

import eapli.framework.general.domain.model.Designation;
import eapli.framework.infrastructure.authz.domain.model.*;
import eapli.shodrone.customermanagement.domain.*;
import eapli.shodrone.dronemanagement.domain.DroneModel;
import eapli.shodrone.dronemanagement.domain.Manufacturer;
import eapli.shodrone.dronemanagement.domain.ModelName;
import eapli.shodrone.showmanagement.domain.valueObjects.*;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class TemplatePasswordPolicy implements PasswordPolicy {
    @Override
    public boolean isSatisfiedBy(String rawPassword) {
        return true;
    }
}

class TemplatePasswordEncoder implements PasswordEncoder {
    @Override
    public String encode(CharSequence rawPassword) {
        return rawPassword.toString();
    }

    @Override
    public boolean matches(CharSequence rawPassword, String encodedPassword) {
        return rawPassword.toString().equals(encodedPassword);
    }
}

public class ShowProposalTest {

    private SystemUser userTemplate() {
        PasswordPolicy policy = new TemplatePasswordPolicy();
        PasswordEncoder encoder = new TemplatePasswordEncoder();
        return new SystemUserBuilder(policy, encoder)
                .withUsername("user1")
                .withPassword("Password1")
                .withName("User", "Test")
                .withEmail("user@test.com")
                .build();
    }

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
        eapli.shodrone.showmanagement.domain.valueObjects.Description description = new Description("Test TDD");
        NumberDrones numberDrones = new NumberDrones(100);
        Duration duration = new Duration(1, 0);
        Place place = new Place("Test Place");
        Time time = new Time(14, 0);
        ShowRequestStatus status = ShowRequestStatus.PENDING;

        return new ShowRequest(customer, description, numberDrones, duration, place, time, status);
    }

    @Test
    public void testValidShowProposal() {
        LocalDate date = LocalDate.now().plusDays(1);
        LocalTime time = LocalTime.of(14, 30);
        ShowRequest showRequest = showRequestTemplate();
        int totalDrones = 5;

        ShowProposal proposal = new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, totalDrones);

        assertEquals(date, proposal.date());
        assertEquals(time, proposal.time());
        assertEquals(ShowProposalStatus.PENDING, proposal.status());
        assertEquals(showRequest, proposal.showRequest());
        assertEquals(totalDrones, proposal.totalDrones());
    }

    @Test
    public void testInvalidShowProposal() {
        LocalDate date = LocalDate.of(2025, 5, 23);
        LocalTime time = LocalTime.of(14, 30);
        ShowRequest showRequest = showRequestTemplate();
        int totalDrones = 5;

        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(null, time, ShowProposalStatus.PENDING, showRequest, totalDrones));
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, null, ShowProposalStatus.PENDING, showRequest, totalDrones));
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, time, null, showRequest, totalDrones));
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, time, ShowProposalStatus.PENDING, null, totalDrones));
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, 0));
    }

    @Test
    public void testEquality() {
        LocalDate date = LocalDate.now().plusDays(1);
        LocalTime time = LocalTime.of(14, 30);
        ShowRequest showRequest = showRequestTemplate();
        int totalDrones = 5;

        ShowProposal proposal1 = new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, totalDrones);
        ShowProposal proposal2 = new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, totalDrones);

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
        int totalDrones1 = 5;
        int totalDrones2 = 3;

        ShowProposal proposal1 = new ShowProposal(date1, time, ShowProposalStatus.ACCEPTED, showRequest1, totalDrones1);
        ShowProposal proposal2 = new ShowProposal(date2, time, ShowProposalStatus.REJECTED, showRequest2, totalDrones2);

        assertNotEquals(proposal1, proposal2);
    }

    @Test
    public void testValidFutureDate() {
        LocalDate futureDate = LocalDate.now().plusDays(1);
        LocalTime time = LocalTime.of(14, 30);
        ShowRequest showRequest = showRequestTemplate();
        int totalDrones = 5;

        ShowProposal proposal = new ShowProposal(futureDate, time, ShowProposalStatus.PENDING, showRequest, totalDrones);

        assertEquals(futureDate, proposal.date());
    }

    @Test
    public void testPastDateThrowsException() {
        LocalDate pastDate = LocalDate.now().minusDays(1);
        LocalTime time = LocalTime.of(14, 30);
        ShowRequest showRequest = showRequestTemplate();
        int totalDrones = 5;

        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(pastDate, time, ShowProposalStatus.PENDING, showRequest, totalDrones));
    }

    @Test
    public void testAddValidDronesToProposal() {
        LocalDate date = LocalDate.now().plusDays(1);
        LocalTime time = LocalTime.of(14, 30);
        ShowRequest showRequest = showRequestTemplate();
        int totalDrones = 5;

        ShowProposal proposal = new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, totalDrones);

        DroneModel droneModel = new DroneModel(new Manufacturer("DJI"), new ModelName("Phantom"), new ProgrammingLanguage("Java"));
        proposal.addDrone(droneModel, 3);

        assertEquals(1, proposal.drones().size());
        assertEquals(3, proposal.drones().get(droneModel).intValue());
    }

    @Test
    public void testAddDronesExceedingInventoryLimit() {
        LocalDate date = LocalDate.now().plusDays(1);
        LocalTime time = LocalTime.of(14, 30);
        ShowRequest showRequest = showRequestTemplate();
        int totalDrones = 5;

        ShowProposal proposal = new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, totalDrones);

        DroneModel droneModel = new DroneModel(new Manufacturer("DJI"), new ModelName("Phantom"), new ProgrammingLanguage("Java"));

        // Simula que o inventário tem apenas 2 drones ativos deste modelo
        int activeDronesInInventory = 2;

        assertThrows(IllegalArgumentException.class, () -> proposal.addDrone(droneModel, activeDronesInInventory + 1));
    }

    @Test
    public void testAddMultipleDroneModelsToProposal() {
        LocalDate date = LocalDate.now().plusDays(1);
        LocalTime time = LocalTime.of(14, 30);
        ShowRequest showRequest = showRequestTemplate();
        int totalDrones = 10;

        ShowProposal proposal = new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, totalDrones);

        DroneModel droneModel1 = new DroneModel(new Manufacturer("DJI"), new ModelName("Phantom"), new ProgrammingLanguage("Java"));
        DroneModel droneModel2 = new DroneModel(new Manufacturer("Parrot"), new ModelName("Anafi"), new ProgrammingLanguage("Python"));

        proposal.addDrone(droneModel1, 3);
        proposal.addDrone(droneModel2, 5);

        assertEquals(2, proposal.drones().size());
        assertEquals(3, proposal.drones().get(droneModel1).intValue());
        assertEquals(5, proposal.drones().get(droneModel2).intValue());
    }

    @Test
    public void testAddZeroOrNegativeDronesThrowsException() {
        LocalDate date = LocalDate.now().plusDays(1);
        LocalTime time = LocalTime.of(14, 30);
        ShowRequest showRequest = showRequestTemplate();
        int totalDrones = 5;

        ShowProposal proposal = new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, totalDrones);

        DroneModel droneModel = new DroneModel(new Manufacturer("DJI"), new ModelName("Phantom"), new ProgrammingLanguage("Java"));

        assertThrows(IllegalArgumentException.class, () -> proposal.addDrone(droneModel, 0));
        assertThrows(IllegalArgumentException.class, () -> proposal.addDrone(droneModel, -1));
    }

    @Test
    public void testAddFigureToShowProposalViaSequenceOfFigures() {
        // Arrange
        LocalDate date = LocalDate.now().plusDays(1);
        LocalTime time = LocalTime.of(14, 30);
        ShowRequest showRequest = showRequestTemplate();
        int totalDrones = 5;
        ShowProposal proposal = new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, totalDrones);

        // Criação de uma Figure
        SystemUser user = userTemplate();
        eapli.shodrone.figuremanagement.domain.Category category = new eapli.shodrone.figuremanagement.domain.Category("Categoria TDD");
        eapli.shodrone.figuremanagement.domain.Description desc = new eapli.shodrone.figuremanagement.domain.Description("Descrição TDD");
        eapli.shodrone.figuremanagement.domain.Code code = new eapli.shodrone.figuremanagement.domain.Code("F001");
        eapli.shodrone.figuremanagement.domain.Figure figure = new eapli.shodrone.figuremanagement.domain.Figure(
                category, desc, code, "v1", true, null, user
        );

        // Criação da Sequence
        Sequence sequence = new Sequence("Seq-01");

        // Criação da SequenceOfFigures
        SequenceOfFigures sequenceOfFigures = new SequenceOfFigures(sequence, proposal, java.util.List.of(figure));

        // Assert
        assertEquals(1, sequenceOfFigures.figures().size());
        assertTrue(sequenceOfFigures.figures().contains(figure));
        assertEquals(proposal, sequenceOfFigures.showProposal());
        assertEquals(sequence, sequenceOfFigures.sequence());
    }
}