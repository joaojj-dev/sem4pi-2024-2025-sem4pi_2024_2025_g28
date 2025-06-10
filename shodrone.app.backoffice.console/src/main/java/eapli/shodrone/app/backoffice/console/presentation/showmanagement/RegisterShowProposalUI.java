package eapli.shodrone.app.backoffice.console.presentation.showmanagement;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.io.util.Console;
import eapli.shodrone.dronemanagement.application.ListDroneModelController;
import eapli.shodrone.dronemanagement.application.GetDroneModelController;
import eapli.shodrone.dronemanagement.domain.DroneModel;
import eapli.shodrone.dronemanagement.repositories.DroneRepository;
import eapli.shodrone.showmanagement.application.RegisterShowProposalController;
import eapli.shodrone.showmanagement.domain.entities.ShowRequest;
import eapli.shodrone.showmanagement.domain.entities.ShowProposal;
import eapli.shodrone.showmanagement.domain.valueObjects.Date;
import eapli.shodrone.showmanagement.domain.valueObjects.Time;
import eapli.shodrone.showmanagement.domain.valueObjects.ShowProposalStatus;
import persistence.PersistenceContext;

import java.util.*;

public class RegisterShowProposalUI extends AbstractUI {

    private final RegisterShowProposalController controller = new RegisterShowProposalController();
    private final ListDroneModelController listDroneModelController = new ListDroneModelController();
    private final GetDroneModelController getDroneModelController = new GetDroneModelController();
    private final DroneRepository droneRepository = PersistenceContext.repositories().drones();

    @Override
    protected boolean doShow() {
        System.out.println("Registering a new Show Proposal...");

        List<ShowRequest> showRequests = controller.listAllShowRequests();
        if (showRequests.isEmpty()) {
            System.out.println("No Show Requests available.");
            return false;
        }

        System.out.println("Available Show Requests:");
        for (int i = 0; i < showRequests.size(); i++) {
            ShowRequest request = showRequests.get(i);
            System.out.printf("[%d] Description: %s, Customer: %s%n", i + 1, request.description(), request.customer().name());
        }

        final int requestIndex = Console.readInteger("Select the number of the Show Request:") - 1;

        if (requestIndex < 0 || requestIndex >= showRequests.size()) {
            System.out.println("Invalid selection.");
            return false;
        }

        ShowRequest selectedRequest = showRequests.get(requestIndex);

        java.time.LocalDate localDate;
        while (true) {
            final String dateStr = Console.readLine("Date (DD-MM-YYYY):");
            try {
                String[] dateParts = dateStr.split("-");
                int day = Integer.parseInt(dateParts[0]);
                int month = Integer.parseInt(dateParts[1]);
                int year = Integer.parseInt(dateParts[2]);
                Date date = new Date(day, month, year);

                localDate = java.time.LocalDate.of(date.year(), date.month(), date.day());
                if (localDate.isAfter(java.time.LocalDate.now())) {
                    break;
                } else {
                    System.out.println("Error: The date must be in the future.");
                }
            } catch (Exception e) {
                System.out.println("Error: Invalid date format.");
            }
        }

        final String timeStr = Console.readLine("Time (HH:MM):");
        java.time.LocalTime localTime;
        try {
            String[] timeParts = timeStr.split(":");
            int hour = Integer.parseInt(timeParts[0]);
            int minute = Integer.parseInt(timeParts[1]);
            Time time = new Time(hour, minute);

            localTime = java.time.LocalTime.of(time.hour(), time.minute());
        } catch (Exception e) {
            System.out.println("Error: Invalid time format.");
            return false;
        }

        ShowProposalStatus[] statuses = ShowProposalStatus.values();
        System.out.println("Available statuses:");
        for (int i = 0; i < statuses.length; i++) {
            System.out.printf("[%d] %s%n", i + 1, statuses[i]);
        }
        int statusIndex = Console.readInteger("Select status:") - 1;
        if (statusIndex < 0 || statusIndex >= statuses.length) {
            System.out.println("Invalid selection.");
            return false;
        }
        ShowProposalStatus status = statuses[statusIndex];

        Map<DroneModel, Integer> dronesInProposal = new HashMap<>();
        while (true) {
            System.out.println("Available Drone Models:");
            List<DroneModel> droneModels = new ArrayList<>();
            listDroneModelController.ListDroneModel().forEach(droneModels::add);

            if (droneModels.isEmpty()) {
                System.out.println("No Drone Models available.");
                break;
            }

            for (int i = 0; i < droneModels.size(); i++) {
                System.out.printf("[%d] %s%n", i + 1, droneModels.get(i));
            }

            final String input = Console.readLine("Enter the number of the Drone Model or 'q' to finish:");
            if ("q".equalsIgnoreCase(input)) {
                break;
            }

            try {
                int modelIndex = Integer.parseInt(input) - 1;
                if (modelIndex < 0 || modelIndex >= droneModels.size()) {
                    System.out.println("Invalid selection.");
                    continue;
                }

                DroneModel selectedModel = droneModels.get(modelIndex);
                int activeDrones = droneRepository.findByModel(selectedModel).size();

                System.out.printf("Active drones available for %s: %d%n", selectedModel, activeDrones);
                int quantity = Console.readInteger("Enter the number of drones to use:");

                if (quantity <= 0 || quantity > activeDrones) {
                    System.out.println("Invalid quantity. Must be greater than 0 and less than or equal to the active drones.");
                    continue;
                }

                dronesInProposal.put(selectedModel, quantity);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }

        try {
            int totalDrones = dronesInProposal.values().stream().mapToInt(Integer::intValue).sum();

            ShowProposal showProposal = controller.registerShowProposal(localDate, localTime, status, selectedRequest, totalDrones);

            System.out.printf("Show Proposal registered successfully! Insurance price: %.2f%n", (double) showProposal.insurance());
        } catch (Exception e) {
            System.out.println("Error registering Show Proposal: " + e.getMessage());
        }

        return true;
    }

    @Override
    public String headline() {
        return "Register Show Proposal";
    }
}