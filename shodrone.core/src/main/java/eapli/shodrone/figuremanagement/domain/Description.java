package eapli.shodrone.figuremanagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class Description implements ValueObject, Serializable {

    private static final long serialVersionUID = 1L;

    private String description;

    public Description(final String description) {
        Preconditions.nonEmpty(description, "Description cannot be null or empty.");
        this.description = description;
    }

    protected Description() {
        // for ORM
    }

    public static Description valueOf(final String description) {
        return new Description(description);
    }

    public String description() {
        return description;
    }

    @Override
    public String toString() {
        return description;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Description)) return false;
        Description that = (Description) o;
        return Objects.equals(description, that.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description);
    }
}