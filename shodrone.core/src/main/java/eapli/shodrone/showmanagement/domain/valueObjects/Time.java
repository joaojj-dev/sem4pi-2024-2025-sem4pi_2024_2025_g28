package eapli.shodrone.showmanagement.domain.valueObjects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.time.LocalTime;
import java.util.Objects;

@Embeddable
public class Time {
    @Column(name = "startHour")
    private int hour;

    @Column(name = "startMinute")
    private int minute;

    protected Time() {
    }

    public int hour() {
        return hour;
    }

    public int minute() {
        return minute;
    }

    public Time(int hour, int minute) {
        if (!isValidTime(hour, minute)) {
            throw new IllegalArgumentException("Invalid hour.");
        }
        this.hour = hour;
        this.minute = minute;
    }

    private boolean isValidTime(int hour, int minute) {
        return hour >= 0 && hour < 24 && minute >= 0 && minute < 60;
    }

    public LocalTime toLocalTime() {
        return LocalTime.of(hour, minute);
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d", hour, minute);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Time time = (Time) o;
        return hour == time.hour && minute == time.minute;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hour, minute);
    }
}