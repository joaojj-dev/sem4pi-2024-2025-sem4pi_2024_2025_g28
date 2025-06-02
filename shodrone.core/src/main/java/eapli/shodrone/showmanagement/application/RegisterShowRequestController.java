package eapli.shodrone.showmanagement.application;

import eapli.shodrone.customermanagement.domain.Customer;
import eapli.shodrone.showmanagement.domain.entities.ShowRequest;
import eapli.shodrone.showmanagement.repositories.ShowRequestRepository;
import eapli.shodrone.showmanagement.domain.valueObjects.Description;
import eapli.shodrone.showmanagement.domain.valueObjects.Duration;
import eapli.shodrone.showmanagement.domain.valueObjects.NumberDrones;
import eapli.shodrone.showmanagement.domain.valueObjects.Place;
import eapli.shodrone.showmanagement.domain.valueObjects.ShowRequestStatus;
import eapli.shodrone.showmanagement.domain.valueObjects.Time;
import persistence.PersistenceContext;

import java.util.ArrayList;
import java.util.List;

public class RegisterShowRequestController {

    private final ShowRequestRepository showRequestRepository = PersistenceContext.repositories().showRequests();

    public List<Customer> listAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        PersistenceContext.repositories().customers().findAll().forEach(customers::add);
        return customers;
    }

    public void registerShowRequest(Customer customer, String description, int numberDrones, String durationInput, String timeInput, String place) {
        try {
            // Criar instâncias dos ValueObjects
            Description desc = new Description(description);
            NumberDrones drones = new NumberDrones(numberDrones);

            // Validar e criar Duration
            String[] durationParts = durationInput.split(":");
            int hours = Integer.parseInt(durationParts[0]);
            int minutes = Integer.parseInt(durationParts[1]);
            Duration dur = new Duration(hours, minutes);

            // Validar e criar Time
            String[] timeParts = timeInput.split(":");
            int timeHours = Integer.parseInt(timeParts[0]);
            int timeMinutes = Integer.parseInt(timeParts[1]);
            Time tm = new Time(timeHours, timeMinutes);

            Place pl = new Place(place);
            ShowRequestStatus status = ShowRequestStatus.PENDING; // Definir um status inicial

            // Criar a instância de ShowRequest
            ShowRequest showRequest = new ShowRequest(customer, desc, drones, dur, pl, tm, status);

            // Salvar no repositório
            showRequestRepository.save(showRequest);
        } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
            throw new IllegalArgumentException("Invalid input for Duration or Time. Please use the format HH:mm.");
        }
    }
}