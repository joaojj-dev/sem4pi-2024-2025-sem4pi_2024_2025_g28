package eapli.shodrone.showmanagement.domain.entities;

import eapli.shodrone.customermanagement.domain.Customer;
import eapli.shodrone.showmanagement.domain.valueObjects.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ShowRequestTest {

    private Customer customerTemplate() {
        return new Customer("John Doe", "john.doe@example.com");
    }

    @Test
    void validShowRequestCreation() {
        Customer customer = customerTemplate();
        Description description = new Description("Drone Show");
        NumberDrones numberDrones = new NumberDrones(5);
        Duration duration = new Duration(2, 0);
        Place place = new Place("Central Park");
        Time time = new Time(18, 0);
        ShowRequestStatus status = ShowRequestStatus.PENDING;

        ShowRequest showRequest = new ShowRequest(customer, description, numberDrones, duration, place, time, status);

        assertEquals(customer, showRequest.customer());
        assertEquals(description, showRequest.description());
        assertEquals(numberDrones, showRequest.numberDrones());
        assertEquals(duration, showRequest.duration());
        assertEquals(place, showRequest.place());
        assertEquals(time, showRequest.time());
        assertEquals(status, showRequest.status());
    }

    @Test
    void updateShowRequestDetails() {
        Customer customer = customerTemplate();
        ShowRequest showRequest = new ShowRequest(
                customer,
                new Description("Drone Show"),
                new NumberDrones(5),
                new Duration(2, 0),
                new Place("Central Park"),
                new Time(18, 0),
                ShowRequestStatus.PENDING
        );

        showRequest.updateDescription(new Description("Updated Show"));
        showRequest.updateNumberDrones(new NumberDrones(10));
        showRequest.updateDuration(3, 0);
        showRequest.updatePlace(new Place("Times Square"));
        showRequest.updateTime(20, 0);
        showRequest.updateStatus(ShowRequestStatus.CONCLUDED);

        assertEquals(new Description("Updated Show"), showRequest.description());
        assertEquals(new NumberDrones(10), showRequest.numberDrones());
        assertEquals(new Duration(3, 0), showRequest.duration());
        assertEquals(new Place("Times Square"), showRequest.place());
        assertEquals(new Time(20, 0), showRequest.time());
        assertEquals(ShowRequestStatus.CONCLUDED, showRequest.status());
    }

    @Test
    void showRequestToString() {
        Customer customer = customerTemplate();
        ShowRequest showRequest = new ShowRequest(
                customer,
                new Description("Drone Show"),
                new NumberDrones(5),
                new Duration(2, 0),
                new Place("Central Park"),
                new Time(18, 0),
                ShowRequestStatus.PENDING
        );

        String expected = "ShowRequest{id=null, place='Central Park', time='18:00', numberDrones=5, duration='02:00', description='Drone Show', status='PENDING'}";
        assertEquals(expected, showRequest.toString());
    }

    @Test
    void showRequestsWithSameIdAreEqual() {
        Customer customer = customerTemplate();
        ShowRequest showRequest1 = new ShowRequest(
                customer,
                new Description("Drone Show"),
                new NumberDrones(5),
                new Duration(2, 0),
                new Place("Central Park"),
                new Time(18, 0),
                ShowRequestStatus.PENDING
        );
        ShowRequest showRequest2 = new ShowRequest(
                customer,
                new Description("Drone Show"),
                new NumberDrones(5),
                new Duration(2, 0),
                new Place("Central Park"),
                new Time(18, 0),
                ShowRequestStatus.PENDING
        );

        assertNotEquals(showRequest1, showRequest2); // IDs diferentes
    }

    @Test
    void listShowRequestsOfClient() {
        Customer customer = customerTemplate();
        ShowRequest request1 = new ShowRequest(
                customer,
                new Description("Drone Show 1"),
                new NumberDrones(5),
                new Duration(2, 0),
                new Place("Central Park"),
                new Time(18, 0),
                ShowRequestStatus.PENDING
        );
        ShowRequest request2 = new ShowRequest(
                customer,
                new Description("Drone Show 2"),
                new NumberDrones(3),
                new Duration(1, 0),
                new Place("Times Square"),
                new Time(20, 0),
                ShowRequestStatus.PENDING
        );

        List<ShowRequest> requests = List.of(request1, request2);

        assertTrue(requests.contains(request1));
        assertTrue(requests.contains(request2));
        assertEquals(2, requests.size());
    }
}