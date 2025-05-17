# US233 - Add Figure to the Catalogue
=======================================

# 1. Requirements

US233 - As Show designer I want to add a figure to the public catalogue. Figures are classified with a category and a set of keywords. If a figure is custom-made to a customer’s
request it is not public and can only be used in shows for that customer.

### 1.1 Specifications and feedback from client

> **Question:** 1- When describing a figure, should we consider the list of keywords as the figure's description, or is the figure's description referring to something else ? 
> 2- For the "add a figure to the public catalogue" feature, can it be possible to add a new version of an existing figure to the public catalogue too?
>
>
> **Answer:** Dear Gabriela, 1. No. Description and keywords are different things. 2. Of course. All figures can be added to the catalogue.
Best regards, Angelo Martins

> **Question:** Boa tarde, Questão 1: Quando numa proposta há uma nova figura, esta é enviada para o Show Designer que a cria e submete no sistema. Se esta imagem for "pública" deve ser automaticamente adicionada ao catálogo após a sua submissão? 
> Questão 2: Na US 233 "As Show designer I want to add a figure to the public catalogue." Em alguma situação, as figuras "privadas" podem aparecer no catálogo? 
> Questão 3: Que informações tem um proposal template e o que diferente um template do outro? Sempre que o CRM collaborator cria uma proposta é obrigado a escolher um template antes?
>
>
> **Answer:** Bom dia, 1. Todas as figuras devem ser adicionadas ao catálogo, independentemente de serem públicas ou não. 2. Claro, mas só podem ser usadas em "proposals" do cliente que tem direitos de reserva sobre elas. 3. Acho que está claro que uma proposta é baseada numa template. Criar uma proposta sem escolher a template não faz sentido. 
> Cumprimentos, Angelo Martins


> **Question:** Boa noite, Gostaria de saber se ao adicionar uma figura ao catálogo, têm que ser logo adicionados os campos todos no momento do registo, ou se por exemplo o código DSL da figura e da versão podem ser adicionados posteriormente. Obrigado André Azevedo
>
> **Answer:** Bom dia, Não há user stories sobre a criação de figuras em estado "incompleto". Cumprimentos, Angelo Martins


# 2. Analysis

## 2.1 Excerpt from Domain Model

![Domain Model](svg/US233-DM.svg)

## 2.2 System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US233-SSD.svg)


# 3. Design

## 3.1 Sequence Diagram

![Sequence Diagram](svg/US233-SD.svg)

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