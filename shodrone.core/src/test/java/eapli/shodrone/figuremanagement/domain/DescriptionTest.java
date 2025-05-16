package eapli.shodrone.figuremanagement.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DescriptionTest {
    @Test
    void testValidDescription() {
        Description d = new Description("desc");
        assertEquals("desc", d.description());
    }

    @Test
    void testInvalidDescriptionThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Description(""));
        assertThrows(IllegalArgumentException.class, () -> new Description(null));
    }

    @Test
    void testEqualsAndHashCode() {
        Description d1 = new Description("abc");
        Description d2 = new Description("abc");
        assertEquals(d1, d2);
        assertEquals(d1.hashCode(), d2.hashCode());
    }

    @Test
    void testToString() {
        Description d = new Description("desc");
        assertEquals("desc", d.toString());
    }

    @Test
    void testDifferentDescriptionsNotEqual() {
        Description d1 = new Description("desc1");
        Description d2 = new Description("desc2");
        assertNotEquals(d1, d2);
    }

    @Test
    void testDescriptionWithOnlySpacesThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Description("   "));
    }
}