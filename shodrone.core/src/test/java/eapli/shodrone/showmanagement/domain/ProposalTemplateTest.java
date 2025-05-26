package eapli.shodrone.showmanagement.domain;

import eapli.shodrone.showmanagement.domain.ProposalTemplate;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProposalTemplateTest {

    /*@Test
    void shouldCreateValidProposalTemplate() {
        // Arrange
        String validContent = "This is a valid template with [proposal number] and [date].";

        // Act
        ProposalTemplate template = new ProposalTemplate(validContent);

        // Assert
        assertNotNull(template);
        assertEquals(validContent, template.content());
    }

    @Test
    void shouldThrowExceptionWhenContentIsNull() {
        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new ProposalTemplate(null);
        });
        assertEquals("Template content cannot be null or blank.", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenContentIsBlank() {
        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new ProposalTemplate("   ");
        });
        assertEquals("Template content cannot be null or blank.", exception.getMessage());
    }

    @Test
    void shouldValidateTemplateWithMandatoryPlaceholders() {
        // Arrange
        String validContent = "This template contains [proposal number] and [date].";
        ProposalTemplate template = new ProposalTemplate(validContent);

        // Act & Assert
        assertDoesNotThrow(template::validate);
    }

    @Test
    void shouldThrowExceptionWhenMandatoryPlaceholdersAreMissing() {
        // Arrange
        String invalidContent = "This template is missing placeholders.";
        ProposalTemplate template = new ProposalTemplate(invalidContent);

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, template::validate);
        assertEquals("The template must contain mandatory placeholders like [proposal number] and [date].", exception.getMessage());
    }

    @Test
    void shouldReturnTrueForSameContentInSameAs() {
        // Arrange
        ProposalTemplate template1 = new ProposalTemplate("Content with [proposal number] and [date].");
        ProposalTemplate template2 = new ProposalTemplate("Content with [proposal number] and [date].");

        // Act & Assert
        assertTrue(template1.sameAs(template2));
    }

    @Test
    void shouldReturnFalseForDifferentContentInSameAs() {
        // Arrange
        ProposalTemplate template1 = new ProposalTemplate("Content with [proposal number] and [date].");
        ProposalTemplate template2 = new ProposalTemplate("Different content.");

        // Act & Assert
        assertFalse(template1.sameAs(template2));
    }*/
}