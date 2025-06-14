# US316 - Send Show Proposal to the Customer
=======================================

# 1. Requirements

US316 - As CRM Collaborator, I want to send the show proposal to the customer. The proposal to be sent is a properly formated document with the show details 
and a link to the video preview. The format of the proposal must be one supported by the system and has to be generated
using the correct plugin. No proposal can be sent to the customer without prior successful tesƟng of its show.

### 1.1 Specifications and feedback from client

> **Question:** Bom dia, nesta parte do template do show proposal: Reference [proposal number] / [date] Show Proposal A "Reference" o "Show Proposal" aparecem 
> tanto em português como em inglês nos exemplos de templates dados. Isto significa que estas palavras podem ser em português ou em inglês ou que podem 
> ser em qualquer língua?
>
> **Answer:** Boa tarde, No modelo de proposta modelo 1, em Português, está "Referência". Nos modelos 2 e 3, em língua inglesa, está "Reference".
> Não estou a perceber a questão. Cumprimentos, Angelo Martins

> **Question:** Quando se refere a enviar a proposta ao cliente, significa: Ficar disponível na aplicação do cliente ou enviar um email?
>
> **Answer:** Tem de ficar disponível na App, como é possível ver na figura 3. Se quiserem também enviar um email ao cliente há um problema: 
> para quem o enviam? Para todos os Customer Representatives?

# 2. Analysis

## 2.1 Excerpt from Domain Model

![Domain Model](svg/US316-DM.svg)

## 2.2 System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US316-SSD.svg)

# 3. Design

## 3.1 Sequence Diagram

![Sequence Diagram](svg/US316-SD.svg)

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
| **Repository Pattern** | `CustomerRepository`                                       | Abstracts data access; promotes decoupling and reuse                       |
|  **Command (Action)**  | `SendShowProposalAction`                                   | Encapsulates UI actions as reusable objects                                |
| **Information Expert** | `Customer`                                                 | Responsible for data and logic related to the proposal template            |
|      **Service**       | `SendShowProposalService`                                  | Centralises business logic, separating it from the Controller and the UI   |
|     **Controller**     | `SendShowProposalController`                               | Coordinates the flow of the use case                                       |
|    **Low Coupling**    | Separation between UI, Controller, Domain, and Persistence | Facilitates maintenance, testing, and system evolution                     |
|   **High Cohesion**    | Each class has well-defined responsibilities               | Improves readability and maintainability                                   |
|    **Indirection**     | `JpaRepositoryFactory`, `PersistenceContext`               | Avoids direct coupling; facilitates replacement of implementations         |