package eapli.shodrone.showmanagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import jakarta.persistence.*;

@Entity
public class ProposalTemplate implements AggregateRoot<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String content;

    protected ProposalTemplate() {
    }

    public ProposalTemplate(String content) {
        if (content == null || content.isBlank()) {
            throw new IllegalArgumentException("Proposal Template cannot be null or empty.");
        }
        this.content = content;
    }

    public String content() {
        return content;
    }

    @Override
    public Long identity() {
        return id;
    }

    @Override
    public boolean sameAs(Object other) {
        if (this == other) return true;
        if (!(other instanceof ProposalTemplate)) return false;
        ProposalTemplate that = (ProposalTemplate) other;
        return content.equals(that.content);
    }
}