# US236 - Edit Show Requests

\=======================================

# 1. Requirements

US236 Edit Show Requests - As a CRM Collaborator, I want to edit a show request of a client.

### 1.1 Specifications and client feedback

> **Question:** "What restrictions apply when editing a show request?"

> **Answer:** Only show requests without a proposal can be edited.

# 2. Analysis

## 2.1 Excerpt from Domain Model

![Domain Model](svg/US236-DM.svg)

# 3. Design

## 3.1. Rationale

The system should allow CRM Collaborators to edit the details of a show request, but only if the request does not have an associated proposal.

## 3.1.1 System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US236-SSD.svg)

# 3.2. Tests

### Since there is no functionality to register a show proposal, there are no new tests to be made for this user Story