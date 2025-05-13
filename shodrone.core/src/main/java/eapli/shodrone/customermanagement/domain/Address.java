package eapli.shodrone.customermanagement.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import eapli.framework.strings.util.StringPredicates;
import jakarta.persistence.Embeddable;
import eapli.framework.domain.model.ValueObject;
import javax.xml.bind.annotation.XmlElement;
import java.io.Serializable;
import java.util.regex.Pattern;


@Embeddable
public class Address implements ValueObject, Serializable {

    private static final long serialVersionUID = 1L;
    @XmlElement
    @JsonProperty
    public String street;
    @XmlElement
    @JsonProperty
    public String zipCode;
    public Address(final String street, String zipCode) {

        if (StringPredicates.isNullOrEmpty(street) || StringPredicates.isNullOrEmpty(zipCode)) {
            throw new IllegalArgumentException("All fields should be filled");
        }

        if (!isValidZipCode(zipCode)) {
            throw new IllegalArgumentException("Invalid zip code - it should be in the format 1234-567");
        }

        this.street = street;
        this.zipCode = zipCode;

    }

    protected Address() {}

    private boolean isValidZipCode(String zipCode) {
        String regex = "^\\d{4}-\\d{3}$";
        return Pattern.matches(regex, zipCode);
    }

    public String street() {
        return this.street;
    }

    public String zipCode() {
        return this.zipCode;
    }

    public static Address valueOf(final String street, final String zipCode) {
        return new Address(street, zipCode);
    }

    public String toString() {
        return "Address:" +
                "\n  Street: '" + street + '\'' +
                "\n  Zip Code: '" + zipCode + '\'';
    }

}
