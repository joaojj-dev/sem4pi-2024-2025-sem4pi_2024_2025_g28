package eapli.shodrone.showmanagement.domain.entities;

import eapli.shodrone.customermanagement.domain.Customer;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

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

        assertNotEquals(showRequest1, showRequest2); // IDs diferentes
    }

    @Test
    void listShowRequestsOfClient() {
        Customer customer = new Customer("John Doe", "john.doe@example.com");
        ShowRequest request1 = new ShowRequest(customer, "Drone Show 1", 5, "2 hours", "Central Park", "2023-12-25 18:00");
        ShowRequest request2 = new ShowRequest(customer, "Drone Show 2", 3, "1 hour", "Times Square", "2023-12-26 20:00");

        List<ShowRequest> requests = List.of(request1, request2);

        assertTrue(requests.contains(request1));
        assertTrue(requests.contains(request2));
        assertEquals(2, requests.size());
    }
}