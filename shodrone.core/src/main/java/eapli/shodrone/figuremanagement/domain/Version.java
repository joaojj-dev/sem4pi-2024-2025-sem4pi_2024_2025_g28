package eapli.shodrone.figuremanagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class Version implements ValueObject, Serializable {

    private static final long serialVersionUID = 1L;

    private String version;

    public Version(final String version) {
        Preconditions.nonEmpty(version, "Version cannot be null or empty.");
        this.version = version;
    }

    protected Version() {
        // for ORM
    }

    public static Version valueOf(final String version) {
        return new Version(version);
    }

    public String version() {
        return version;
    }

    @Override
    public String toString() {
        return version;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Version)) return false;
        Version that = (Version) o;
        return Objects.equals(version, that.version);
    }

    @Override
    public int hashCode() {
        return Objects.hash(version);
    }
}