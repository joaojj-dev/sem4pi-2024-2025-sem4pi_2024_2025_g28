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

<!-- ![DM_Show_Open_Client_Open_Orders.svg](DM_Show_Client_Open_Orders.svg) -->

## 2.2 System Sequence Diagram (SSD)

<!-- ![SSD_Show_Open_Client_Open_Orders.svg](SSD_Show_Client_Open_Orders.svg) -->

# 3. Design

Nesta secção a equipa deve descrever o design adotado para satisfazer a funcionalidade. Entre outros, a equipa deve apresentar diagrama(s) de realização da funcionalidade, diagrama(s) de classes, identificação de padrões aplicados e quais foram os principais testes especificados para validar a funcionalidade.

Para além das secções sugeridas, podem ser incluídas outras.

## 3.1. Rationale

## 3.1.1 Sequence Diagram (SD)

<!-- ![SD_Show_Open_Client_Open_Orders.svg](SD_Show_Client_Open_Orders.svg) -->

## 3.2. Class Diagram

<!-- ![CD_Show_Open_Client_Open_Orders.svg](CD_Show_Client_Open_Orders.svg) -->

## 3.3. Applied Patterns
Nesta secção deve apresentar e explicar quais e como foram os padrões de design aplicados e as melhores práticas.
### Creator

### Repository

### Factory

### Information Expert

## 3.4. Tests
Nesta secção deve sistematizar como os testes foram concebidos para permitir uma correta aferição da satisfação dos requisitos.

**Test 1:** getter of agvID

    @Test
    public void getAgvID() {
        Assert.assertEquals(Long.valueOf(1234), agv.getAgvID());
    }

**Test 2:** getter of autonomyStatus

    @Test
    public void getAutonomyStatus() {
        Assert.assertEquals(new AutonomyStatus("2h"), agv.getAutonomyStatus());
    }

**Test 3:** getter of taskStatus

    @Test
    public void getTaskStatus() {
        Assert.assertEquals(new TaskStatus("free"), agv.getTaskStatus());
    }

**Test 4:** getter of agvDock

    @Test
    public void getAgvDock() {
        Assert.assertEquals(new AgvDock("165", beginSquare, endSquare, depthSquare, accessibility), agv.getAgvDock());
    }

# 4. Implementação
Nesta secção a equipa deve providenciar, se necessário, algumas evidências de que a implementação está em conformidade com o design efetuado. Para além disso, deve mencionar/descrever a existência de outros ficheiros (e.g. de configuração) relevantes e destacar commits relevantes;

## Classe ViewClientOpenOrdersController

```
    public Iterable<OrderDTO> allOpenOrders(){
        return service.allOpenOrders(authz.session().get().authenticatedUser().email().toString());
    }
```

## Classe ViewClientOpenOrdersUI

```
    protected boolean doShow() {
        Iterable<OrderDTO> openOrders = controller.allOpenOrders();

        System.out.println("These are your open orders: \n");

        for(OrderDTO openOrder : openOrders){
            System.out.printf("Order: %d \nStatus: %s\n\n", openOrder.orderId(), openOrder.status());
        }

        return false;
    }
```




# 5. Integração/Demonstração

Nesta secção a equipa deve descrever os esforços realizados no sentido de integrar a funcionalidade desenvolvida com as restantes funcionalidades do sistema.

A US foi implementada na sua totalidade, reutilizando métodos da Framework na UI de forma a tornar o código mais compacto, assim como a reutilizar métodos já anteriormente utilizados em US's de Sprints anterios, tal como o findOrdersByStatus(status) de forma a evitar duplicação de código.

# 6. Observações

Nesta secção sugere-se que a equipa apresente uma perspetiva critica sobre o trabalho desenvolvido apontando, por exemplo, outras alternativas e ou trabalhos futuros relacionados.

Fez-se uso de DTO, de forma a que objetos de domínio não contactem diretamente com a UI, respeitando as boas práticas OO.