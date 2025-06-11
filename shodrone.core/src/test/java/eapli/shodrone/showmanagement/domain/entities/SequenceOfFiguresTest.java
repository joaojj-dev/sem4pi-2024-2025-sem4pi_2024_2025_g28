package eapli.shodrone.showmanagement.domain.entities;

import eapli.framework.general.domain.model.Designation;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.model.SystemUserBuilder;
import eapli.shodrone.customermanagement.domain.*;
import eapli.shodrone.dronemanagement.domain.Drone;
import eapli.shodrone.figuremanagement.domain.*;
import eapli.shodrone.figuremanagement.domain.Description;
import eapli.shodrone.showmanagement.domain.valueObjects.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SequenceOfFiguresTest {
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
        eapli.shodrone.showmanagement.domain.valueObjects.Description description = new eapli.shodrone.showmanagement.domain.valueObjects.Description("Test TDD");
        NumberDrones numberDrones = new NumberDrones(100);
        Duration duration = new Duration(1, 0);
        Place place = new Place("Test Place");
        Time time = new Time(14, 0);
        ShowRequestStatus status = ShowRequestStatus.PENDING;

        return new ShowRequest(customer, description, numberDrones, duration, place, time, status);
    }

    private ShowProposal createShowProposal() {
        Date date = new Date(1, 1, 2026);
        Time time = new Time(14, 30);
        ShowRequest showRequest = showRequestTemplate();
        String collaboratorName = "Test Collaborator";

        List<Drone> drones = new ArrayList<>();
        drones.add(new Drone());

        return new ShowProposal(date.toLocalDate(), time.toLocalTime(), ShowProposalStatus.PENDING, showRequest, drones, collaboratorName);
    }

    private List<Figure> createFigures() {
        SystemUser user = new SystemUserBuilder(new TemplatePasswordPolicy(), new TemplatePasswordEncoder())
                .withUsername("user1")
                .withPassword("Password1")
                .withName("User", "Test")
                .withEmail("user@test.com")
                .build();

        Customer customer = new Customer(
                Designation.valueOf("Customer TDD"),
                new VatNumber("123456789"),
                new Address("Test Street", "4000-000"),
                CustomerStatus.valueOf("CREATED"),
                new PhoneNumber("962345678")
        );

        return List.of(
                new Figure(
                        new Category("Category TDD"),
                        new Description("TDD description"),
                        new Code("123"),
                        "v1",
                        true,
                        null,
                        user
                ),
                new Figure(
                        new Category("Category TDD 2"),
                        new Description("TDD description 2"),
                        new Code("456"),
                        "v2",
                        false,
                        customer,
                        user
                )
        );
    }

    @Test
    public void testValidSequence() {
        Sequence sequence = new Sequence("Sequence-001");
        ShowProposal showProposal = createShowProposal();
        List<Figure> figures = createFigures();

        SequenceOfFigures sequenceOfFigures = new SequenceOfFigures(sequence, showProposal, figures);

        assertEquals(sequence, sequenceOfFigures.sequence());
        assertEquals(showProposal, sequenceOfFigures.showProposal());
        assertEquals(figures, sequenceOfFigures.figures());
    }

    @Test
    public void testEmptyFiguresThrowsException() {
        Sequence sequence = new Sequence("Sequence-001");
        ShowProposal showProposal = createShowProposal();

        assertThrows(IllegalArgumentException.class, () -> new SequenceOfFigures(sequence, showProposal, List.of()));
    }

    @Test
    public void testNullArgumentsThrowException() {
        ShowProposal showProposal = createShowProposal();
        List<Figure> figures = createFigures();

        assertThrows(IllegalArgumentException.class, () -> new SequenceOfFigures(null, showProposal, figures));
        assertThrows(IllegalArgumentException.class, () -> new SequenceOfFigures(new Sequence("Sequence-001"), null, figures));
        assertThrows(IllegalArgumentException.class, () -> new SequenceOfFigures(new Sequence("Sequence-001"), showProposal, null));
    }
}