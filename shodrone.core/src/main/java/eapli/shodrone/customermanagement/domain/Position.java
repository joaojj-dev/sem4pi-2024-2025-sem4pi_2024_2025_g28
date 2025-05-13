package eapli.shodrone.customermanagement.domain;

public class Position {
    private final String role;

    public Position(String role) {
        if (role == null || role.isBlank()) {
            throw new IllegalArgumentException("Role cannot be null or blank");
        }
        this.role = role;
    }

    public String role() {
        return role;
    }
}