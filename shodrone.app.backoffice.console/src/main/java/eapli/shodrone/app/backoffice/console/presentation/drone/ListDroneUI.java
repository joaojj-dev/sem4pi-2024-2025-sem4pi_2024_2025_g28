package eapli.shodrone.app.backoffice.console.presentation.drone;

import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.dronemanagement.application.ListDroneController;
import eapli.shodrone.dronemanagement.application.ListDroneModelController;
import eapli.shodrone.dronemanagement.domain.Drone;
import eapli.shodrone.dronemanagement.domain.DroneModel;

public class ListDroneUI extends AbstractUI {
    private final ListDroneController controller = new ListDroneController();

    @Override
    protected boolean doShow() {

        for (Drone d: controller.ListDrone()) {
            System.out.println(d);
        }

        return false;
    }

    @Override
    public String headline() {
        return "Drones:";
    }
}
