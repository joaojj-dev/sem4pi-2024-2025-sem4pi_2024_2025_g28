package eapli.shodrone.app.backoffice.console.presentation.showmanagement;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.io.util.Console;
import eapli.shodrone.showmanagement.application.ConfigureTemplateController;
import eapli.shodrone.showmanagement.application.ProposalTemplateService;
import eapli.shodrone.showmanagement.repositories.ProposalTemplateRepository;

import java.io.IOException;
import java.io.File;

public class ConfigureTemplateUI extends AbstractUI {

    private final ProposalTemplateService service;

    public ConfigureTemplateUI(ProposalTemplateRepository repository) {
        this.service = new ProposalTemplateService(repository);
    }

    @Override
    protected boolean doShow() {
        System.out.println("1. Register/Insert proposal templates");
        System.out.println("2. Validate Proposal Template");
        int option = Console.readInteger("Choose an option:");

        switch (option) {
            case 1:
                insertTemplate();
                break;
            case 2:
                validateTemplate();
                break;
            default:
                System.out.println("Invalid option.");
        }
        return true;
    }

    private void insertTemplate() {
        try {
            File folder = new File("shodrone.core/src/main/proposalTemplates");
            File[] files = folder.listFiles((dir, name) -> name.endsWith(".txt"));

            if (files == null || files.length == 0) {
                System.out.println("No templates available to register.");
                return;
            }

            System.out.println("Available templates:");
            for (int i = 0; i < files.length; i++) {
                System.out.println((i + 1) + ". " + files[i].getName());
            }

            int option = Console.readInteger("Choose a template to register (by number):");
            if (option < 1 || option > files.length) {
                System.out.println("Invalid option.");
                return;
            }

            String fileName = files[option - 1].getName();

            boolean alreadyRegistered = service.isTemplateRegistered(fileName);
            if (alreadyRegistered) {
                System.out.println("Template '" + fileName + "' is already registered in the database.");
                return;
            }

            new ConfigureTemplateController().registerTemplate(fileName);
            System.out.println("Template '" + fileName + "' inserted successfully.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void validateTemplate() {
        try {
            var invalidTemplates = service.listInvalidTemplates();

            if (invalidTemplates.isEmpty()) {
                System.out.println("There are no invalid templates to validate.");
                return;
            }

            System.out.println("Invalid Templates available:");
            for (int i = 0; i < invalidTemplates.size(); i++) {
                System.out.println((i + 1) + ". " + invalidTemplates.get(i).content());
            }

            int option = Console.readInteger("Choose a template to validate (by number):");
            if (option < 1 || option > invalidTemplates.size()) {
                System.out.println("Invalid option.");
                return;
            }

            var template = invalidTemplates.get(option - 1);
            boolean isValid = service.validateTemplate(template);
            System.out.println("Template " + template.content() + " is " + (isValid ? "valid" : "invalid"));
        } catch (IOException e) {
            System.out.println("Error validating template: " + e.getMessage());
        }
    }

    @Override
    public String headline() {
        return "Configure Show Proposal Template";
    }
}