package eapli.shodrone.dronemanagement.domain;

import jakarta.persistence.Embeddable;

@Embeddable
public class ProgrammingLanguage {

    private final String programmingLanguage;

    public ProgrammingLanguage(String programmingLanguage) {
        this.programmingLanguage = programmingLanguage;
    }

    public ProgrammingLanguage() {
        programmingLanguage = "";
    }

    @Override
    public String toString() {
        return programmingLanguage;
    }
}
