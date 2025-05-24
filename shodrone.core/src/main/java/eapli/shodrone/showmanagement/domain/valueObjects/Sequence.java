package eapli.shodrone.showmanagement.domain.valueObjects;

import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class Sequence {
    private String sequence;

    protected Sequence() {
    }

    public Sequence(String sequence) {
        if (sequence == null || sequence.trim().isEmpty()) {
            throw new IllegalArgumentException("Sequence cannot be null or empty.");
        }
        this.sequence = sequence;
    }

    public String sequence() {
        return sequence;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Sequence s = (Sequence) o;
        return Objects.equals(sequence, s.sequence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sequence);
    }

    @Override
    public String toString() {
        return sequence;
    }
}