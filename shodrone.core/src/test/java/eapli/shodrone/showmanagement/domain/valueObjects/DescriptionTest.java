package eapli.shodrone.showmanagement.domain.valueObjects;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DescriptionTest {
    @Test
    public void testValidDescription() {
        Description description = new Description("Special TDD show");
        assertEquals("Special TDD show", description.value());
    }

    @Test
    public void testInvalidDescription() {
        assertThrows(IllegalArgumentException.class, () -> new Description(""));
    }
}
