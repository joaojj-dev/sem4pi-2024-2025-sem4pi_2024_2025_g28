package eapli.shodrone.showmanagement.domain;

import eapli.shodrone.showmanagement.domain.entities.ShowProposal;
import eapli.shodrone.showmanagement.domain.entities.ShowRequest;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class ProposalDocumentGeneratorTest {

    /*@Test
    void shouldGenerateValidDocument() {
        // Arrange
        ProposalDocumentGenerator generator = new ProposalDocumentGenerator();
        ShowRequest showRequest = new ShowRequest() {
            @Override
            public String description() {
                return "Test Show";
            }
        };
        ShowProposal proposal = new ShowProposal() {
            @Override
            public ShowRequest showRequest() {
                return showRequest;
            }

            @Override
            public LocalDate date() {
                return LocalDate.of(2025, 5, 25);
            }

            @Override
            public LocalTime time() {
                return LocalTime.of(13, 0);
            }
        };

        // Act
        String document = generator.generate(proposal);

        // Assert
        assertNotNull(document);
        assertTrue(document.contains("Proposal for Show:"));
        assertTrue(document.contains("Test Show"));
        assertTrue(document.contains("2025-05-25"));
        assertTrue(document.contains("13:00"));
    }*/
}