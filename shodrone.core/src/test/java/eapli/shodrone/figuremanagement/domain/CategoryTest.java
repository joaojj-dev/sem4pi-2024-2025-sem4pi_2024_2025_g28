package eapli.shodrone.figuremanagement.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CategoryTest {

    @Test
    void validCategoryCreation() {
        Category category = new Category("Electronics");
        assertEquals("Electronics", category.name());
        assertFalse(category.status(), "Status should be false by default");
    }

    @Test
    void emptyNameThrowsException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> new Category("   "));
        assertTrue(exception.getMessage().contains("Category name cannot be empty"));
    }

    /*@Test
    void setNameWithValidName() {
        Category category = new Category("Home");
        category.setName("Garden");
        assertEquals("Garden", category.name());
    }


    @Test
    void setNameWithEmptyThrowsException() {
        Category category = new Category("Home");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> category.setName("  "));
        assertTrue(exception.getMessage().contains("Category name cannot be empty"));
    }*/

    @Test
    void setStatusWorksCorrectly() {
        Category category = new Category("Home");
        assertFalse(category.status());
        category.setStatus(true);
        assertTrue(category.status());
    }

    @Test
    void identityReturnsName() {
        Category category = new Category("Books");
        assertEquals("Books", category.identity());
    }

    @Test
    void toStringIncludesNameAndStatus() {
        Category category = new Category("Office");
        String expected = "Category: " +
                "\n  Name: 'Office'" +
                "\n  Status: false";
        assertEquals(expected, category.toString());
    }

    @Test
    void categoriesWithSameNameAreEqual() {
        Category cat1 = new Category("Games");
        Category cat2 = new Category("Games");
        assertEquals(cat1, cat2);
        assertTrue(cat1.sameAs(cat2));
    }

    @Test
    void categoriesWithDifferentNamesAreNotEqual() {
        Category cat1 = new Category("A");
        Category cat2 = new Category("B");
        assertNotEquals(cat1, cat2);
        assertFalse(cat1.sameAs(cat2));
    }
}
