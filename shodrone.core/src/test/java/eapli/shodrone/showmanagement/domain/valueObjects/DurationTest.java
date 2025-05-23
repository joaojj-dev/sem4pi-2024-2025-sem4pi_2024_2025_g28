package eapli.shodrone.showmanagement.domain.valueObjects;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DurationTest {

    @Test
    public void testValidDuration() {
        Duration duration = new Duration(1, 30); // 1 hora e 30 minutos
        assertEquals("1h:30min", duration.toString());
    }

    @Test
    public void testInvalidDuration() {
        assertThrows(IllegalArgumentException.class, () -> new Duration(1, 60)); // Minutos inválidos
        assertThrows(IllegalArgumentException.class, () -> new Duration(-1, 30)); // Horas inválidas
    }

    @Test
    public void testEquality() {
        Duration duration1 = new Duration(1, 30);
        Duration duration2 = new Duration(1, 30);
        assertEquals(duration1, duration2);
    }

    @Test
    public void testInequality() {
        Duration duration1 = new Duration(1, 30);
        Duration duration2 = new Duration(2, 15);
        assertNotEquals(duration1, duration2);
    }
}