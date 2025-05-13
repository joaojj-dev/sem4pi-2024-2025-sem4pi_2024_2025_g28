package eapli.shodrone.customermanagement.domain;

import jakarta.persistence.Embeddable;

@Embeddable
public class PhoneNumber {
    private String number;

    protected PhoneNumber() {}

    public PhoneNumber(String number) {
        this.number = number;
    }

    public String number() {
        return number;
    }
}
