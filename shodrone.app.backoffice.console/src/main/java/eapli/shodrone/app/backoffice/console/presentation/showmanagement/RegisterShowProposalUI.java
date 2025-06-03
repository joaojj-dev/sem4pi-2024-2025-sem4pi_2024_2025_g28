package eapli.shodrone.app.backoffice.console.presentation.showmanagement;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.io.util.Console;
import eapli.shodrone.showmanagement.application.RegisterShowProposalController;
import eapli.shodrone.showmanagement.domain.entities.ShowRequest;
import eapli.shodrone.showmanagement.domain.valueObjects.Date;
import eapli.shodrone.showmanagement.domain.valueObjects.Time;
import eapli.shodrone.showmanagement.domain.valueObjects.ShowProposalStatus;

import java.util.List;

public class RegisterShowProposalUI extends AbstractUI {

    private final RegisterShowProposalController controller = new RegisterShowProposalController();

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

        final int totalDrones = Console.readInteger("Total number of drones:");

        try {
            controller.registerShowProposal(localDate, localTime, status, selectedRequest, totalDrones);
            System.out.println("Show Proposal registered successfully!");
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