package eapli.shodrone.showmanagement.domain.valueObjects;

import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class Place {
    private String place;

    protected Place() {
    }

    public Place(String place) {
        if (place == null || place.trim().isEmpty()) {
            throw new IllegalArgumentException("Place cannot be null or empty.");
        }
        this.place = place;
    }

    public String place() {
        return place;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Place p = (Place) o;
        return Objects.equals(place, p.place);
    }

    @Override
    public int hashCode() {
        return Objects.hash(place);
    }

    @Override
    public String toString() {
        return place;
    }
}