package eapli.shodrone.customermanagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;

@Embeddable
public class PhoneNumber implements ValueObject, Serializable, Comparable<PhoneNumber> {

    private static final long serialVersionUID = 1L;

    private static final String PHONE_NUMBER_REGEX = "^\\d{9}$";
    private static final Set<String> VALID_NUMBER_INITIALS = Set.of("91", "92", "93", "96");

    private final String phoneNumber;

    public PhoneNumber(final String phoneNumber) {
        validatePhoneNumber(phoneNumber);
        this.phoneNumber = phoneNumber;
    }

    protected PhoneNumber() {
        phoneNumber = null;
    }

    public static PhoneNumber valueOf(final String phoneNumber) {
        return new PhoneNumber(phoneNumber);
    }

    public String number() {
        return phoneNumber;
    }

    private void validatePhoneNumber(String number) {
        Preconditions.nonNull(number, "Phone number cannot be null.");
        Preconditions.nonEmpty(number, "Phone number cannot be empty.");
        Preconditions.matches(Pattern.compile(PHONE_NUMBER_REGEX), number, "Invalid phone number format. Must be 9 digits.");

        String initialDigits = number.substring(0, 2);
        if (!VALID_NUMBER_INITIALS.contains(initialDigits)) {
            throw new IllegalArgumentException("Invalid phone number. Must start with 91, 92, 93, or 96.");
        }
    }

    @Override
    public int compareTo(PhoneNumber other) {
        return this.phoneNumber.compareTo(other.phoneNumber);
    }

    @Override
    public String toString() {
        return phoneNumber;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PhoneNumber)) return false;
        PhoneNumber that = (PhoneNumber) o;
        return Objects.equals(phoneNumber, that.phoneNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(phoneNumber);
    }

}
