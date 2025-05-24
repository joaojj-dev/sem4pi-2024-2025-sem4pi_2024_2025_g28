package eapli.shodrone.showmanagement.domain.valueObjects;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DescriptionTest {
    @Test
    public void testValidDescription() {
        Description des = new Description("Special TDD show");
        assertEquals("Special TDD show", des.description());
    }

    @Test
    public void testInvalidDescription() {
        assertThrows(IllegalArgumentException.class, () -> new Description(""));
    }
}
