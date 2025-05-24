package eapli.shodrone.showmanagement.domain.valueObjects;

import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class Orchestrator {
    private String name;

    protected Orchestrator() {
    }

    public Orchestrator(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Orchestrator name cannot be null or empty.");
        }
        this.name = name;
    }

    public String name() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Orchestrator that = (Orchestrator) o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return name;
    }
}