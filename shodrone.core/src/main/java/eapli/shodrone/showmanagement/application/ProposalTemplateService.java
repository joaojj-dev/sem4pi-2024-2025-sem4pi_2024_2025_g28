package eapli.shodrone.showmanagement.application;

import eapli.shodrone.showmanagement.domain.ProposalTemplate;
import eapli.shodrone.showmanagement.repositories.ProposalTemplateRepository;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.stream.StreamSupport;

public class ProposalTemplateService {

    private static final String TEMPLATE_FOLDER = "shodrone.core/src/main/proposalTemplates";
    private final ProposalTemplateRepository repository;

    public ProposalTemplateService(ProposalTemplateRepository repository) {
        this.repository = repository;
    }

    public boolean validateTemplate(ProposalTemplate template) throws IOException {
        File file = new File(TEMPLATE_FOLDER, template.content());
        if (!file.exists()) {
            throw new IOException("File not found: " + file.getAbsolutePath());
        }

        String content = Files.readString(file.toPath());
        //System.out.println("File content: " + content);

        long bracketCount = content.chars().filter(ch -> ch == '[' || ch == ']').count();
        //System.out.println("Total number of []: " + bracketCount);

        boolean isValid = bracketCount == 14; // // 7 spaces = 14 7'[' e 7']' (ver proposal nº1 pk tou me a guiar por aí) e AINDA NÃO TEM OS DADOS TODOS!!
        template.setState(isValid ? "VALID" : "INVALID");
        repository.save(template);

        return isValid;
    }

    public List<ProposalTemplate> listInvalidTemplates() {
        return repository.findByState("INVALID");
    }

    public boolean isTemplateRegistered(String fileName) {
        return StreamSupport.stream(repository.findAll().spliterator(), false)
                .anyMatch(template -> template.content().equals(fileName));
    }
}