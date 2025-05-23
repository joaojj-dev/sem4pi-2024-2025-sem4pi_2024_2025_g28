package eapli.shodrone.showmanagement.domain.valueObjects;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DateTest {

    @Test
    public void testValidDate() {
        Date date = new Date(23, 5, 2025);
        assertEquals("23-05-2025", date.toString());
    }

    @Test
    public void testInvalidDate() {
        assertThrows(IllegalArgumentException.class, () -> new Date(32, 5, 2025)); // Dia inválido
        assertThrows(IllegalArgumentException.class, () -> new Date(29, 2, 2023)); // Ano não bissexto
        assertThrows(IllegalArgumentException.class, () -> new Date(23, 13, 2025)); // Mês inválido
    }

    @Test
    public void testEquality() {
        Date date1 = new Date(23, 5, 2025);
        Date date2 = new Date(23, 5, 2025);
        assertEquals(date1, date2);
    }

    @Test
    public void testInequality() {
        Date date1 = new Date(23, 5, 2025);
        Date date2 = new Date(24, 5, 2025);
        assertNotEquals(date1, date2);
    }
}