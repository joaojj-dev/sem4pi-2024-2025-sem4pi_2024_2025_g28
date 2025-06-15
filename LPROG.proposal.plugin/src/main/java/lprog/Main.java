package lprog;

import eapli.shodrone.customermanagement.repositories.CustomerRepository;
import eapli.shodrone.dronemanagement.domain.Drone;
import eapli.shodrone.showmanagement.domain.ProposalTemplate;
import eapli.shodrone.showmanagement.domain.entities.SequenceOfFigures;
import eapli.shodrone.showmanagement.repositories.ProposalTemplateRepository;
import eapli.shodrone.showmanagement.repositories.ShowProposalRepository;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;
import persistence.PersistenceContext;
import plugin.ProposalPlugin;
import plugin.PluginLoader;
import plugin.impl.ProposalTemplateFillVisitor;
import plugin.impl.ProposalTemplatePlugin;
import plugin.impl.ShowProposalValidator;
import plugin.impl.ShowProposalDocPlugin;

import eapli.shodrone.customermanagement.domain.Customer;
import eapli.shodrone.showmanagement.domain.entities.ShowProposal;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        try {
            PluginLoader loader = new PluginLoader();
            loader.registerPlugin(new ProposalTemplatePlugin());

            Path resourcesPath = Paths.get("shodrone.core/src/main/proposalTemplates");

            ProposalTemplateRepository templateRepo = PersistenceContext.repositories().proposalTemplates();
            Set<String> nomesBD = new HashSet<>();
            for (ProposalTemplate t : templateRepo.findAll()) {
                nomesBD.add(t.content());
            }

            List<String> files = Files.list(resourcesPath)
                    .filter(Files::isRegularFile)
                    .map(path -> path.getFileName().toString())
                    .filter(nome -> nome.endsWith(".txt"))
                    .filter(nome -> !nome.contains("showgen"))
                    .filter(nomesBD::contains)
                    .collect(Collectors.toList());

            if (files.isEmpty()) {
                System.out.println("No file found on folder proposalTemplates.");
                return;
            }

            System.out.println("Available Proposal Template Files:");
            for (int i = 0; i < files.size(); i++) {
                System.out.printf("%d - %s%n", i + 1, files.get(i));
            }

            Scanner scanner = new Scanner(System.in);
            System.out.print("Select the template (by number): ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice < 1 || choice > files.size()) {
                System.out.println("Invalid option.");
                return;
            }

            String selectedFile = files.get(choice - 1);
            String inputFile = resourcesPath.resolve(selectedFile).toString();
            String program = Files.readString(Paths.get(inputFile));

            ProposalPlugin plugin = loader.getPluginByLanguage("ProposalTemplate");
            if (plugin == null) {
                System.out.println("Plugin for the language “ProposalTemplate” not found.");
                return;
            }
            if (!plugin.validateProgram(program)) {
                System.out.println("Invalid template according to grammar.");
                return;
            }

            List<Customer> customers = buscarClientesDaBaseDeDados();
            if (customers.isEmpty()) {
                System.out.println("No customers registered.");
                return;
            }
            System.out.println("Available clients:");
            for (int i = 0; i < customers.size(); i++) {
                String vat = customers.get(i).vatNumber().toString();
                String name = customers.get(i).name().toString();
                System.out.printf("%d - VAT: %s | Name: %s%n", i + 1, vat, name);
            }
            System.out.print("Select the customer (by number): ");
            int clienteIdx = scanner.nextInt() - 1;
            if (clienteIdx < 0 || clienteIdx >= customers.size()) {
                System.out.println("Invalid customer.");
                return;
            }
            Customer cliente = customers.get(clienteIdx);

            List<ShowProposal> shows = buscarShowProposalsDoCliente(cliente);
            if (shows.isEmpty()) {
                System.out.println("No shows available for the selected customer.");
                return;
            }
            System.out.println("Available Shows:");
            for (int i = 0; i < shows.size(); i++) {
                System.out.printf("%d - %s%n", i + 1, shows.get(i).toString());
            }
            System.out.print("Select the show (by number): ");
            int showIdx = scanner.nextInt() - 1;
            if (showIdx < 0 || showIdx >= shows.size()) {
                System.out.println("Invalid show.");
                return;
            }
            ShowProposal show = shows.get(showIdx);

            Map<String, String> data = preencherMapaComDadosDoShow(show, program);

            try {
                ShowProposalValidator.validate(data);
            } catch (Exception e) {
                System.err.println("Validation error: " + e.getMessage());
                return;
            }

            ProposalTemplateLexer lexer = new ProposalTemplateLexer(CharStreams.fromString(program));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            ProposalTemplateParser parser = new ProposalTemplateParser(tokens);

            parser.removeErrorListeners();
            parser.addErrorListener(new BaseErrorListener() {
                @Override
                public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol, int line, int charPositionInLine, String msg, RecognitionException e) {
                    System.err.printf("Syntax error on line %d:%d - %s%n", line, charPositionInLine, msg);
                }
            });

            ParseTree tree = parser.program();

            ProposalTemplateFillVisitor fillVisitor = new ProposalTemplateFillVisitor(data);
            StringBuilder filledDoc = fillVisitor.visit(tree);

            String baseName = selectedFile.endsWith(".txt")
                    ? selectedFile.substring(0, selectedFile.length() - 4)
                    : selectedFile;
            String outputFile = resourcesPath.resolve(baseName + "_showgen" + show.id() + ".txt").toString();
            Files.writeString(Paths.get(outputFile), filledDoc.toString());
            System.out.println("Show Proposal document generated in: " + outputFile);

            loader.registerPlugin(new ShowProposalDocPlugin());
            ProposalPlugin docPlugin = loader.getPluginByLanguage("ShowProposalDoc");
            String outputContent = Files.readString(Paths.get(outputFile));
            if (docPlugin != null) {
                if (docPlugin.validateProgram(outputContent)) {
                    System.out.println("NOTIFICATION: The file generated is valid according to grammar ShowProposalDoc.");
                } else {
                    System.err.println("Error: The generated file is NOT valid according to the ShowProposalDoc grammar.");
                }
            } else {
                System.err.println("Plugin ShowProposalDoc not found.");
            }

        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
        }
    }

    private static List<Customer> buscarClientesDaBaseDeDados() {
        CustomerRepository customerRepository = PersistenceContext.repositories().customers();
        List<Customer> customers = (List<Customer>) customerRepository.findAll();
        return customers;
    }

    private static List<ShowProposal> buscarShowProposalsDoCliente(Customer cliente) {
        ShowProposalRepository showProposalRepository = PersistenceContext.repositories().showProposals();
        List<ShowProposal> shows = (List<ShowProposal>) showProposalRepository.findAll();
        String vat = cliente.vatNumber().toString();
        List<ShowProposal> filtered = new ArrayList<>();
        for (ShowProposal show : shows) {
            if (show.showRequest().customer().vatNumber().toString().equals(vat)) {
                filtered.add(show);
            }
        }
        return filtered;
    }

    private static Map<String, String> preencherMapaComDadosDoShow(ShowProposal show, String program) {
        Map<String, String> data = new HashMap<>();
        data.put("[Company name]", show.showRequest().customer().name().toString());
        data.put("[Address with postal code and country]", show.showRequest().customer().address().toString());
        data.put("[VAT Number]", show.showRequest().customer().vatNumber().toString());
        data.put("[proposal number]", show.id().toString());
        data.put("[date]", show.date().toString());
        data.put("[CRM Manager Name]", show.collaboratorName());
        String insuranceKey = program.contains("[insurance amount]") ? "[insurance amount]" : "[valor do seguro]";
        data.put(insuranceKey, String.valueOf(show.insurance()));
        data.put("[link to show's simulation video]", show.videoLink());
        data.put("[show proposal number]", show.id().toString());
        data.put("[GPS coordinates of the location]", show.showRequest().place().toString());
        data.put("[date of the event]", show.date().toString());
        data.put("[time of the event]", show.time().toString());
        data.put("[duration]", String.valueOf(show.showRequest().duration()));

        Map<String, Integer> modeloQtd = new LinkedHashMap<>();
        for (Drone drone : show.drones()) {
            String nomeModelo = drone.droneModel().ModelName().toString();
            modeloQtd.put(nomeModelo, modeloQtd.getOrDefault(nomeModelo, 0) + 1);
        }
        List<String> modelosList = new ArrayList<>();
        List<String> quantidadesList = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : modeloQtd.entrySet()) {
            modelosList.add(entry.getKey());
            quantidadesList.add(String.valueOf(entry.getValue()));
        }
        data.put("[model]", String.join("\n", modelosList));
        data.put("[quantity]", String.join("\n", quantidadesList));

        StringBuilder posicoes = new StringBuilder();
        StringBuilder descricoes = new StringBuilder();
        for (SequenceOfFigures seq : show.sequencesOfFigures()) {
            String sequence = seq.sequence().toString();
            for (var fig : seq.figures()) {
                posicoes.append(sequence).append("\n");
                descricoes.append(fig.description().toString()).append("\n");
            }
        }
        data.put("[position in show]", posicoes.toString().trim());
        data.put("[figure name]", descricoes.toString().trim());

        return data;
    }
}