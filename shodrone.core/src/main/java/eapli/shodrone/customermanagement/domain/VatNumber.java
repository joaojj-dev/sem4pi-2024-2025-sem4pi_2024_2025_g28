package eapli.shodrone.customermanagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.regex.Pattern;

@Embeddable
public class VatNumber implements ValueObject, Serializable, Comparable<VatNumber> {

    private static final long serialVersionUID = 1L;

    private static final Pattern VALID_NUMBER_REGEX = Pattern.compile("^\\d{9}$");
    private String vatNumber;

    public VatNumber(final String vatNumber) {
        Preconditions.nonEmpty((vatNumber), "Phone number should not be null or empty");
        Preconditions.matches(VALID_NUMBER_REGEX, vatNumber, "Invalid Number: " + vatNumber);
        this.vatNumber = vatNumber;
    }

    protected VatNumber() {
        vatNumber = null;
    }

    public static VatNumber valueOf(final String vatNumber) {
        return new VatNumber(vatNumber);
    }

    @Override
    public String toString() {
        return vatNumber;
    }

    @Override
    public int compareTo(VatNumber o) {

        Preconditions.ensure(o != null, "Cannot compare with a null VatNumber");

        return this.vatNumber.compareTo(o.vatNumber);
    }
}