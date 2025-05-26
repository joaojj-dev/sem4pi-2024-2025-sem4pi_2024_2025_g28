package eapli.shodrone.showmanagement.application;

import eapli.shodrone.showmanagement.domain.ProposalTemplate;
import eapli.shodrone.showmanagement.repositories.ProposalTemplateRepository;
import persistence.PersistenceContext;

public class ConfigureTemplateController {

    private final ProposalTemplateRepository repository = PersistenceContext.repositories().proposalTemplates();

    public void registerTemplate(String templateContent) {
        ProposalTemplate template = new ProposalTemplate(templateContent, "INVALID");
        //template.validate();
        repository.save(template);
    }
}