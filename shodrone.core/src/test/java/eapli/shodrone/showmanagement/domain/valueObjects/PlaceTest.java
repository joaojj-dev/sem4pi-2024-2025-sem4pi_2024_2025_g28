package eapli.shodrone.showmanagement.domain.valueObjects;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlaceTest {
    @Test
    public void testValidPlace() {
        Place place = new Place("ISEP");
        assertEquals("ISEP", place.value());
    }

    @Test
    public void testInvalidPlace() {
        assertThrows(IllegalArgumentException.class, () -> new Place(" "));
    }
}
