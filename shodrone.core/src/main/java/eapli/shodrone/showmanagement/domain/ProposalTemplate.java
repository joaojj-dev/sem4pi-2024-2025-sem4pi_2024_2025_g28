package eapli.shodrone.showmanagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ProposalTemplate implements AggregateRoot<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String content;

    private String state;

    protected ProposalTemplate() {
    }

    public ProposalTemplate(String content, String state) {
        if (content == null || content.isBlank()) {
            throw new IllegalArgumentException("Template content cannot be null or blank.");
        }
        if (state == null || state.isBlank()) {
            throw new IllegalArgumentException("State cannot be null or blank.");
        }
        this.content = content;
        this.state = state;
    }

    public String content() {
        return content;
    }

    public String state() {
        return state;
    }

    public void setState(String state) {
        if (state == null || state.isBlank()) {
            throw new IllegalArgumentException("State cannot be null or blank.");
        }
        this.state = state;
    }

    public void validate() {
        if (!content.contains("[proposal number]") || !content.contains("[date]")) {
            throw new IllegalArgumentException("The template must contain mandatory placeholders like [proposal number] and [date].");
        }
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
        return content.equals(that.content) && state.equals(that.state);
    }
}