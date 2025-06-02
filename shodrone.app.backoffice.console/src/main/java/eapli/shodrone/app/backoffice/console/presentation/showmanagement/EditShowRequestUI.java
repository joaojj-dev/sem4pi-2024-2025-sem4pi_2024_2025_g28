package eapli.shodrone.app.backoffice.console.presentation.showmanagement;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.showmanagement.application.EditShowRequestController;
import eapli.shodrone.showmanagement.domain.entities.ShowRequest;
import eapli.shodrone.showmanagement.domain.valueObjects.*;
import lombok.Setter;

public class EditShowRequestUI extends AbstractUI {

    private final EditShowRequestController controller = new EditShowRequestController();
    @Setter
    private Long showRequestId; // Atributo para armazenar o ID

    @Override
    protected boolean doShow() {
        if (showRequestId == null) {
            System.out.println("No Show Request ID provided.");
            return false;
        }

        ShowRequest showRequest = controller.findShowRequestById(showRequestId);

        if (showRequest == null) {
            System.out.println("Show Request not found.");
            return false;
        }

        System.out.println("Editing Show Request:");
        System.out.println("Enter `-` to keep the current value.");

        String newPlace = Console.readLine("Current Place: " + showRequest.place() + " | New Place:");
        if (!"-".equals(newPlace)) {
            showRequest.updatePlace(new Place(newPlace));
        }

        String newTime = Console.readLine("Current Time: " + showRequest.time() + " | New Time (HH:mm):");
        if (!"-".equals(newTime)) {
            while (true) {
                try {
                    String[] timeParts = newTime.split(":");
                    int hours = Integer.parseInt(timeParts[0]);
                    int minutes = Integer.parseInt(timeParts[1]);
                    showRequest.updateTime(hours, minutes);
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid time format. Please use HH:mm.");
                    newTime = Console.readLine("New Time (HH:mm):");
                }
            }
        }

        String newDuration = Console.readLine("Current Duration: " + showRequest.duration() + " | New Duration (HH:mm):");
        if (!"-".equals(newDuration)) {
            while (true) {
                try {
                    String[] durationParts = newDuration.split(":");
                    int hours = Integer.parseInt(durationParts[0]);
                    int minutes = Integer.parseInt(durationParts[1]);
                    showRequest.updateDuration(hours, minutes);
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid duration format. Please use HH:mm.");
                    newDuration = Console.readLine("New Duration (HH:mm):");
                }
            }
        }

        int newNumberDrones = Console.readInteger("Current Number of Drones: " + showRequest.numberDrones() + " | New Number of Drones (or -1 to keep):");
        if (newNumberDrones != -1) {
            while (true) {
                try {
                    showRequest.updateNumberDrones(new NumberDrones(newNumberDrones));
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println("Invalid number of drones. It cannot be negative. Please try again.");
                    newNumberDrones = Console.readInteger("New Number of Drones:");
                }
            }
        }

        String newDescription = Console.readLine("Current Description: " + showRequest.description() + " | New Description:");
        if (!"-".equals(newDescription)) {
            showRequest.updateDescription(new Description(newDescription));
        }

        String newStatus = Console.readLine("Current Status: " + showRequest.status() + " | New Status:");
        if (!"-".equals(newStatus)) {
            showRequest.updateStatus(ShowRequestStatus.valueOf(newStatus.toUpperCase()));
        }

        controller.updateShowRequest(showRequest);
        System.out.println("Show Request updated successfully.");
        return true;
    }

    @Override
    public String headline() {
        return "Edit Show Request";
    }
}