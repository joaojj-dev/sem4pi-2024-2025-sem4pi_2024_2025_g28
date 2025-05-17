package eapli.shodrone.figuremanagement.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CodeTest {
    @Test
    void testValidCode() {
        Code code = new Code("abc123");
        assertEquals("abc123", code.code());
    }

    @Test
    void testInvalidCodeThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Code(""));
        assertThrows(IllegalArgumentException.class, () -> new Code(null));
    }

    @Test
    void testEqualsAndHashCode() {
        Code c1 = new Code("xpto");
        Code c2 = new Code("xpto");
        assertEquals(c1, c2);
        assertEquals(c1.hashCode(), c2.hashCode());
    }

    @Test
    void testToString() {
        Code code = new Code("abc");
        assertEquals("abc", code.toString());
    }

    @Test
    void testDifferentCodesNotEqual() {
        Code c1 = new Code("abc");
        Code c2 = new Code("def");
        assertNotEquals(c1, c2);
    }

    @Test
    void testCodeWithOnlySpacesThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Code("   "));
    }
}