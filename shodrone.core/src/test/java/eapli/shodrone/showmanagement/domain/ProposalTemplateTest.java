package eapli.shodrone.showmanagement.domain;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProposalTemplateTest {

    @Test
    void shouldCreateValidProposalTemplate() {
        String validContent = "This is a valid template.";
        ProposalTemplate template = new ProposalTemplate(validContent);
        assertNotNull(template);
        assertEquals(validContent, template.content());
    }

    @Test
    void shouldThrowExceptionWhenContentIsNull() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new ProposalTemplate(null);
        });
        assertEquals("Proposal Template cannot be null or empty.", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenContentIsBlank() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new ProposalTemplate("   ");
        });
        assertEquals("Proposal Template cannot be null or empty.", exception.getMessage());
    }

    @Test
    void shouldReturnTrueForSameContentInSameAs() {
        ProposalTemplate template1 = new ProposalTemplate("Content A");
        ProposalTemplate template2 = new ProposalTemplate("Content A");
        assertTrue(template1.sameAs(template2));
    }

    @Test
    void shouldReturnFalseForDifferentContentInSameAs() {
        ProposalTemplate template1 = new ProposalTemplate("Content A");
        ProposalTemplate template2 = new ProposalTemplate("Content B");
        assertFalse(template1.sameAs(template2));
    }
}