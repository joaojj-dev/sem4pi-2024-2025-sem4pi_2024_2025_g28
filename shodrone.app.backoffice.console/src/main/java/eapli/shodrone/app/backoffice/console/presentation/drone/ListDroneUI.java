package eapli.shodrone.app.backoffice.console.presentation.drone;

import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.dronemanagement.application.ListDroneService;
import eapli.shodrone.dronemanagement.domain.Drone;

public class ListDroneUI extends AbstractUI {
    private final ListDroneService controller = new ListDroneService();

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
