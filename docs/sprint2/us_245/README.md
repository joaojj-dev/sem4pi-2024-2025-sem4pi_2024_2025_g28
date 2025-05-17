# US245 - Add figure category

\=======================================

# 1. Requirements

US245 Add figure category - As a Show Designer, I want to add a figure category to the figure category catalogue.
 The category name must be unique (not case sensitive).
### 1.1 Specifications and feedback from client

> **Question:** "Um nome, uma descrição e um status são suficientes?"

> **Answer:** Quando se activa/desactiva qualquer coisa convém guardar a data da alteração. Isso permite fazer pesquisas no passado com os estados válidos à data. Claro que andar a ativar e desativar várias vezes obrigaria a manter uma lista de estados e complica um bocado. Mas guardar pelo menos a data de criação e a última alteração de estado parece-me essencial.
> Cumprimentos,
> Angelo Martins

# 2. Analysis

## 2.1 Excerpt from Domain Model

![Domain Model](svg/US246-DM.svg)

# 3. Design

## 3.1. Rationale

## 3.1.1 System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US246-SSD.svg)

## 3.2. Tests


```java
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
```

