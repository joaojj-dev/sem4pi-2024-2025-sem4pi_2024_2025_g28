package eapli.shodrone.showmanagement.domain.valueObjects;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlaceTest {
    @Test
    public void testValidPlace() {
        Place p = new Place("ISEP");
        assertEquals("ISEP", p.place());
    }

    @Test
    public void testInvalidPlace() {
        assertThrows(IllegalArgumentException.class, () -> new Place(" "));
    }
}
