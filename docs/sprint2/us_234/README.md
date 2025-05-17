# US234 - Decommission Figure
=======================================

# 1. Requirements

US234 - As CRM Manager, I want to decommission a figure from the catalogue so that it will not be used anymore.

### 1.1 Specifications and feedback from client

> **Question:** Boa tarde, Uma figura que foi "decommissioned" pode ser "reativada"? Cumprimentos, Grupo 41
>
> **Answer:** Boa tarde, Isso é relevante para o projeto? Cumprimentos, Angelo Martins

> **Question:** Boa noite, Ao descomissionar uma figura, que informação deve ser guardada? Data, motivo? Algo mais? É importante ter acesso a uma lista de figuras descomissionadas? Obrigado André Azevedo
>
> **Answer:** Bom dia, 1. A data em que foi desactivada é importante. Não estou a ver mais nada. 2. Não há user stories nesse sentido, pois não? Cumprimentos, Angelo Martins

> **Question:** Bom dia, noutra pergunta o cliente esclareceu que é possível desativar certas versões de uma figura. A US234, com descomissionamento de uma figura, 
> refere-se à desativação de apenas uma versão da figura ou da figura em si, incluindo todas as suas versões?
>
> **Answer:** Bom dia, Apenas uma versão. O que interessa realmente são as versões das figuras. São elas que são usadas nas propostas. A existência da figura é 
> basicamente uma forma de catalogar figuras. Cumprimentos, Angelo Martins

# 2. Analysis

## 2.1 Excerpt from Domain Model

![Domain Model](svg/US234-DM.svg)

# 3. Design

For this User Story, it was decided not to create any diagrams related to Design because they did not add relevant
value beyond the implemented code, which was implemented to decommission a Figure.

## 3.1 Tests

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