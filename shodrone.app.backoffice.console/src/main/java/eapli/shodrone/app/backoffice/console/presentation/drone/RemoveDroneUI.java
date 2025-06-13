package eapli.shodrone.app.backoffice.console.presentation.drone;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.dronemanagement.application.ListDroneService;
import eapli.shodrone.dronemanagement.application.RemoveDroneController;
import eapli.shodrone.dronemanagement.domain.Drone;

public class RemoveDroneUI extends AbstractUI {
    private final ListDroneService controller = new ListDroneService();
    private final RemoveDroneController removeDroneController = new RemoveDroneController();

    @Override
    protected boolean doShow() {

        for (Drone d: controller.ListDrone()) {
            System.out.println(d);
        }

        Integer id = Console.readInteger("Choose Drone ID to remove: ");

        removeDroneController.RemoveDrone(id);

        return false;
    }

    @Override
    public String headline() {
        return "Drones:";
    }
}
