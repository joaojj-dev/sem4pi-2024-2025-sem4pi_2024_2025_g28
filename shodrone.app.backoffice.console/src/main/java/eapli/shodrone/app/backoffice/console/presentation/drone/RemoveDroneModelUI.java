package eapli.shodrone.app.backoffice.console.presentation.drone;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.dronemanagement.application.ListDroneModelController;
import eapli.shodrone.dronemanagement.application.RemoveDroneModelController;
import eapli.shodrone.dronemanagement.domain.DroneModel;

public class RemoveDroneModelUI extends AbstractUI {
    private final ListDroneModelController controller = new ListDroneModelController();
    private final RemoveDroneModelController removeDroneModelController = new RemoveDroneModelController();

    @Override
    protected boolean doShow() {

        for (DroneModel d: controller.ListDroneModel()) {
            System.out.println(d);
        }

        Integer id = Console.readInteger("Choose Drone Model ID to remove: ");

        removeDroneModelController.RemoveDroneModel(id);

        return false;
    }

    @Override
    public String headline() {
        return "DroneModels:";
    }
}
