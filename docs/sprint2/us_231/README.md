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
    private SystemUser userTemplate() {
        PasswordPolicy policy = new TemplatePasswordPolicy();
        PasswordEncoder encoder = new TemplatePasswordEncoder();
        return new SystemUserBuilder(policy, encoder)
                .withUsername("user1")
                .withPassword("Password1")
                .withName("User", "Test")
                .withEmail("user@test.com")
                .build();
    }

    private Customer customerTemplate() {
        return new Customer(
                Designation.valueOf("customer n1"),
                new VatNumber("123456789"),
                new Address("Test Street", "4000-000"),
                CustomerStatus.valueOf("CREATED"),
                new PhoneNumber("962345678")
        );
    }

    @Test
    void testValidFigureCreationPublic() {
        Category cat = new Category("cat");
        Description desc = new Description("desc");
        Code code = new Code("c1");
        SystemUser user = userTemplate();
        Figure f = new Figure(cat, desc, code, "v1", true, null, user);
        assertEquals("cat", f.categoryName());
        assertEquals(desc, f.description());
        assertEquals(code, f.code());
        assertEquals("v1", f.version());
        assertTrue(f.isPublic());
        assertNull(f.customer());
        assertEquals(user, f.createdBy());
    }

    @Test
    void testValidFigureCreationPrivate() {
        Category cat = new Category("cat");
        Description desc = new Description("desc");
        Code code = new Code("c1");
        SystemUser user = userTemplate();
        Customer customer = customerTemplate();
        Figure f = new Figure(cat, desc, code, "v1", false, customer, user);
        assertEquals("cat", f.categoryName());
        assertEquals(desc, f.description());
        assertEquals(code, f.code());
        assertEquals("v1", f.version());
        assertFalse(f.isPublic());
        assertEquals(customer, f.customer());
        assertEquals(user, f.createdBy());
    }

    @Test
    void testSetAndIsPublic() {
        Category cat = new Category("cat");
        SystemUser user = userTemplate();
        Customer customer = customerTemplate();
        Figure f = new Figure(cat, new Description("desc"), new Code("c1"), "v1", false, customer, user);
        f.setPublic(true);
        assertTrue(f.isPublic());
        f.setPublic(false);
        assertFalse(f.isPublic());
    }

    @Test
    void testEqualsAndHashCode() {
        Category cat = new Category("cat");
        SystemUser user = userTemplate();
        Customer customer = customerTemplate();
        Figure f1 = new Figure(cat, new Description("desc"), new Code("c1"), "v1", false, customer, user);
        Figure f2 = f1;
        assertEquals(f1, f2);
        assertEquals(f1.hashCode(), f2.hashCode());
    }

    @Test
    void testFigureCreationWithNullArgumentsThrows() {
        Category cat = new Category("cat");
        Description desc = new Description("desc");
        Code code = new Code("c1");
        SystemUser user = userTemplate();
        assertThrows(IllegalArgumentException.class, () -> new Figure(null, desc, code, "v1", true, null, user));
        assertThrows(IllegalArgumentException.class, () -> new Figure(cat, null, code, "v1", true, null, user));
        assertThrows(IllegalArgumentException.class, () -> new Figure(cat, desc, null, "v1", true, null, user));
        assertThrows(IllegalArgumentException.class, () -> new Figure(cat, desc, code, null, true, null, user));
        assertThrows(IllegalArgumentException.class, () -> new Figure(cat, desc, code, "v1", true, null, null));
        assertThrows(IllegalArgumentException.class, () -> new Figure(cat, desc, code, "v1", false, null, user));
    }
}
```