package eapli.shodrone.app.backoffice.console.presentation.drone;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.dronemanagement.application.AddMaintenanceRecordController;
import eapli.shodrone.dronemanagement.application.AddMaintenanceTypeController;
import eapli.shodrone.dronemanagement.application.ListDroneService;
import eapli.shodrone.dronemanagement.application.ListMaintenanceTypeService;
import eapli.shodrone.dronemanagement.domain.Drone;
import eapli.shodrone.dronemanagement.domain.DroneModel;
import eapli.shodrone.dronemanagement.domain.MaintenanceType;

public class AddMaintenanceRecordUI extends AbstractUI {
    private final AddMaintenanceRecordController controller = new AddMaintenanceRecordController();
    private final ListMaintenanceTypeService listMaintenanceTypeService = new ListMaintenanceTypeService();
    private final ListDroneService listDroneService = new ListDroneService();


    @Override
    protected boolean doShow() {
        String description = Console.readLine("MaintenanceRecordDescription");

        Iterable<MaintenanceType> listTypes = listMaintenanceTypeService.listMaintenanceType();
        if (!listTypes.iterator().hasNext()) {
            throw new IllegalArgumentException("There is no maintenance type to select");
        }

        for(MaintenanceType type : listTypes){
            System.out.println(type);
        }

        int idType = Console.readInteger("Enter Maintenance Type ID:");

        while (!listMaintenanceTypeService.ExistsMaintenanceType(idType)) {
            idType = Console.readInteger("Invalid enter new Maintenance Type ID:");
        }

        Iterable<Drone> listDrones = listDroneService.ListDrone();
        if (!listDrones.iterator().hasNext()) {
            throw new IllegalArgumentException("There is no drone to select");
        }

        for(Drone drone : listDrones){
            System.out.println(drone);
        }

        int idDrone = Console.readInteger("Enter Drone ID:");

        while (!listDroneService.ExistsDrone(idDrone)) {
            idDrone = Console.readInteger("Invalid enter new Drone ID:");
        }

        try {
            this.controller.addMaintenanceRecord(description, idType, idDrone);
        } catch (final IllegalArgumentException iae) {
            iae.printStackTrace();
        }

        return false;
    }

    @Override
    public String headline() {
        return "Add MaintenanceRecord";
    }
}
