# US318 - Templates for show proposals
=======================================

# 1. Requirements

US318 - As CRM Manager, I want to be able to configure the template that formats the document to be sent to the customer. 
The plugin used to validate the proposal document must be previously registered in the system.

### 1.1 Specifications and feedback from client

> **Question:** Boa tarde, De que forma o CRM Manager pretende configurar um novo template? Através da submissão de um ficheiro de texto 
> com o novo template ou preencher diretamente em console? Obrigado
>
> **Answer:** Bom dia, A template de uma Show Proposal é um ficheiro de texto. Cumprimentos, Angelo Martins

> **Question:** Boa tarde, "As CRM Manager, I want to be able to configure the template that formats the document to be sent to the customer. 
> The plugin used to validate the proposal template must be previously registered in the system." Relativamente a esta US, o template 
> que está a ser referido é o mesmo usado num show proposal? E o plugin referido é o criado na US347? Cumprimentos.
>
> **Answer:** Bom dia, Estamos a falar da template de show proposal. Não creio que a US347 aborde a criação de plugins. 
> Aborda a geração do documento da proposta e a respetiva validação. Cumprimentos, Angelo Martins

> **Question:** Como CRM Manager, quero poder configurar o template que formata o documento a ser enviado ao cliente. 
> O plugin usado para validar o template da proposta deve estar previamente registado no sistema. Com isto, acredito que seja necessário 
> validar o template quando configurado. Que tipo de validações seria expectável fazer?
>
> **Answer:** Bom dia, Espero que a atualização do documento de requisitos tenha esclarecido a dúvida. Ao criar uma template de documento 
> da proposta será necessário registar o respetivo plugin de verificação. Este será usado para [gerar(?) e] validar a proposta na US347. 
> Como cliente, não devia dizer isto. Mas note-se que o código de geração da proposta é específico de uma dada template. Vamos ter garantidamente
> mais documentos diferentes no futuro. Temos aqui um caso típico do padrão Protected Variation. Espero sinceramente que ninguém se lembre de 
> fazer um código único [canivete Suíço] para gerar qualquer documento de proposta. Além de não ser possível, seria mau demais. Cumprimentos, Angelo Martins

> **Question:** Boa tarde caro Professor, Utilizando o enunciado para dar contexto à nossa questão: "As CRM Manager, I want to be able to configure the 
> template that formats the document to be sent to the customer. The plugin used to validate the proposal document must be previously registered in the system."
> É necessário implementar regras para validar o conteúdo de uma template? No caso de existir um campo desconhecido no template qual pretende que seja o 
> comportamento do sistema? Boa tarde e Muito Obrigado, Grupo 88
>
> **Answer:** Bom dia, Devo ficar com a ideia que o senhor quer validar uma nova template? Quer dizer que o CRM Manager cria uma nova template de proposta 
> e esta é verificada pelo sistema? Como? Quais são as regras? Cumprimentos, Angelo Martins

> **Question:** Boa tarde, Os templates disponibilizados até agora estão em formato .txt, o que acredito ter sido apenas por simplicidade. 
> No entanto, gostaria de confirmar se, no sistema, podemos utilizar a extensão do ficheiro como forma de identificar o tipo de template e, 
> consequentemente, o plugin de validação associado. Esta abordagem seria válida, ou há outra forma preferencial de distinguir os templates e os 
> respetivos plugins? Cumprimentos, Diogo Amorim
>
> **Answer:** Boa tarde, Não pode usar a extensão, que isso teria outro tipo de implicações. Tem o nome do ficheiro, não percebo a necessidade 
> de adulterar a extensão. Cumprimentos, Angelo Martins

# 2. Analysis

## 2.1 Excerpt from Domain Model

![Domain Model](svg/US318-DM.svg)

## 2.2 System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US318-SSD.svg)


# 3. Design

## 3.1 Sequence Diagram

![Sequence Diagram](svg/US318-SD.svg)

## 3.2 Tests
### Unit Tests
```java
class ProposalTemplateTest {

    @Test
    void shouldCreateValidProposalTemplate() {
        String validContent = "This is a valid template.";
        ProposalTemplate template = new ProposalTemplate(validContent);
        assertNotNull(template);
        assertEquals(validContent, template.content());
    }

    @Test
    void shouldThrowExceptionWhenContentIsNull() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new ProposalTemplate(null);
        });
        assertEquals("Proposal Template cannot be null or empty.", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenContentIsBlank() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new ProposalTemplate("   ");
        });
        assertEquals("Proposal Template cannot be null or empty.", exception.getMessage());
    }

    @Test
    void shouldReturnTrueForSameContentInSameAs() {
        ProposalTemplate template1 = new ProposalTemplate("Content A");
        ProposalTemplate template2 = new ProposalTemplate("Content A");
        assertTrue(template1.sameAs(template2));
    }

    @Test
    void shouldReturnFalseForDifferentContentInSameAs() {
        ProposalTemplate template1 = new ProposalTemplate("Content A");
        ProposalTemplate template2 = new ProposalTemplate("Content B");
        assertFalse(template1.sameAs(template2));
    }
}
```

### Acceptance Tests

![Acceptance Test](acctest1.png)

<br>

![Acceptance Test](acctest2.png)


# 4. Patterns Adopted

|     Design Pattern     | Where It Was Applied                                       | Benefits                                                                   |
|:----------------------:|:-----------------------------------------------------------|:---------------------------------------------------------------------------|
|  **Factory Pattern**   | `JpaRepositoryFactory`                                     | Centralized creation of repositories; facilitates testing and substitution |
| **Repository Pattern** | `ProposalTemplateRepository`                               | Abstracts data access; promotes decoupling and reuse                       |
|  **Command (Action)**  | `ConfigureTemplateAction`                                  | Encapsulates UI actions as reusable objects                                |
| **Information Expert** | `ProposalTemplate`                                         | Responsible for data and logic related to the proposal template            |
|      **Creator**       | `ConfigureTemplateController`                              | Controls creation of the `ProposalTemplate` object                         |
|     **Controller**     | `ConfigureTemplateController`                              | Coordinates the flow of the use case                                       |
|    **Low Coupling**    | Separation between UI, Controller, Domain, and Persistence | Facilitates maintenance, testing, and system evolution                     |
|   **High Cohesion**    | Each class has well-defined responsibilities               | Improves readability and maintainability                                   |
|    **Indirection**     | `JpaRepositoryFactory`, `PersistenceContext`               | Avoids direct coupling; facilitates replacement of implementations         |

## Sources from EAPLI Moodle:
![Source 1](https://www.oodesign.com/observer-pattern.html)
![Source 2](https://personal.utdallas.edu/~chung/SP/applying-uml-and-patterns.pdf)