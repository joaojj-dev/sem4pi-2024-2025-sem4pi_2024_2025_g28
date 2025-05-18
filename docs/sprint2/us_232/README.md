# US232 - Search Figure Catalogue
=======================================

# 1. Requirements

US232 - As CRM Collaborator, I want to search the figure catalogue by category and/or keyword. The search should ignore accents and shouldn’t be case sensitive.

### 1.1 Specifications and feedback from client

> **Question:** Boa noite cliente, "US 232 Search Figure catalogue As CRM Collaborator, I want to search the figure catalogue by category and/or keyword."- Podemos considerar que o conceito "Category" existem em um "catalogo", podendo assim ser selecionadas?- No que toca a "Keyword", estas podem ser livres, ou seja, é um valor introduzido pelo utilizador?
Cumprimentos, Grupo 41
>
> **Answer:** Boa tarde, 1. Sim 2. Sim. A comparação não deve ser case sensitive e deve ignorar acentos. Cumprimentos, Angelo Martins

> **Question:** Boa tarde, Na US232, é pedido a pesquisa no catálogo de figuras. A minha pergunta é se o cliente apenas quer que sejam apresentadas as figuras públicas ou também as exclusivas, por exemplo com o nome do customer nesse caso. Obrigado,
Diogo Pereira
>
> **Answer:** Bom dia, Pode mostrar todas, claro que assinalando as que são exclusivas. Cumprimentos, Angelo Martins

# 2. Analysis

## 2.1 Excerpt from Domain Model

![Domain Model](svg/US232-DM.svg)

## 2.2 System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US232-SSD.svg)

# 3. Design

## 3.1 Sequence Diagram (SD)

![Sequence Diagram](svg/US232-SD.svg)

## 3.2 Tests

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