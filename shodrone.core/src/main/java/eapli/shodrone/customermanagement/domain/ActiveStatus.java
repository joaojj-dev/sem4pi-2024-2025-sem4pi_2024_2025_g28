package eapli.shodrone.customermanagement.domain;

import eapli.framework.domain.model.ValueObject;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ActiveStatus implements ValueObject, Serializable, Comparable<ActiveStatus> {

    private static final long serialVersionUID = 1L;

    private boolean active;

    public ActiveStatus(final boolean isActive) {
        this.active = isActive;
    }

    public ActiveStatus() {
        this.active = false;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isInactive() {
        return !active;
    }

    public static ActiveStatus valueOf(final boolean isActive) {
        return new ActiveStatus(isActive);
    }

    @Override
    public String toString() {
        return active ? "Active" : "Inactive";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ActiveStatus that = (ActiveStatus) o;
        return active == that.active;
    }

    @Override
    public int hashCode() {
        return Objects.hash(active);
    }

    @Override
    public int compareTo(ActiveStatus o) {
        return Boolean.compare(this.active, o.active);
    }
}