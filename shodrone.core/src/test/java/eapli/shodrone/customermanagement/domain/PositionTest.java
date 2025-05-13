package eapli.shodrone.customermanagement.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Test
    void ensureValidPositionIsCreated() {
        Position position = new Position("Manager");
        assertEquals("Manager", position.role());
    }

    @Test
    void ensureInvalidPositionThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Position(""));
        assertThrows(IllegalArgumentException.class, () -> new Position(null));
    }
}