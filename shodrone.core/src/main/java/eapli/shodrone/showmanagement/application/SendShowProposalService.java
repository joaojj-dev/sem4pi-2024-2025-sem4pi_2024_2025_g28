package eapli.shodrone.showmanagement.application;

import eapli.shodrone.customermanagement.domain.Customer;
import eapli.shodrone.customermanagement.repositories.CustomerRepository;
import persistence.PersistenceContext;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Collectors;

public class SendShowProposalService {

    private final CustomerRepository customerRepo = PersistenceContext.repositories().customers();

    public List<Customer> listCustomers() {
        return (List<Customer>) customerRepo.findAll();
    }

    public List<Path> listCustomerProposals(Customer customer) {
        Path templatesPath = Paths.get("shodrone.core/src/main/proposalTemplates");
        String vat = customer.vatNumber().toString();
        try {
            return Files.list(templatesPath)
                    .filter(Files::isRegularFile)
                    .filter(path -> path.getFileName().toString().contains("showgen"))
                    .filter(path -> {
                        try {
                            return Files.readString(path).contains(vat);
                        } catch (IOException e) {
                            return false;
                        }
                    })
                    .collect(Collectors.toList());
        } catch (IOException e) {
            throw new RuntimeException("Error listing proposals", e);
        }
    }

    public void moveProposalToInbox(Path proposalFile) {
        Path dest = Paths.get("shodrone.core/src/main/customerInbox", proposalFile.getFileName().toString());
        try {
            Files.move(proposalFile, dest, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException("Error moving file", e);
        }
    }
}