# US315 - Add video of simulaƟon to the proposal
=======================================

# 1. Requirements

US315 - As CRM Collaborator, I want to add a video of the simulated show so the customer can have a preview of the show.

### 1.1 Specifications and feedback from client

> **Question:** Segundo a US315, o objetivo é adicionar um vídeo à proposta. 
> Citando a nota de rodapé: "6 In the scope of LAPR4, the team does not need to actually generate the video and can use any suitable video file. " -> para confirmar, será efetivamente um ficheiro de vídeo, ou é suficiente um link para um vídeo? Assumindo que terá de ser efetivamente um ficheiro de vídeo, qual é o limite de tamanho desejado?<br>
> (https://moodle.isep.ipp.pt/mod/forum/discuss.php?d=36158)<br>
> **Answer:** Boa tarde, É um link...<br>

# 2. Analysis

## 2.1 Excerpt from Domain Model

![Domain Model](svg/US315-DM.svg)

## 2.2 System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US315-SSD.svg)

# 3. Design

## 3.1 Sequence Diagram

![Sequence Diagram](svg/US315-SD.svg)

## 3.2 Tests

```java
    @Test
    public void testAddVideoLink() {
        LocalDate date = LocalDate.now().plusDays(1);
        LocalTime time = LocalTime.of(14, 30);
        ShowRequest showRequest = showRequestTemplate();
        int totalDrones = 5;
        String collaboratorName = "Test Collaborator";
        ShowProposal proposal = new ShowProposal(date, time, ShowProposalStatus.PENDING, showRequest, totalDrones, collaboratorName);
    
        String videoLink = "https://example.com/video";
    
        proposal.addVideoLink(videoLink);
    
        assertEquals(videoLink, proposal.videoLink());
    }
```

# 4. Patterns Adopted