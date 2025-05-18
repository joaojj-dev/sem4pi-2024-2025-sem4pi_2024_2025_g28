package eapli.shodrone.app.backoffice.console.presentation.drone;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.dronemanagement.application.AddDroneModelController;
import eapli.shodrone.dronemanagement.domain.DroneModel;
import eapli.shodrone.dronemanagement.domain.Manufacturer;
import eapli.shodrone.dronemanagement.domain.ModelName;
import eapli.shodrone.dronemanagement.domain.ProgrammingLanguage;

public class AddDroneModelUI extends AbstractUI {
    private final AddDroneModelController controller = new AddDroneModelController();

    @Override
    protected boolean doShow() {

        final ModelName modelName = new ModelName(Console.readLine("Name: "));
        final Manufacturer manufacturer = new Manufacturer(Console.readLine("Manufacturer: "));
        final ProgrammingLanguage programmingLanguage = new ProgrammingLanguage(Console.readLine("Programming Language: "));

        try {
            DroneModel droneModel = this.controller.addDroneModel(modelName, manufacturer, programmingLanguage);
        } catch (final IllegalArgumentException iae) {
            iae.printStackTrace();
        }

        return false;
    }

    @Override
    public String headline() {
        return "Add DroneModel";
    }
}
