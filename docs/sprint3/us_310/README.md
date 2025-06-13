# US310 - Create Show Proposal
=======================================

# 1. Requirements

US310 - As CRM Collaborator I want to start the process for creaƟng a show proposal so that we can reply to the customer.
The show proposal includes the total number of drones to be used in the show. Currently, all figures in a show must use all drones.
The show proposal must follow a predefined template.

### 1.1 Specifications and feedback from client

> **Question:** Bom noite, A US310 retrata a criação de uma Show Proposal.
A US235 do Sprint 2 postula: "The show request status information should be provided."
A minha dúvida, apesar de ser uma minudência: há uma "aceitação manual" do Show Request por parte do CRM Collaborator prévio à criação da Proposal, ou o acto de criação da Show Proposal implica automaticamente que o request status do Show Request mude? (por exemplo, para "Accepted")<br>
> (https://moodle.isep.ipp.pt/mod/forum/discuss.php?d=36246)<br>
> **Answer:** Bom dia, Acho que devia ler novamente o documento. Em especial, veja a figura 5. Não há aceitação de show requests.
Eu já disse aqui que tenho dúvidas sobre a existência de estados no show request. Aliás, seria um problema complicado garantir a coerência de informação. A evitar.<br>

> **Question:** Bom dia, noutra pergunta, o cliente disse que a informação do show request não era duplicada no show proposal mas a figura 3 do enunciado menciona um passo chamado fill proposal data e add figures to proposal. O fill proposal data refere-se a que dados? E as figuras ficam num documento, como no show request?<br>
> (https://moodle.isep.ipp.pt/mod/forum/discuss.php?d=35273)<br>
> **Answer:** Bom dia, A pergunta "E as figuras ficam num documento, como no show request?" é manifestamente infeliz. Com certeza que não pensou bem no assunto antes de a fazer.
Não é que fosse impossível resolver o problema dessa forma. Seria possível, mas seria mau.
Vamos supor que tem tem um histórico de 10K show proposals guardadas e pedem-lhe para implementar a seguinte funcionalidade: As CRM Manager, I want to know how many times a figure was used in accepted show proposals in the last 12 months.
Ia ler e interpretar os ficheiros de todas as propostas aceites nos últimos 12 meses?
E como se poderia simular uma show proposal? Esse ficheiro estaria escrito numa dada versão da DSL? Mas a versão da DSL pode mudar. Logo, a sua pesquisa passou de manifestamente ineficiente a manifestamente ineficiente e complicada.
Em ESOFT devem ter faldo do open–closed principle (OCP), não? <br>

> **Question:** Bom dia, e quanto ao fill proposal data mencionado na figura 3 do enunciado? Que dados são preenchidos no show proposal?<br>
> (https://moodle.isep.ipp.pt/mod/forum/discuss.php?d=35273)<br>
> **Answer:** Boa tarde, É preciso distinguir entre a proposta (documento) enviada ao cliente, que tem de satisfazer um conjunto de requisitos especificados numa template, e a provavel existência de um agregado no sistema que representa a proposta.
As templates só vão ser trabalhadas no próximo sprint.<br>

> **Question:** Boa tarde, então o proposal data corresponde a um único documento?<br>
> (https://moodle.isep.ipp.pt/mod/forum/discuss.php?d=35273)<br>
> **Answer:** Boa tarde,Lamento, mas não percebi. Que documento?<br>

> **Question:** Boa tarde, No enunciado, entre as linhas 36 e 38 da página 10, é referido que "If the customer accepts the proposal, the CRM Collaborator updates the status of the request and the proposal, and it goes into production." Com base nisso, podemos assumir que, quando o Show Proposal é aceite, tanto o status do Show Proposal como o do Show Request passam a "aceite/aprovado"?
Como o cliente já mencionou que tem dúvidas relativamente à existência de status no show request, então fiquei um bocado confusa. Poderia esclarecer melhor esta questão?<br>
> (https://moodle.isep.ipp.pt/mod/forum/discuss.php?d=36328)<br>
> **Answer:** Boa tarde, Garantidamente que a Show Proposal passa a aceite.<br>


# 2. Analysis

## 2.1 Excerpt from Domain Model

![Domain Model](svg/US310-DM.svg)

## 2.2 System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US310-SSD.svg)


# 3. Design

## 3.1 Sequence Diagram

![Sequence Diagram](svg/US310-SD.svg)

## 3.2 Tests

```java
    @Test
    public void testValidShowProposal() {
        LocalDate date = LocalDate.now().plusDays(1);
        LocalTime time = LocalTime.of(14, 30);
        ShowRequest showRequest = showRequestTemplate();
        int totalDrones = 5;
        String collaboratorName = "Test Collaborator";
    
        ShowProposal proposal = new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, totalDrones, collaboratorName);
    
        assertEquals(date, proposal.date());
        assertEquals(time, proposal.time());
        assertEquals(ShowProposalStatus.PENDING, proposal.status());
        assertEquals(showRequest, proposal.showRequest());
        assertEquals(totalDrones, proposal.totalDrones());
        assertEquals(collaboratorName, proposal.collaboratorName());
    }
    
    @Test
    public void testInvalidShowProposal() {
        LocalDate date = LocalDate.of(2025, 5, 23);
        LocalTime time = LocalTime.of(14, 30);
        ShowRequest showRequest = showRequestTemplate();
        int totalDrones = 5;
        String collaboratorName = "Test Collaborator";
    
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(null, time, ShowProposalStatus.PENDING, showRequest, totalDrones, collaboratorName));
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, null, ShowProposalStatus.PENDING, showRequest, totalDrones, collaboratorName));
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, time, null, showRequest, totalDrones, collaboratorName));
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, time, ShowProposalStatus.PENDING, null, totalDrones, collaboratorName));
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, 0, collaboratorName));
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, totalDrones, null));
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, totalDrones, ""));
    }
    
    @Test
    public void testEquality() {
        LocalDate date = LocalDate.now().plusDays(1);
        LocalTime time = LocalTime.of(14, 30);
        ShowRequest showRequest = showRequestTemplate();
        int totalDrones = 5;
        String collaboratorName = "Test Collaborator";
    
        ShowProposal proposal1 = new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, totalDrones, collaboratorName);
        ShowProposal proposal2 = new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, totalDrones, collaboratorName);
    
        assertEquals(proposal1, proposal2);
    }
    
    @Test
    public void testInequality() {
        LocalDate date1 = LocalDate.now().plusDays(1);
        LocalDate date2 = LocalDate.now().plusDays(2);
        LocalTime time = LocalTime.of(14, 30);
        ShowRequest showRequest1 = showRequestTemplate();
        ShowRequest showRequest2 = new ShowRequest(
                customerTemplate(),
                new Description("Test TDD 2"),
                new NumberDrones(50),
                new Duration(2, 0),
                new Place("Test Place 2"),
                new Time(15, 0),
                ShowRequestStatus.PENDING
        );
        int totalDrones1 = 5;
        int totalDrones2 = 3;
        String collaboratorName1 = "Collaborator 1";
        String collaboratorName2 = "Collaborator 2";
    
        ShowProposal proposal1 = new ShowProposal(date1, time, ShowProposalStatus.ACCEPTED, showRequest1, totalDrones1, collaboratorName1);
        ShowProposal proposal2 = new ShowProposal(date2, time, ShowProposalStatus.REJECTED, showRequest2, totalDrones2, collaboratorName2);
    
        assertNotEquals(proposal1, proposal2);
    }
    
    @Test
    public void testValidFutureDate() {
        LocalDate futureDate = LocalDate.now().plusDays(1);
        LocalTime time = LocalTime.of(14, 30);
        ShowRequest showRequest = showRequestTemplate();
        int totalDrones = 5;
        String collaboratorName = "Test Collaborator";
    
        ShowProposal proposal = new ShowProposal(futureDate, time, ShowProposalStatus.PENDING, showRequest, totalDrones, collaboratorName);
    
        assertEquals(futureDate, proposal.date());
    }
    
    @Test
    public void testPastDateThrowsException() {
        LocalDate pastDate = LocalDate.now().minusDays(1);
        LocalTime time = LocalTime.of(14, 30);
        ShowRequest showRequest = showRequestTemplate();
        int totalDrones = 5;
        String collaboratorName = "Test Collaborator";
    
        assertThrows(IllegalArgumentException.class, () -> new ShowProposal(pastDate, time, ShowProposalStatus.PENDING, showRequest, totalDrones, collaboratorName));
    }
```

### Acceptance Criteria Tests

![Date Must Be in The Future Test](DateMustBeInTheFutureTest.png)

<br>

![Time Must Be Valid Test](TimeMustBeValidTest.png)

### Show Proposal Registered Successfully

![ShowProposal Registered Successfully](ShowProposalRegisteredSuccessfully.png)

# 4. Patterns Adopted

|        Design Pattern        | Where It Was Applied                                                    | Benefits                                                                   |
|:----------------------------:|:------------------------------------------------------------------------|:---------------------------------------------------------------------------|
|     **Factory Pattern**      | `JpaRepositoryFactory`                                                  | Centralized creation of repositories; facilitates testing and substitution |
|    **Repository Pattern**    | `ShowProposalRepository`, `ShowRequestRepository`, `DroneRepository`    | Abstracts data access; promotes decoupling and reuse                       |
|     **Command (Action)**     | `RegisterShowProposalAction`                                            | Encapsulates UI actions as reusable objects                                |
|    **Information Expert**    | `ShowProposal`                                                          | Responsible for data and logic related to the proposal                     |
|         **Creator**          | `RegisterShowProposalController`                                        | Controls creation of the `ShowProposal` object                             |
|        **Controller**        | `RegisterShowProposalController`                                        | Coordinates the flow of the use case                                       |
|       **Low Coupling**       | Separation between UI, Controller, Domain, and Persistence              | Facilitates maintenance, testing, and system evolution                     |
|      **High Cohesion**       | Each class has well-defined responsibilities                            | Improves readability and maintainability                                   |
|       **Indirection**        | `JpaRepositoryFactory`, `PersistenceContext`                            | Avoids direct coupling; facilitates replacement of implementations         |

## Sources from EAPLI Moodle:
![Source 1](https://www.oodesign.com/observer-pattern.html)
![Source 2](https://personal.utdallas.edu/~chung/SP/applying-uml-and-patterns.pdf)