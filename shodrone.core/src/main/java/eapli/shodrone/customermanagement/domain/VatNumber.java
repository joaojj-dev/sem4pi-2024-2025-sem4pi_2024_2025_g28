package eapli.shodrone.customermanagement.domain;

import jakarta.persistence.Embeddable;

@Embeddable
public class VatNumber {
    private String value;

    protected VatNumber() {}

    public VatNumber(String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }
}