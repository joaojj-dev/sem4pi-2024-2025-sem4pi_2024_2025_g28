package eapli.shodrone.app.backoffice.console.presentation.showmanagement;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.io.util.Console;
import eapli.shodrone.showmanagement.application.ConfigureTemplateController;

public class ConfigureTemplateUI extends AbstractUI {

    private final ConfigureTemplateController controller = new ConfigureTemplateController();

    @Override
    protected boolean doShow() {
        System.out.println("Configuring a new Show Proposal Template...");

        final String templateContent = Console.readLine("Enter the template content:");

        try {
            controller.registerTemplate(templateContent);
            System.out.println("Template registered successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        return true;
    }

    @Override
    public String headline() {
        return "Configure Show Proposal Template";
    }
}