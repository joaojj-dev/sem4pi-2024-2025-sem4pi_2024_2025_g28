package eapli.shodrone.showmanagement.domain;

import eapli.shodrone.showmanagement.domain.entities.ShowProposal;

public class ProposalDocumentGenerator {

    public String generate(ShowProposal proposal) {
        return String.format(
                "Proposal for Show:\nDescription: %s\nDate: %s\nTime: %s\nVideo Link: %s",
                proposal.showRequest().description(),
                proposal.date(),
                proposal.time(),
                "http://example.com/video-preview"
        );
    }
}