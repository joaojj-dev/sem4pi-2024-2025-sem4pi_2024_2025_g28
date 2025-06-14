package eapli.shodrone.showmanagement.domain.valueObjects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class Duration {
    @Column(name = "durationHours")
    private int hours;
    @Column(name = "durationMinutes")
    private int minutes;

    protected Duration() {
    }

    public Duration(int hours, int minutes) {
        if (!isValidDuration(hours, minutes)) {
            throw new IllegalArgumentException("Invalid duration.");
        }
        this.hours = hours;
        this.minutes = minutes;
    }

    private boolean isValidDuration(int hours, int minutes) {
        return hours >= 0 && minutes >= 0 && minutes < 60;
    }

    public int hour() {
            return hours;
    }

    public int minute() {
            return minutes;
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d", hours, minutes);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Duration duration = (Duration) o;
        return hours == duration.hours && minutes == duration.minutes;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hours, minutes);
    }
}