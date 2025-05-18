package eapli.shodrone.app.backoffice.console.presentation.drone;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.dronemanagement.application.AddDroneController;
import eapli.shodrone.dronemanagement.application.GetDroneModelController;
import eapli.shodrone.dronemanagement.application.ListDroneModelController;
import eapli.shodrone.dronemanagement.domain.Drone;
import eapli.shodrone.dronemanagement.domain.DroneModel;
import eapli.shodrone.dronemanagement.domain.SerialNumber;
import eapli.shodrone.dronemanagement.domain.Status;

import java.util.Arrays;

public class AddDroneUI extends AbstractUI {
    private final AddDroneController controller = new AddDroneController();
    private final ListDroneModelController listController = new ListDroneModelController();
    private final GetDroneModelController getDroneModelController = new GetDroneModelController();

    @Override
    protected boolean doShow() {

        SerialNumber serialNumber = new SerialNumber(Console.readLine("Enter serial number: "));
        System.out.println("Status:");
        System.out.println(Arrays.toString(Status.values()));
        Status status = Status.valueOf(Console.readLine("Enter status: "));

        System.out.println("Drone Models:");
        Iterable<DroneModel> droneModels = listController.ListDroneModel();
        if (!droneModels.iterator().hasNext()) {
            throw new IllegalArgumentException("There is no drone model to select");
        }
        for(DroneModel droneModel : droneModels){
            System.out.println(droneModel);
        }

        DroneModel droneModel = getDroneModelController.getDroneModel(
                Console.readInteger("Enter Drone Models ID:")
        );

        if(droneModel == null){
            throw new IllegalArgumentException("Drone Model not found");
        }

        try {
            Drone drone = this.controller.addDrone(serialNumber, status, droneModel);
        } catch (final IllegalArgumentException iae) {
            iae.printStackTrace();
        }

        return false;
    }

    @Override
    public String headline() {
        return "Add Drone";
    }
}
