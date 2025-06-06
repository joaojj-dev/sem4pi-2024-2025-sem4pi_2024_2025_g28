package lapr4;

import eapli.shodrone.customermanagement.domain.Customer;
import eapli.shodrone.showmanagement.domain.entities.ShowProposal;
import eapli.shodrone.showmanagement.domain.entities.ShowRequest;
import eapli.shodrone.showmanagement.domain.valueObjects.ShowProposalStatus;
import eapli.shodrone.showmanagement.repositories.ShowProposalRepository;
import eapli.shodrone.customermanagement.repositories.CustomerRepository;
import persistence.PersistenceContext;
import com.google.gson.*;
import java.time.LocalDate;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.LocalTime;
import java.util.List;

public class CustomerAppServer {
    private static final int PORT = 12345;
    private static final ShowProposalRepository showProposalRepository = PersistenceContext.repositories().showProposals();
    private static final CustomerRepository customerRepository = PersistenceContext.repositories().customers();

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server initialized in Port " + PORT);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                new Thread(new ClientHandler(clientSocket)).start();
            }
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }

    private static class ClientHandler implements Runnable {
        private final Socket clientSocket;

        public ClientHandler(Socket socket) {
            this.clientSocket = socket;
        }

        @Override
        public void run() {
            try (DataInputStream in = new DataInputStream(clientSocket.getInputStream());
                 DataOutputStream out = new DataOutputStream(clientSocket.getOutputStream())) {

                String command;
                while ((command = in.readUTF()) != null) {
                    if (command.equals("LIST_SCHEDULED_SHOWS")) {
                        String jsonRequest = in.readUTF();
                        out.writeUTF(handleListScheduledShows(jsonRequest));
                    } else if (command.equals("ACCEPT_REJECT_PROPOSAL")) {
                        String jsonRequest = in.readUTF();
                        out.writeUTF(acceptOrRejectProposal(jsonRequest));
                    } else if (command.equals("LIST_SHOW_INFO")) {
                        String jsonRequest = in.readUTF();
                        out.writeUTF(handleListShowInfo(jsonRequest));
                    } else {
                        out.writeUTF("Invalid command.");
                    }
                }
            } catch (IOException e) {
                System.out.println("Connection terminated.");
            }
        }

        private static Gson createGsonWithCustomAdapters() {
            return new GsonBuilder()
                    .registerTypeAdapter(LocalDate.class, (JsonSerializer<LocalDate>) (src, typeOfSrc, context) -> new JsonPrimitive(src.toString()))
                    .registerTypeAdapter(LocalDate.class, (JsonDeserializer<LocalDate>) (json, typeOfT, context) -> LocalDate.parse(json.getAsString()))
                    .registerTypeAdapter(LocalTime.class, (JsonSerializer<LocalTime>) (src, typeOfSrc, context) -> new JsonPrimitive(src.toString()))
                    .registerTypeAdapter(LocalTime.class, (JsonDeserializer<LocalTime>) (json, typeOfT, context) -> LocalTime.parse(json.getAsString()))
                    .create();
        }

        private String handleListScheduledShows(String jsonRequest) {
            Gson gson = createGsonWithCustomAdapters();
            JsonObject request = gson.fromJson(jsonRequest, JsonObject.class);

            if (!request.has("vatNumber")) {
                List<Customer> customers = (List<Customer>) customerRepository.findAll();
                JsonArray customersArray = new JsonArray();
                for (Customer customer : customers) {
                    JsonObject customerJson = new JsonObject();
                    customerJson.addProperty("name", customer.name() != null ? customer.name().toString() : "-");
                    customerJson.addProperty("vatNumber", customer.vatNumber() != null ? customer.vatNumber().toString() : "-");
                    customersArray.add(customerJson);
                }
                JsonObject response = new JsonObject();
                response.add("customers", customersArray);
                return gson.toJson(response);
            } else {
                String vatNumber = request.get("vatNumber").getAsString();
                List<ShowProposal> scheduledShows = (List<ShowProposal>) showProposalRepository.findAll();
                JsonArray showsArray = new JsonArray();
                for (ShowProposal proposal : scheduledShows) {
                    ShowRequest showRequest = proposal.showRequest();
                    if (showRequest != null && showRequest.customer() != null
                            && showRequest.customer().vatNumber() != null
                            && showRequest.customer().vatNumber().toString().equals(vatNumber)) {
                        JsonObject showJson = new JsonObject();
                        showJson.addProperty("id", proposal.id());
                        showJson.addProperty("date", proposal.date().toString());
                        showJson.addProperty("time", proposal.time().toString());
                        showJson.addProperty("status", proposal.status().toString());

                        JsonObject showRequestJson = new JsonObject();
                        showRequestJson.addProperty("place", showRequest.place() != null ? showRequest.place().toString() : "-");
                        showRequestJson.addProperty("description", showRequest.description() != null ? showRequest.description().toString() : "-");
                        showRequestJson.addProperty("numberDrones", showRequest.numberDrones() != null ? showRequest.numberDrones().toString() : "-");
                        showRequestJson.addProperty("duration", showRequest.duration() != null ? showRequest.duration().toString() : "-");

                        JsonObject customerJson = new JsonObject();
                        customerJson.addProperty("name", showRequest.customer().name() != null ? showRequest.customer().name().toString() : "-");
                        customerJson.addProperty("vatNumber", showRequest.customer().vatNumber() != null ? showRequest.customer().vatNumber().toString() : "-");
                        showRequestJson.add("customer", customerJson);

                        showJson.add("showRequest", showRequestJson);
                        showsArray.add(showJson);
                    }
                }
                JsonObject response = new JsonObject();
                response.addProperty("message", showsArray.size() > 0 ? "There are scheduled shows!" : "None show scheduled.");
                response.add("shows", showsArray);
                return gson.toJson(response);
            }
        }

        private String acceptOrRejectProposal(String jsonRequest) {
            Gson gson = createGsonWithCustomAdapters();
            JsonObject request = gson.fromJson(jsonRequest, JsonObject.class);

            long proposalId = request.get("proposalId").getAsLong();
            String action = request.get("action").getAsString();
            String feedback = request.has("feedback") ? request.get("feedback").getAsString() : null;

            ShowProposal proposal = showProposalRepository.ofIdentity(proposalId).orElse(null);
            if (proposal == null) {
                JsonObject response = new JsonObject();
                response.addProperty("message", "Proposal not found.");
                return gson.toJson(response);
            }

            if ("accept".equalsIgnoreCase(action)) {
                proposal.modifieStatus(ShowProposalStatus.ACCEPTED);
            } else if ("reject".equalsIgnoreCase(action)) {
                proposal.modifieStatus(ShowProposalStatus.REJECTED);
            } else {
                JsonObject response = new JsonObject();
                response.addProperty("message", "Invalid action.");
                return gson.toJson(response);
            }

            if (feedback != null && !feedback.isBlank()) {
                proposal.addFeedback(feedback);
            }

            showProposalRepository.save(proposal);

            JsonObject response = new JsonObject();
            response.addProperty("message", "Proposal " + action + "ed successfully.");
            return gson.toJson(response);
        }

        private String handleListShowInfo(String jsonRequest) {
            Gson gson = createGsonWithCustomAdapters();
            JsonObject request = gson.fromJson(jsonRequest, JsonObject.class);
            String vatNumber = request.get("vatNumber").getAsString();

            List<ShowProposal> proposals = (List<ShowProposal>) showProposalRepository.findAll();
            JsonArray showsArray = new JsonArray();

            for (ShowProposal proposal : proposals) {
                ShowRequest showRequest = proposal.showRequest();
                if (showRequest != null && showRequest.customer() != null
                        && showRequest.customer().vatNumber() != null
                        && showRequest.customer().vatNumber().toString().equals(vatNumber)) {

                    JsonObject showJson = new JsonObject();
                    showJson.addProperty("id", proposal.id());
                    showJson.addProperty("date", proposal.date().toString());
                    showJson.addProperty("status", proposal.status().toString());
                    showJson.addProperty("duration", showRequest.duration() != null ? showRequest.duration().toString() : "-");
                    showJson.addProperty("totalDrones", proposal.totalDrones());

                    // Figures
                    JsonArray figuresArray = new JsonArray();
                    if (proposal.sequencesOfFigures() != null) {
                        proposal.sequencesOfFigures().forEach(seq -> {
                            if (seq.figures() != null) {
                                seq.figures().forEach(f -> {
                                    if (f != null && f.code() != null) {
                                        figuresArray.add(f.code().toString());
                                    }
                                });
                            }
                        });
                    }
                    showJson.add("figures", figuresArray);

                    showsArray.add(showJson);
                }
            }
            JsonObject response = new JsonObject();
            response.add("shows", showsArray);
            return gson.toJson(response);
        }
    }
}