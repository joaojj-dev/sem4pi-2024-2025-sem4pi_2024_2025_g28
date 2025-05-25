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

        final String dateStr = Console.readLine("Date (DD-MM-YYYY):");
        final String timeStr = Console.readLine("Time (HH:MM):");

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
            String[] dateParts = dateStr.split("-");
            int day = Integer.parseInt(dateParts[0]);
            int month = Integer.parseInt(dateParts[1]);
            int year = Integer.parseInt(dateParts[2]);
            Date date = new Date(day, month, year);

            String[] timeParts = timeStr.split(":");
            int hour = Integer.parseInt(timeParts[0]);
            int minute = Integer.parseInt(timeParts[1]);
            Time time = new Time(hour, minute);

            java.time.LocalDate localDate = java.time.LocalDate.of(date.year(), date.month(), date.day());

            java.time.LocalTime localTime = java.time.LocalTime.of(time.hour(), time.minute());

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