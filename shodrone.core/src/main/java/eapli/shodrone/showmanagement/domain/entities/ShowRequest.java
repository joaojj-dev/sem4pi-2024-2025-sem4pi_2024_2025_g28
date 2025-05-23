package eapli.shodrone.showmanagement.domain.entities;

import eapli.framework.domain.model.AggregateRoot;
import eapli.shodrone.customermanagement.domain.Customer;
import jakarta.persistence.*;

@Entity
public class ShowRequest implements AggregateRoot<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Customer customer;

    private String place;
    private String time;
    private int numberDrones;
    private String duration;
    private String description;
    private String status;

    // Construtor vazio para JPA
    protected ShowRequest() {
    }

    // Construtor completo
    public ShowRequest(Customer customer, String description, int numberDrones, String duration, String place, String time) {
        this.customer = customer;
        this.description = description;
        this.numberDrones = numberDrones;
        this.duration = duration;
        this.place = place;
        this.time = time;
    }


    // Getters
    public Customer customer() {
        return customer;
    }

    public Long id() {
        return id;
    }

    public String place() {
        return place;
    }

    public String time() {
        return time;
    }

    public int numberDrones() {
        return numberDrones;
    }

    public String duration() {
        return duration;
    }

    public String description() {
        return description;
    }

    public String status() {
        return status;
    }

    // Setters

    public void updatePlace(String place) {
        this.place = place;
    }

    public void updateDescription(String description) {
        this.description = description;
    }

    public void updateNumberDrones(int numberDrones) {
        this.numberDrones = numberDrones;
    }

    public void updateStatus(String status) {
        this.status = status;
    }

    public void updateTime(String time) {
        this.time = time;
    }

    public void updateDuration(String duration) {
        this.duration = duration;
    }


    @Override
    public String toString() {
        return String.format("ShowRequest{id=%d, place='%s', time='%s', numberDrones=%d, duration='%s', description='%s', status='%s'}",
                id, place, time, numberDrones, duration, description, status);
    }

    @Override
    public boolean sameAs(Object other) {
        return false;
    }

    @Override
    public Long identity() {
        return 0L;
    }
}