package eapli.shodrone.showmanagement.application;

import eapli.shodrone.showmanagement.domain.ProposalTemplate;
import eapli.shodrone.showmanagement.repositories.ProposalTemplateRepository;

import java.io.File;
import java.nio.file.Files;
import java.util.stream.StreamSupport;

public class ProposalTemplateService {
    private static final String TEMPLATE_FOLDER = "shodrone.core/src/main/proposalTemplates";
    private final ProposalTemplateRepository repository;

    public ProposalTemplateService(ProposalTemplateRepository repository) {
        this.repository = repository;
    }

    public void registerTemplate(String fileName) throws Exception {
        if (isTemplateRegistered(fileName)) {
            throw new Exception("Template already registered.");
        }
        File file = new File(TEMPLATE_FOLDER, fileName);
        if (!file.exists()) {
            throw new Exception("File does not exist.");
        }
        String content = Files.readString(file.toPath()).trim();
        if (content.isEmpty()) {
            throw new Exception("Selected file empty and cannot be registered.");
        }
        ProposalTemplate template = new ProposalTemplate(fileName);
        repository.save(template);
    }

    public boolean isTemplateRegistered(String fileName) {
        return StreamSupport.stream(repository.findAll().spliterator(), false)
                .anyMatch(template -> template.content().equals(fileName));
    }
}