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

    protected ProposalTemplate() {
    }

    public ProposalTemplate(String content) {
        if (content == null || content.isBlank()) {
            throw new IllegalArgumentException("Template content cannot be null or blank.");
        }
        this.content = content;
    }

    public String content() {
        return content;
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
        return content.equals(that.content);
    }
}