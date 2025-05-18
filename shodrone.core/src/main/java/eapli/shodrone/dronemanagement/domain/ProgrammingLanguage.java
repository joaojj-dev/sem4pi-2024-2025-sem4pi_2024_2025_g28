package eapli.shodrone.dronemanagement.domain;

import jakarta.persistence.Embeddable;

@Embeddable
public class ProgrammingLanguage {

    private final String programmingLanguage;

    public ProgrammingLanguage(String programmingLanguage) {
        if (programmingLanguage == null) {
            throw new IllegalArgumentException("Programming language cannot be null");
        }
        if (programmingLanguage.isEmpty()) {
            throw new IllegalArgumentException("Programming language cannot be empty");
        }
        this.programmingLanguage = programmingLanguage;
    }

    public ProgrammingLanguage() {
        programmingLanguage = "Empty";
    }

    @Override
    public String toString() {
        return programmingLanguage;
    }
}
