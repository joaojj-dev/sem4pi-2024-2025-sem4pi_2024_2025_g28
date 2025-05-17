package eapli.shodrone.figuremanagement.domain;

// VersionTest.java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VersionTest {
    @Test
    void testValidVersion() {
        Version v = new Version("v1");
        assertEquals("v1", v.version());
    }

    @Test
    void testInvalidVersionThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Version(""));
        assertThrows(IllegalArgumentException.class, () -> new Version(null));
    }

    @Test
    void testEqualsAndHashCode() {
        Version v1 = new Version("v1");
        Version v2 = new Version("v1");
        assertEquals(v1, v2);
        assertEquals(v1.hashCode(), v2.hashCode());
    }

    @Test
    void testToString() {
        Version v = new Version("v1");
        assertEquals("v1", v.toString());
    }

    @Test
    void testDifferentVersionsNotEqual() {
        Version v1 = new Version("v1");
        Version v2 = new Version("v2");
        assertNotEquals(v1, v2);
    }

    @Test
    void testVersionWithOnlySpacesThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Version("   "));
    }
}