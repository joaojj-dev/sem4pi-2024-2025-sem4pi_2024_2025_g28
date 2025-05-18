package eapli.shodrone.app.backoffice.console.presentation.drone;

import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.dronemanagement.application.ListDroneModelController;
import eapli.shodrone.dronemanagement.domain.DroneModel;

public class ListDroneModelUI extends AbstractUI {
    private final ListDroneModelController controller = new ListDroneModelController();

    @Override
    protected boolean doShow() {

        for (DroneModel d: controller.ListDroneModel()) {
            System.out.println(d);
        }

        return false;
    }

    @Override
    public String headline() {
        return "Drone Models:";
    }
}
