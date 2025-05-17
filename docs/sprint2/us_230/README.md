# US230 - Register ShowRequest

\=======================================

# 1. Requirements

US230 Register ShowRequest - As a CRM Collaborator, I want to register a ShowRequest for a customer.

### 1.1 Specifications and client feedback

> **Question:** "What data is required to register a ShowRequest?"

> **Answer:** The customer must be selected before starting the registration. The required data includes: description, number of drones, duration, location, and time. The initial status will be "pending".

# 2. Analysis

## 2.1 Excerpt from Domain Model

![Domain Model](svg/US230-DM.svg)

# 3. Design

## 3.1. Rationale

The CRM Collaborator must select a customer before starting the registration of the ShowRequest. After the selection, the system requests the details of the ShowRequest. The initial status will be set to "pending".

## 3.1.1 System Sequence Diagram (SSD)

![System Sequence Diagram](svg/US230-SSD.svg)

# 3.2. Tests

### Tests for the `ShowRequest` class

```java
class ShowRequestTest {

    @Test
    void validShowRequestCreation() {
        Customer customer = new Customer("John Doe", "john.doe@example.com");
        ShowRequest showRequest = new ShowRequest(customer, "Drone Show", 5, "2 hours", "Central Park", "2023-12-25 18:00");

        assertEquals(customer, showRequest.customer());
        assertEquals("Drone Show", showRequest.description());
        assertEquals(5, showRequest.numberDrones());
        assertEquals("2 hours", showRequest.duration());
        assertEquals("Central Park", showRequest.place());
        assertEquals("2023-12-25 18:00", showRequest.time());
        assertNull(showRequest.status());
    }

    @Test
    void updateShowRequestDetails() {
        Customer customer = new Customer("John Doe", "john.doe@example.com");
        ShowRequest showRequest = new ShowRequest(customer, "Drone Show", 5, "2 hours", "Central Park", "2023-12-25 18:00");

        showRequest.updateDescription("Updated Show");
        showRequest.updateNumberDrones(10);
        showRequest.updateDuration("3 hours");
        showRequest.updatePlace("Times Square");
        showRequest.updateTime("2023-12-26 20:00");
        showRequest.updateStatus("pending");

        assertEquals("Updated Show", showRequest.description());
        assertEquals(10, showRequest.numberDrones());
        assertEquals("3 hours", showRequest.duration());
        assertEquals("Times Square", showRequest.place());
        assertEquals("2023-12-26 20:00", showRequest.time());
        assertEquals("pending", showRequest.status());
    }

    @Test
    void showRequestToString() {
        Customer customer = new Customer("John Doe", "john.doe@example.com");
        ShowRequest showRequest = new ShowRequest(customer, "Drone Show", 5, "2 hours", "Central Park", "2023-12-25 18:00");

        String expected = "ShowRequest{id=null, place='Central Park', time='2023-12-25 18:00', numberDrones=5, duration='2 hours', description='Drone Show', status='null'}";
        assertEquals(expected, showRequest.toString());
    }

    @Test
    void showRequestsWithSameIdAreEqual() {
        Customer customer = new Customer("John Doe", "john.doe@example.com");
        ShowRequest showRequest1 = new ShowRequest(customer, "Drone Show", 5, "2 hours", "Central Park", "2023-12-25 18:00");
        ShowRequest showRequest2 = new ShowRequest(customer, "Drone Show", 5, "2 hours", "Central Park", "2023-12-25 18:00");

        showRequest1.updateStatus("pending");
        showRequest2.updateStatus("pending");

        assertNotEquals(showRequest1, showRequest2); // Different IDs
    }
}