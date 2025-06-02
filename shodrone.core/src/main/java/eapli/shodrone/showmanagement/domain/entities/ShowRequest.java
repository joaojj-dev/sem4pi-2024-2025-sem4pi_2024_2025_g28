package eapli.shodrone.showmanagement.domain.entities;

import eapli.framework.domain.model.AggregateRoot;
import eapli.shodrone.customermanagement.domain.Customer;
import eapli.shodrone.showmanagement.domain.valueObjects.*;
import jakarta.persistence.*;

@Entity
public class ShowRequest implements AggregateRoot<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Customer customer;

    @Embedded
    private Place place;

    @Embedded
    private Time time;

    @Embedded
    private NumberDrones numberDrones;

    @Embedded
    private Duration duration;

    @Embedded
    private Description description;

    @Enumerated(EnumType.STRING)
    private ShowRequestStatus status;

    // Construtor vazio para JPA
    protected ShowRequest() {
    }

    // Construtor completo
    public ShowRequest(Customer customer, Description description, NumberDrones numberDrones, Duration duration, Place place, Time time, ShowRequestStatus status) {
        this.customer = customer;
        this.description = description;
        this.numberDrones = numberDrones;
        this.duration = duration;
        this.place = place;
        this.time = time;
        this.status = status;
    }


    // Getters
    public Customer customer() {
        return customer;
    }

    public Long id() {
        return id;
    }

    public Place place() {
        return place;
    }

    public Time time() {
        return time;
    }

    public NumberDrones numberDrones() {
        return numberDrones;
    }

    public Duration duration() {
        return duration;
    }

    public Description description() {
        return description;
    }

    public ShowRequestStatus status() {
        return status;
    }
    // Setters

    public void updatePlace(Place place) {
        this.place = place;
    }

    public void updateDescription(Description description) {
        this.description = description;
    }

    public void updateNumberDrones(NumberDrones numberDrones) {
        this.numberDrones = numberDrones;
    }

    public void updateStatus(ShowRequestStatus status) {
        this.status = status;
    }

    public void updateTime(int hour, int minute) {
        this.time = new Time(hour, minute);
    }

    public void updateDuration(int hours, int minutes) {
        this.duration = new Duration(hours, minutes);
    }


    @Override
    public String toString() {
        return String.format("ShowRequest{id=%d, place='%s', time='%s', numberDrones=%s, duration='%s', description='%s', status='%s'}",
                id, place, time, numberDrones, duration, description, status);
    }

    @Override
    public boolean sameAs(Object other) {
        return false;
    }

    @Override
    public Long identity() {
        return id;
    }
}