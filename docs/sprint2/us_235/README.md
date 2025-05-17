# US235 - List Show Requests of Client

\=======================================

# 1. Requirements

US235 List Show Requests of Client - As a CRM Manager or CRM Collaborator, I want to list all show requests of a client.

### 1.1 Specifications and client feedback

> **Question:** "What information should be displayed when listing show requests?"

> **Answer:** The list should include all show requests of a client, along with their status information.

# 2. Analysis

## 2.1 Excerpt from Domain Model

![Domain Model](svg/US235-DM.svg)

# 3. Design

## 3.1. Rationale

The system should allow CRM Managers or CRM Collaborators to retrieve and display all show requests of a specific client. The status of each show request must also be included in the output.

## 3.1.1 System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US235-SSD.svg)

# 3.2. Tests

### Example Test for Listing Show Requests

```java
@Test
void listShowRequestsOfClient() {
    Client client = new Client("John Doe", "john.doe@example.com");
    ShowRequest request1 = new ShowRequest(client, "Drone Show 1", 5, "2 hours", "Central Park", "2023-12-25 18:00");
    ShowRequest request2 = new ShowRequest(client, "Drone Show 2", 3, "1 hour", "Times Square", "2023-12-26 20:00");

    List<ShowRequest> requests = showRequestService.listShowRequestsOfClient(client);

    assertTrue(requests.contains(request1));
    assertTrue(requests.contains(request2));
    assertEquals(2, requests.size());
}