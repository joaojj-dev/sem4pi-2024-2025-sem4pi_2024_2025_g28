# US231 - Figure Catalogue
=======================================

# 1. Requirements

US231 - As CRM Collaborator, I want to list all acƟve public figures in the catalogue so that I can select them during the design of a show request proposal.

### 1.1 Specifications and feedback from client

> **Question:** Boa tarde, Na US 231, lê-se: "As CRM Collaborator, I want to list all public figures in the catalogue so that I can select them during a show request proposal", o que dá a entender que o catálogo inclui tanto figuras públicas como exclusivas. 
> No entanto, na US 233, está escrito: "As Show designer I want to add a figure to the public catalogue", o que sugere que existem diferentes catálogos. 
> Com base nestas duas User Stories, tenho as seguintes dúvidas: 
>1. Quantos catálogos existem? Há apenas um catálogo que inclui tanto figuras públicas como exclusivas, ou existem catálogos separados (um para figuras públicas e outro para figuras exclusivas)? 
>2. Todas as figuras precisam de estar no(s) catálogo(s)? Ou é possível que algumas figuras existam fora do(s) catálogo(s)? Cumprimentos, Rafael
>
> 
> **Answer:** Boa tarde, Onde ouviu falar que poderia haver vários catálogos?! Sabe que pode filtrar informação...
Quando uma figura é criada ela é acrescentada ao "catálogo" de figuras da ShowDrone. Não há figuras no éter. Cumprimentos, Angelo Martins


# 2. Analysis

## 2.1 Excerpt from Domain Model

![Domain Model](svg/US231-DM.svg)

# 3. Design

For this User Story, it was decided not to create any diagrams related to Design because they did not add relevant 
value beyond the implemented code, which was implemented to list a set of Figures.

## 3.2. Tests

```java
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
```