package eapli.shodrone.showmanagement.domain.entities;

import eapli.framework.general.domain.model.Designation;
import eapli.framework.infrastructure.authz.domain.model.*;
import eapli.shodrone.customermanagement.domain.*;
import eapli.shodrone.figuremanagement.domain.Category;
import eapli.shodrone.figuremanagement.domain.Code;
import eapli.shodrone.figuremanagement.domain.Description;
import eapli.shodrone.figuremanagement.domain.Figure;
import eapli.shodrone.showmanagement.domain.valueObjects.Sequence;
import eapli.shodrone.showmanagement.domain.valueObjects.ShowProposalStatus;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.time.LocalTime;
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
        LocalDate date = LocalDate.of(2025, 5, 23);
        LocalTime time = LocalTime.of(14, 30);
        Customer customer = customerTemplate();
        ShowRequest showRequest = new ShowRequest(customer, "Test TDD", 100, "1h", "Test Place", "14:00");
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
        LocalDate date = LocalDate.of(2025, 5, 23);
        LocalTime time = LocalTime.of(14, 30);
        Customer customer = customerTemplate();
        ShowRequest showRequest = new ShowRequest(customer, "Test TDD", 100, "1h", "Test Place", "13:49");
        int totalDrones = 5;

        ShowProposal proposal1 = new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, totalDrones);
        ShowProposal proposal2 = new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, totalDrones);

        assertEquals(proposal1, proposal2);
    }

    @Test
    public void testInequality() {
        LocalDate date1 = LocalDate.of(2025, 5, 23);
        LocalDate date2 = LocalDate.of(2025, 5, 24);
        LocalTime time = LocalTime.of(14, 30);
        Customer customer = customerTemplate();
        ShowRequest showRequest1 = new ShowRequest(customer, "Test TDD 1", 100, "1h", "Test Place 1", "13:49");
        ShowRequest showRequest2 = new ShowRequest(customer, "Test TDD 2", 50, "2h", "Test Place 2", "15:00");
        int totalDrones1 = 5;
        int totalDrones2 = 3;

        ShowProposal proposal1 = new ShowProposal(date1, time, ShowProposalStatus.ACCEPTED, showRequest1, totalDrones1);
        ShowProposal proposal2 = new ShowProposal(date2, time, ShowProposalStatus.REJECTED, showRequest2, totalDrones2);

        assertNotEquals(proposal1, proposal2);
    }
}