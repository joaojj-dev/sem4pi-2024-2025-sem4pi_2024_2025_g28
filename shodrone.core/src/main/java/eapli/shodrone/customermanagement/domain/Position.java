package eapli.shodrone.customermanagement.domain;

import jakarta.persistence.Embeddable;

@Embeddable
public class Position {
    private String role;

    public Position(String role) {
        this.role = role;
    }

    public Position() {

    }
}
