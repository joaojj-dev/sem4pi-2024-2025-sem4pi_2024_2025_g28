package eapli.shodrone.showmanagement.domain.entities;

import eapli.framework.general.domain.model.Designation;
import eapli.framework.infrastructure.authz.domain.model.*;
import eapli.shodrone.customermanagement.domain.*;
import eapli.shodrone.figuremanagement.domain.Category;
import eapli.shodrone.figuremanagement.domain.Code;
import eapli.shodrone.figuremanagement.domain.Description;
import eapli.shodrone.figuremanagement.domain.Figure;
import eapli.shodrone.showmanagement.domain.valueObjects.Date;
import eapli.shodrone.showmanagement.domain.valueObjects.Sequence;
import eapli.shodrone.showmanagement.domain.valueObjects.ShowProposalStatus;
import eapli.shodrone.showmanagement.domain.valueObjects.Time;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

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

    @Test
    public void testValidShowProposal() {
        Date date = new Date(23, 5, 2025);
        Time time = new Time(14, 30);
        Customer customer = customerTemplate();
        ShowRequest showRequest = new ShowRequest(customer, "Test TDD", 100, "1h", "Test Place", "14:00");
        int totalDrones = 5;

        ShowProposal proposal = new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, totalDrones);

        Sequence sequence = new Sequence("Sequence-001");
        List<Figure> figures = List.of(
                new Figure(
                        new Category("Category TDD"),
                        new Description("TDD description"),
                        new Code("123"),
                        "v1",
                        true,
                        null,
                        userTemplate()
                ),
                new Figure(
                        new Category("Category TDD 2"),
                        new Description("TDD description 2"),
                        new Code("456"),
                        "v2",
                        false,
                        customer,
                        userTemplate()
                )
        );
        SequenceOfFigures sequenceOfFigures = new SequenceOfFigures(sequence, proposal, figures);
        proposal.addSequenceOfFigures(sequenceOfFigures);

        assertEquals(date, proposal.date());
        assertEquals(time, proposal.time());
        assertEquals(ShowProposalStatus.PENDING, proposal.status());
        assertEquals(showRequest, proposal.showRequest());
        assertEquals(totalDrones, proposal.totalDrones());
        assertTrue(proposal.sequencesOfFigures().contains(sequenceOfFigures));
    }

    @Test
    public void testInvalidShowProposal() {
        Date date = new Date(23, 5, 2025);
        Time time = new Time(14, 30);
        Customer customer = customerTemplate();
        ShowRequest showRequest = new ShowRequest(customer, "Test TDD", 100, "1h", "Test Place", "13:49");
        int totalDrones = 5;

        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(null, time, ShowProposalStatus.PENDING, showRequest, totalDrones));
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, null, ShowProposalStatus.PENDING, showRequest, totalDrones));
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, time, null, showRequest, totalDrones));
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, time, ShowProposalStatus.PENDING, null, totalDrones));
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, 0));
    }

    @Test
    public void testEquality() {
        Date date = new Date(23, 5, 2025);
        Time time = new Time(14, 30);
        Customer customer = customerTemplate();
        ShowRequest showRequest = new ShowRequest(customer, "Test TDD", 100, "1h", "Test Place", "13:49");
        int totalDrones = 5;

        ShowProposal proposal1 = new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, totalDrones);
        ShowProposal proposal2 = new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, totalDrones);

        Sequence sequence1 = new Sequence("Sequence-001");
        Sequence sequence2 = new Sequence("Sequence-002");
        List<Figure> figures1 = List.of(
                new Figure(
                        new Category("Category TDD"),
                        new Description("TDD description"),
                        new Code("123"),
                        "v1",
                        true,
                        null,
                        userTemplate()
                )
        );
        List<Figure> figures2 = List.of(
                new Figure(
                        new Category("Category TDD 2"),
                        new Description("TDD description 2"),
                        new Code("456"),
                        "v2",
                        false,
                        customer,
                        userTemplate()
                )
        );

        SequenceOfFigures seq1 = new SequenceOfFigures(sequence1, proposal1, figures1);
        SequenceOfFigures seq2 = new SequenceOfFigures(sequence2, proposal2, figures2);

        proposal1.addSequenceOfFigures(seq1);
        proposal2.addSequenceOfFigures(seq2);

        assertEquals(proposal1, proposal2);
    }

    @Test
    public void testInequality() {
        Date date1 = new Date(23, 5, 2025);
        Date date2 = new Date(24, 5, 2025);
        Time time = new Time(14, 30);
        Customer customer = customerTemplate();
        ShowRequest showRequest1 = new ShowRequest(customer, "Test TDD 1", 100, "1h", "Test Place 1", "13:49");
        ShowRequest showRequest2 = new ShowRequest(customer, "Test TDD 2", 50, "2h", "Test Place 2", "15:00");
        int totalDrones1 = 5;
        int totalDrones2 = 3;

        ShowProposal proposal1 = new ShowProposal(date1, time, ShowProposalStatus.ACCEPTED, showRequest1, totalDrones1);
        ShowProposal proposal2 = new ShowProposal(date2, time, ShowProposalStatus.REJECTED, showRequest2, totalDrones2);

        Sequence sequence1 = new Sequence("Sequence-003");
        Sequence sequence2 = new Sequence("Sequence-004");
        List<Figure> figures1 = List.of(
                new Figure(
                        new Category("Category TDD"),
                        new Description("TDD description"),
                        new Code("123"),
                        "v1",
                        true,
                        null,
                        userTemplate()
                )
        );
        List<Figure> figures2 = List.of(
                new Figure(
                        new Category("Category TDD 2"),
                        new Description("TDD description 2"),
                        new Code("456"),
                        "v2",
                        false,
                        customer,
                        userTemplate()
                )
        );

        SequenceOfFigures seq1 = new SequenceOfFigures(sequence1, proposal1, figures1);
        SequenceOfFigures seq2 = new SequenceOfFigures(sequence2, proposal2, figures2);

        proposal1.addSequenceOfFigures(seq1);
        proposal2.addSequenceOfFigures(seq2);

        assertNotEquals(proposal1, proposal2);
    }
}