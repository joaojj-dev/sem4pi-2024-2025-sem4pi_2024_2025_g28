package eapli.shodrone.showmanagement.application;

public class ConfigureTemplateController {

    private final ConfigureTemplateService service;

    public ConfigureTemplateController(ConfigureTemplateService service) {
        this.service = service;
    }

    public void registerTemplate(String fileName) throws Exception {
        service.registerTemplate(fileName);
    }
}