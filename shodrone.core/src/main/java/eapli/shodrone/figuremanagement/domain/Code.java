package eapli.shodrone.figuremanagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class Code implements ValueObject, Serializable {

    private static final long serialVersionUID = 1L;

    private String code;

    public Code(final String code) {
        Preconditions.nonEmpty(code, "Code cannot be null or empty.");
        this.code = code;
    }

    protected Code() {
        // for ORM
    }

    public static Code valueOf(final String code) {
        return new Code(code);
    }

    public String code() {
        return code;
    }

    @Override
    public String toString() {
        return code;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Code)) return false;
        Code that = (Code) o;
        return Objects.equals(code, that.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
}