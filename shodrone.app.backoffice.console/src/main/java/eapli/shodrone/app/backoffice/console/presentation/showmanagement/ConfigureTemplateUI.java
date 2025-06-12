package eapli.shodrone.app.backoffice.console.presentation.showmanagement;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.io.util.Console;
import eapli.shodrone.showmanagement.application.ConfigureTemplateController;
import eapli.shodrone.showmanagement.application.ProposalTemplateService;
import eapli.shodrone.showmanagement.repositories.ProposalTemplateRepository;

import java.io.File;
import java.util.List;

public class ConfigureTemplateUI extends AbstractUI {

    private final ProposalTemplateService service;

    public ConfigureTemplateUI(ProposalTemplateRepository repository) {
        this.service = new ProposalTemplateService(repository);
    }

    @Override
    protected boolean doShow() {
        insertTemplate();
        return true;
    }

    private void insertTemplate() {
        try {
            List<String> availableTemplates = service.listarTemplatesDisponiveisParaRegisto();

            if (availableTemplates.isEmpty()) {
                System.out.println("No templates available to register.");
                return;
            }

            System.out.println("Available templates:");
            for (int i = 0; i < availableTemplates.size(); i++) {
                System.out.println((i + 1) + ". " + availableTemplates.get(i));
            }

            int option = Console.readInteger("Choose a template to register (by number):");
            if (option < 1 || option > availableTemplates.size()) {
                System.out.println("Invalid option.");
                return;
            }

            String fileName = availableTemplates.get(option - 1);

            new ConfigureTemplateController(service).registerTemplate(fileName);
            System.out.println("Template '" + fileName + "' inserted successfully.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    @Override
    public String headline() {
        return "Configure Show Proposal Template";
    }
}