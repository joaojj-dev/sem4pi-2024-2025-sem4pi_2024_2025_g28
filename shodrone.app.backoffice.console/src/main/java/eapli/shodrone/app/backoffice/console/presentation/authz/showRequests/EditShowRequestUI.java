package eapli.shodrone.app.backoffice.console.presentation.authz.showRequests;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.customermanagement.application.EditShowRequestController;
import eapli.shodrone.customermanagement.domain.ShowRequest;
import lombok.Setter;

public class EditShowRequestUI extends AbstractUI {

    private final EditShowRequestController controller = new EditShowRequestController();
    private Long showRequestId; // Atributo para armazenar o ID

    public void setShowRequestId(Long showRequestId) {
        this.showRequestId = showRequestId;
    }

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
            showRequest.updatePlace(newPlace);
        }

        String newTime = Console.readLine("Current Time: " + showRequest.time() + " | New Time:");
        if (!"-".equals(newTime)) {
            showRequest.updateTime(newTime);
        }

        String newDuration = Console.readLine("Current Duration: " + showRequest.duration() + " | New Duration:");
        if (!"-".equals(newDuration)) {
            showRequest.updateDuration(newDuration);
        }

        int newNumberDrones = Console.readInteger("Current Number of Drones: " + showRequest.numberDrones() + " | New Number of Drones (or -1 to keep):");
        if (newNumberDrones != -1) {
            showRequest.updateNumberDrones(newNumberDrones);
        }

        String newDescription = Console.readLine("Current Description: " + showRequest.description() + " | New Description:");
        if (!"-".equals(newDescription)) {
            showRequest.updateDescription(newDescription);
        }

        String newStatus = Console.readLine("Current Status: " + showRequest.status() + " | New Status:");
        if (!"-".equals(newStatus)) {
            showRequest.updateStatus(newStatus);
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