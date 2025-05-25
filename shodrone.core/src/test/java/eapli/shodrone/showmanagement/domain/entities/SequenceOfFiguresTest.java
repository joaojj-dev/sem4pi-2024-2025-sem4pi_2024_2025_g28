package eapli.shodrone.showmanagement.domain.entities;

import eapli.framework.general.domain.model.Designation;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.model.SystemUserBuilder;
import eapli.shodrone.customermanagement.domain.*;
import eapli.shodrone.figuremanagement.domain.Category;
import eapli.shodrone.figuremanagement.domain.Code;
import eapli.shodrone.figuremanagement.domain.Description;
import eapli.shodrone.figuremanagement.domain.Figure;
import eapli.shodrone.showmanagement.domain.valueObjects.Sequence;
import eapli.shodrone.showmanagement.domain.valueObjects.Date;
import eapli.shodrone.showmanagement.domain.valueObjects.Time;
import eapli.shodrone.showmanagement.domain.valueObjects.ShowProposalStatus;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SequenceOfFiguresTest {

    private ShowProposal createShowProposal() {
        Date date = new Date(23, 5, 2025);
        Time time = new Time(14, 30);
        ShowRequest showRequest = new ShowRequest(null, "Test TDD", 100, "1h", "Test Place", "14:00");
        return new ShowProposal(date.toLocalDate(), time.toLocalTime(), ShowProposalStatus.PENDING, showRequest, 5);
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