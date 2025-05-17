package eapli.shodrone.figuremanagement.domain;

import eapli.shodrone.customermanagement.domain.Customer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FigureTest {
    @Test
    void testValidFigureCreation() {
        Category cat = new Category("cat");
        Description desc = new Description("desc");
        Code code = new Code("c1");
        Figure f = new Figure(cat, desc, code, "v1", true, null);
        assertEquals("cat", f.categoryName());
        assertEquals(desc, f.description());
        assertEquals(code, f.code());
        assertEquals("v1", f.version());
        assertTrue(f.isPublic());
        assertNull(f.customer());
    }

    @Test
    void testSetAndIsPublic() {
        Category cat = new Category("cat");
        Figure f = new Figure(cat, new Description("desc"), new Code("c1"), "v1", false, null);
        f.setPublic(true);
        assertTrue(f.isPublic());
        f.setPublic(false);
        assertFalse(f.isPublic());
    }

    @Test
    void testEqualsAndHashCode() {
        Category cat = new Category("cat");
        Figure f1 = new Figure(cat, new Description("desc"), new Code("c1"), "v1", true, null);
        Figure f2 = f1;
        assertEquals(f1, f2);
        assertEquals(f1.hashCode(), f2.hashCode());
    }

    @Test
    void testFigureCreationWithNullArgumentsThrows() {
        Category cat = new Category("cat");
        Description desc = new Description("desc");
        Code code = new Code("c1");
        assertThrows(IllegalArgumentException.class, () -> new Figure(null, desc, code, "v1", true, null));
        assertThrows(IllegalArgumentException.class, () -> new Figure(cat, null, code, "v1", true, null));
        assertThrows(IllegalArgumentException.class, () -> new Figure(cat, desc, null, "v1", true, null));
        assertThrows(IllegalArgumentException.class, () -> new Figure(cat, desc, code, null, true, null));
    }
}