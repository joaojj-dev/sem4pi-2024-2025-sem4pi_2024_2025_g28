package lprog;

import eapli.shodrone.customermanagement.repositories.CustomerRepository;
import eapli.shodrone.showmanagement.repositories.ShowProposalRepository;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;
import persistence.PersistenceContext;
import plugin.ProposalPlugin;
import plugin.PluginLoader;
import plugin.impl.ProposalTemplateFillVisitor;
import plugin.impl.ProposalTemplatePlugin;
import plugin.impl.ShowProposalValidator;

import eapli.shodrone.customermanagement.domain.Customer;
import eapli.shodrone.showmanagement.domain.entities.ShowProposal;
import eapli.shodrone.showmanagement.domain.entities.ShowRequest;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        try {
            PluginLoader loader = new PluginLoader();
            loader.registerPlugin(new ProposalTemplatePlugin());

            Path resourcesPath = Paths.get("LPROG.proposal.plugin/src/main/proposalTemplates");
            List<String> files = Files.list(resourcesPath)
                    .filter(Files::isRegularFile)
                    .map(path -> path.getFileName().toString())
                    .toList();

            if (files.isEmpty()) {
                System.out.println("Nenhum ficheiro encontrado na pasta src/main/resources.");
                return;
            }

            System.out.println("Ficheiros de template disponíveis:");
            for (int i = 0; i < files.size(); i++) {
                System.out.printf("%d - %s%n", i + 1, files.get(i));
            }

            Scanner scanner = new Scanner(System.in);
            System.out.print("Selecione o número do ficheiro de template: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice < 1 || choice > files.size()) {
                System.out.println("Escolha inválida.");
                return;
            }

            String selectedFile = files.get(choice - 1);
            String inputFile = resourcesPath.resolve(selectedFile).toString();
            String program = Files.readString(Paths.get(inputFile));

            // Validação do template com a gramática
            ProposalPlugin plugin = loader.getPluginByLanguage("ProposalTemplate");
            if (plugin == null) {
                System.out.println("Plugin para a linguagem 'ProposalTemplate' não encontrado.");
                return;
            }
            if (!plugin.validateProgram(program)) {
                System.out.println("Template inválido segundo a gramática.");
                return;
            }

            // --- Obter clientes do core ---
            List<Customer> customers = buscarClientesDaBaseDeDados();
            if (customers.isEmpty()) {
                System.out.println("Não há clientes registados.");
                return;
            }
            System.out.println("Clientes disponíveis:");
            for (int i = 0; i < customers.size(); i++) {
                System.out.printf("%d - %s%n", i + 1, customers.get(i).toString());
            }
            System.out.print("Selecione o número do cliente: ");
            int clienteIdx = scanner.nextInt() - 1;
            if (clienteIdx < 0 || clienteIdx >= customers.size()) {
                System.out.println("Cliente inválido.");
                return;
            }
            Customer cliente = customers.get(clienteIdx);

            // --- Obter shows do cliente ---
            List<ShowProposal> shows = buscarShowProposalsDoCliente(cliente);
            if (shows.isEmpty()) {
                System.out.println("Não há shows para este cliente.");
                return;
            }
            System.out.println("Shows disponíveis:");
            for (int i = 0; i < shows.size(); i++) {
                System.out.printf("%d - %s%n", i + 1, shows.get(i).toString());
            }
            System.out.print("Selecione o número do show: ");
            int showIdx = scanner.nextInt() - 1;
            if (showIdx < 0 || showIdx >= shows.size()) {
                System.out.println("Show inválido.");
                return;
            }
            ShowProposal show = shows.get(showIdx);

            // --- Preencher mapa de placeholders com dados do show ---
            Map<String, String> data = preencherMapaComDadosDoShow(show);

            // Validação dos dados
            try {
                ShowProposalValidator.validate(data);
            } catch (Exception e) {
                System.err.println("Erro de validação: " + e.getMessage());
                return;
            }

            // Geração do documento preenchido
            ProposalTemplateLexer lexer = new ProposalTemplateLexer(CharStreams.fromString(program));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            ProposalTemplateParser parser = new ProposalTemplateParser(tokens);

            parser.removeErrorListeners();
            parser.addErrorListener(new BaseErrorListener() {
                @Override
                public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol, int line, int charPositionInLine, String msg, RecognitionException e) {
                    System.err.printf("Erro de sintaxe na linha %d:%d - %s%n", line, charPositionInLine, msg);
                }
            });

            ParseTree tree = parser.program();

            ProposalTemplateFillVisitor fillVisitor = new ProposalTemplateFillVisitor(data);
            StringBuilder filledDoc = fillVisitor.visit(tree);

            // Guardar o ficheiro gerado
            String outputFile = resourcesPath.resolve(selectedFile.replace(".txt", "_showgen.txt")).toString();
            Files.writeString(Paths.get(outputFile), filledDoc.toString());
            System.out.println("Documento gerado em: " + outputFile);

        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }
    }

    // --- Métodos auxiliares (a implementar conforme o teu core) ---

    private static List<Customer> buscarClientesDaBaseDeDados() {
        CustomerRepository customerRepository = PersistenceContext.repositories().customers();
        List<Customer> customers = (List<Customer>) customerRepository.findAll();
        return customers;
    }

    private static List<ShowProposal> buscarShowProposalsDoCliente(Customer cliente) {
        ShowProposalRepository showProposalRepository = PersistenceContext.repositories().showProposals();
        List<ShowProposal> shows = (List<ShowProposal>) showProposalRepository.findAll();
        return shows;
    }

    private static Map<String, String> preencherMapaComDadosDoShow(ShowProposal show) {
        Map<String, String> data = new HashMap<>();
        // Exemplo de preenchimento (ajusta conforme os teus getters e placeholders)
        data.put("[Company name]", show.showRequest().customer().name().toString());
        data.put("[Address with postal code and country]", show.showRequest().customer().address().toString());
        data.put("[VAT Number]", show.showRequest().customer().vatNumber().toString());
        data.put("[proposal number]", show.id().toString());
        data.put("[date]", show.date().toString());
        data.put("[CRM Manager Name]", "NOME_CRM_MANAGER"); // Ajusta conforme necessário
        data.put("[valor do seguro]", "VALOR_SEGURO"); // Ajusta conforme necessário
        data.put("[link to show's simulation video]", show.videoLink());
        data.put("[show proposal number]", show.id().toString());
        data.put("[GPS coordinates of the location]", show.showRequest().place().toString());
        data.put("[date of the event]", show.date().toString());
        data.put("[time of the event]", show.time().toString());
        data.put("[duration]", String.valueOf(show.showRequest().duration()));
        data.put("[model]", "MODELO_DRONE"); // Ajusta conforme necessário
        data.put("[quantity]", String.valueOf(show.totalDrones()));
        data.put("[position in show]", "POSICAO"); // Ajusta conforme necessário
        data.put("[figure name]", "NOME_FIGURA"); // Ajusta conforme necessário
        return data;
    }
}