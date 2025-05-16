package eapli.shodrone.figuremanagement.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FigureTest {
    @Test
    void testValidFigureCreation() {
        Category cat = new Category("cat");
        Description desc = new Description("desc");
        Code code = new Code("c1");
        Figure f = new Figure(cat, desc, code, "v1");
        assertEquals("cat", f.categoryName());
        assertEquals(desc, f.description());
        assertEquals(code, f.code());
        assertEquals("v1", f.version());
    }

    @Test
    void testSetAndIsPublic() {
        Category cat = new Category("cat");
        Figure f = new Figure(cat, new Description("desc"), new Code("c1"), "v1");
        f.setPublic(true);
        assertTrue(f.isPublic());
        f.setPublic(false);
        assertFalse(f.isPublic());
    }

    @Test
    void testEqualsAndHashCode() {
        Category cat = new Category("cat");
        Figure f1 = new Figure(cat, new Description("desc"), new Code("c1"), "v1");
        Figure f2 = f1;
        assertEquals(f1, f2);
        assertEquals(f1.hashCode(), f2.hashCode());
    }

    @Test
    void testFigureCreationWithNullArgumentsThrows() {
        Category cat = new Category("cat");
        Description desc = new Description("desc");
        Code code = new Code("c1");
        assertThrows(IllegalArgumentException.class, () -> new Figure(null, desc, code, "v1"));
        assertThrows(IllegalArgumentException.class, () -> new Figure(cat, null, code, "v1"));
        assertThrows(IllegalArgumentException.class, () -> new Figure(cat, desc, null, "v1"));
        assertThrows(IllegalArgumentException.class, () -> new Figure(cat, desc, code, null));
    }
}