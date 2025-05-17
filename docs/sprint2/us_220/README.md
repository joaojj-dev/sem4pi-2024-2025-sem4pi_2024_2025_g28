# US220 - Register customer
=======================================

# 1. Requirements

US220 - As a CRM Collaborator, I want to register a customer, and that the system automatically creates a customer representative for that customer. This must also be achieved by a bootstrap process. The customer representative will also be a user of the system (Customer App).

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

![US220-DM](svg/US220-DM.svg)

## 2.2 System Sequence Diagram (SSD)

![US220-SSD](svg/US220-SSD.svg)

# 3. Design

## 3.1. Rationale

## 3.1.1 Sequence Diagram (SD)

![US220-SD](svg/US220-SD.svg)

## 3.2. Class Diagram


## 3.3. Applied Patterns

### Creator

### Repository

### Factory

### Information Expert

## 3.4. Tests

_Based on the Framework given._

# 4. Implementation

_Based on the Framework given._

# 5. Integration/Demonstration

_The US has been fully implemented._

# 6. Observations

_Any observations for now._