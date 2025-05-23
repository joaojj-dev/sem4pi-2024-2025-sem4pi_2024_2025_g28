package eapli.shodrone.showmanagement.domain.entities;

import eapli.shodrone.customermanagement.domain.Customer;
import eapli.shodrone.showmanagement.domain.valueObjects.Date;
import eapli.shodrone.showmanagement.domain.valueObjects.Time;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ShowProposalTest {

    @Test
    public void testValidShowProposal() {
        Date date = new Date(23, 5, 2025);
        Time time = new Time(14, 30);
        Customer customer = new Customer("Manager TDD", "tddmanager@isep.ipp.pt");
        ShowRequest showRequest = new ShowRequest(customer, "Test TDD", 100, "1h", "Test Place", "14:00");
        int totalDrones = 5;

        ShowProposal proposal = new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, totalDrones);

        SequenceOfFigures sequence = new SequenceOfFigures(proposal, "Figure 1", "Figure 2", "Figure 3");
        proposal.addSequenceOfFigures(sequence);

        assertEquals(date, proposal.date());
        assertEquals(time, proposal.time());
        assertEquals(ShowProposalStatus.PENDING, proposal.status());
        assertEquals(showRequest, proposal.showRequest());
        assertEquals(totalDrones, proposal.totalDrones());
        assertTrue(proposal.sequencesOfFigures().contains(sequence));
    }

    @Test
    public void testInvalidShowProposal() {
        Date date = new Date(23, 5, 2025);
        Time time = new Time(14, 30);
        Customer customer = new Customer("Manager TDD", "tddmanager@isep.ipp.pt");
        ShowRequest showRequest = new ShowRequest(customer, "Test TDD", 100, "1h", "Test Place", "13:49");
        int totalDrones = 5;

        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(null, time, ShowProposalStatus.PENDING, showRequest, totalDrones)); // Data inválida
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, null, ShowProposalStatus.PENDING, showRequest, totalDrones)); // Hora inválida
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, time, null, showRequest, totalDrones)); // Status inválido
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, time, ShowProposalStatus.PENDING, null, totalDrones)); // ShowRequest inválido
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, 0)); // Número de drones inválido
    }

    @Test
    public void testEquality() {
        Date date = new Date(23, 5, 2025);
        Time time = new Time(14, 30);
        Customer customer = new Customer("Manager TDD", "tddmanager@isep.ipp.pt");
        ShowRequest showRequest = new ShowRequest(customer, "Test TDD", 100, "1h", "Test Place", "13:49");
        int totalDrones = 5;

        ShowProposal proposal1 = new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, totalDrones);
        ShowProposal proposal2 = new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, totalDrones);

        SequenceOfFigures sequence1 = new SequenceOfFigures(proposal1, "Figure 1", "Figure 2");
        SequenceOfFigures sequence2 = new SequenceOfFigures(proposal2, "Figure 1", "Figure 2");
        proposal1.addSequenceOfFigures(sequence1);
        proposal2.addSequenceOfFigures(sequence2);

        assertEquals(proposal1, proposal2);
    }

    @Test
    public void testInequality() {
        Date date1 = new Date(23, 5, 2025);
        Date date2 = new Date(24, 5, 2025);
        Time time = new Time(14, 30);
        Customer customer = new Customer("Manager TDD", "tddmanager@isep.ipp.pt");
        ShowRequest showRequest1 = new ShowRequest(customer, "Test TDD 1", 100, "1h", "Test Place 1", "13:49");
        ShowRequest showRequest2 = new ShowRequest(customer, "Test TDD 2", 50, "2h", "Test Place 2", "15:00");
        int totalDrones1 = 5;
        int totalDrones2 = 3;

        ShowProposal proposal1 = new ShowProposal(date1, time, ShowProposalStatus.ACCEPTED, showRequest1, totalDrones1);
        ShowProposal proposal2 = new ShowProposal(date2, time, ShowProposalStatus.REJECTED, showRequest2, totalDrones2);

        SequenceOfFigures sequence1 = new SequenceOfFigures(proposal1, "Figure A", "Figure B");
        SequenceOfFigures sequence2 = new SequenceOfFigures(proposal2, "Figure X", "Figure Y");
        proposal1.addSequenceOfFigures(sequence1);
        proposal2.addSequenceOfFigures(sequence2);

        assertNotEquals(proposal1, proposal2);
    }
}