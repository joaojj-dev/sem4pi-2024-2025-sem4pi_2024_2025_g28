package eapli.shodrone.showmanagement.domain.valueObjects;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NumberDronesTest {
    @Test
    public void testValidNumber() {
        NumberDrones number = new NumberDrones(5);
        assertEquals(5, number.numberDrones());
    }

    @Test
    public void testNegativeNumber() {
        assertThrows(IllegalArgumentException.class, () -> new NumberDrones(-1));
    }
}
