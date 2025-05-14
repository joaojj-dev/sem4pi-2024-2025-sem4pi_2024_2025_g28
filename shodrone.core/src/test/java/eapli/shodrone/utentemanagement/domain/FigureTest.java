package eapli.shodrone.utentemanagement.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

class FigureTest {

  /*  @Test
    void shouldCreateFigureWithValidData() {
        Figure figure = new Figure("Category1", "Description1", List.of("keyword1"), true, "active");

        assertEquals("Category1", figure.getCategory());
        assertEquals("Description1", figure.getDescription());
        assertEquals(List.of("keyword1"), figure.getKeywords());
        assertTrue(figure.isPublic());
        assertEquals("active", figure.getStatus());
    }

    @Test
    void shouldUpdateCategory() {
        Figure figure = new Figure("Category1", "Description1", List.of("keyword1"), true, "active");
        figure.setCategory("UpdatedCategory");

        assertEquals("UpdatedCategory", figure.getCategory());
    }

    @Test
    void shouldUpdateStatus() {
        Figure figure = new Figure("Category1", "Description1", List.of("keyword1"), true, "active");
        figure.setStatus("decommissioned");

        assertEquals("decommissioned", figure.getStatus());
    }

    /*@Test
    void shouldTestEquality() {
        Figure figure1 = new Figure("Category1", "Description1", List.of("keyword1"), true, "active");
        Figure figure2 = new Figure("Category1", "Description1", List.of("keyword1"), true, "active");

        assertNotEquals(figure1, figure2); // `code` é único
    }*/
}