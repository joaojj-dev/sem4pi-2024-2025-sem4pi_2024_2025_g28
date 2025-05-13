# US220 - Register customer
=======================================

# 1. Requirements

US210 - As a CRM Collaborator, I want to register a customer, and that the system automatically creates a customer representative for that customer. This must also be achieved by a bootstrap process. The customer representative will also be a user of the system (Customer App).

### 1.1 Specifications and feedback from client

> **Question:**  
> Boa noite,
> Pode esclarecer melhor o que seria o sistema criar automaticamente um represente para o costumer? Um represente com dados fictios que posteriormente será alterado? O sistema ao pedir os dados para registar o costumer também pedir para um representante obrigando a ter 1 representante desde o inicio do registo do costumer?
> Obrigado.
> (https://moodle.isep.ipp.pt/mod/forum/discuss.php?d=35544)
> **Answer:**
> Boa tarde,
> Vamos pensar: faz sentido criar um objeto com dados errados? Nunca!
> Na UI que implementar para criar um customer terá também de pedir os dados do representante. Note-se tem de ter o cuidado de não criar o cliente sem o representante. Mas já ouviu falar em transações.
> Cumprimentos,
> Angelo Martins

> **Question:**  
> Boa tarde,
> Após o CRM Collaborator registar um customer, é necessário que o administrador aprove o registo manualmente ou este passa automaticamente para o estado de "accepted"?
> Obrigada.
> (https://moodle.isep.ipp.pt/mod/forum/discuss.php?d=35544)
> **Answer:**
> Boa tarde,
> Não se fala em lado nenhum da aprovação pelo Administrador nem pelo CRM Manager.
> Cumprimentos,
> Angelo Martins

# 2. Analysis

## 2.1 Excerpt from Domain Model


## 2.2 System Sequence Diagram (SSD)


# 3. Design

Nesta secção a equipa deve descrever o design adotado para satisfazer a funcionalidade. Entre outros, a equipa deve apresentar diagrama(s) de realização da funcionalidade, diagrama(s) de classes, identificação de padrões aplicados e quais foram os principais testes especificados para validar a funcionalidade.

Para além das secções sugeridas, podem ser incluídas outras.

## 3.1. Rationale

## 3.1.1 Sequence Diagram (SD)


## 3.2. Class Diagram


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

# 4. Implementação
Nesta secção a equipa deve providenciar, se necessário, algumas evidências de que a implementação está em conformidade com o design efetuado. Para além disso, deve mencionar/descrever a existência de outros ficheiros (e.g. de configuração) relevantes e destacar commits relevantes;

## Classe ViewClientOpenOrdersController

```
    public Iterable<OrderDTO> allOpenOrders(){
        return service.allOpenOrders(authz.session().get().authenticatedUser().email().toString());
    }
```



# 5. Integração/Demonstração

Nesta secção a equipa deve descrever os esforços realizados no sentido de integrar a funcionalidade desenvolvida com as restantes funcionalidades do sistema.

A US foi implementada na sua totalidade, reutilizando métodos da Framework na UI de forma a tornar o código mais compacto, assim como a reutilizar métodos já anteriormente utilizados em US's de Sprints anterios, tal como o findOrdersByStatus(status) de forma a evitar duplicação de código.

# 6. Observações

Nesta secção sugere-se que a equipa apresente uma perspetiva critica sobre o trabalho desenvolvido apontando, por exemplo, outras alternativas e ou trabalhos futuros relacionados.

Fez-se uso de DTO, de forma a que objetos de domínio não contactem diretamente com a UI, respeitando as boas práticas OO.