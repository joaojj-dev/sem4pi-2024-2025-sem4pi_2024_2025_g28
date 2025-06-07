package eapli.shodrone.showmanagement.application;

public class ConfigureTemplateController {

    private final ProposalTemplateService service;

    public ConfigureTemplateController(ProposalTemplateService service) {
        this.service = service;
    }

    public void registerTemplate(String fileName) throws Exception {
        service.registerTemplate(fileName);
    }
}