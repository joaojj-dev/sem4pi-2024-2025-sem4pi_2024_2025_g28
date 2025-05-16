package eapli.shodrone.dronemanagement.domain;

public class ProgrammingLanguage {

    private final String programmingLanguage;

    ProgrammingLanguage(String programmingLanguage) {
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public String toString() {
        return programmingLanguage;
    }
}
