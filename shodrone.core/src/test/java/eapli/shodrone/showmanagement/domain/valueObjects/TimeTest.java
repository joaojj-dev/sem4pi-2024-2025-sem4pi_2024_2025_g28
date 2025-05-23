package eapli.shodrone.showmanagement.domain.valueObjects;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TimeTest {

    @Test
    public void testValidTime() {
        Time time = new Time(12, 30);
        assertEquals("12h:30min", time.toString());
    }

    @Test
    public void testInvalidTime() {
        assertThrows(IllegalArgumentException.class, () -> new Time(25, 30)); // Hora inválida
        assertThrows(IllegalArgumentException.class, () -> new Time(12, 60)); // Minuto inválido
    }

    @Test
    public void testEquality() {
        Time time1 = new Time(12, 30);
        Time time2 = new Time(12, 30);
        assertEquals(time1, time2);
    }

    @Test
    public void testInequality() {
        Time time1 = new Time(12, 30);
        Time time2 = new Time(13, 45);
        assertNotEquals(time1, time2);
    }
}