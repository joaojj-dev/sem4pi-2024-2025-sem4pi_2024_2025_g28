package eapli.shodrone.showmanagement.domain.valueObjects;

import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class NumberDrones {
    private int numberDrones;

    protected NumberDrones() {
    }

    public NumberDrones(int numberDrones) {
        if (numberDrones < 0) {
            throw new IllegalArgumentException("Number of drones cannot be negative.");
        }
        this.numberDrones = numberDrones;
    }

    public int numberDrones() {
        return numberDrones;
    }

    public int value() {
        return this.numberDrones;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NumberDrones that = (NumberDrones) o;
        return numberDrones == that.numberDrones;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numberDrones);
    }

    @Override
    public String toString() {
        return String.valueOf(numberDrones);
    }
}