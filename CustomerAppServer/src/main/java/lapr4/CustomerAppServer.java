package lapr4;

import eapli.shodrone.customermanagement.domain.Customer;
import eapli.shodrone.dronemanagement.domain.Drone;
import eapli.shodrone.figuremanagement.domain.Figure;
import eapli.shodrone.showmanagement.domain.entities.ShowProposal;
import eapli.shodrone.showmanagement.domain.entities.ShowRequest;
import eapli.shodrone.showmanagement.domain.valueObjects.ShowProposalStatus;
import eapli.shodrone.showmanagement.repositories.ShowProposalRepository;
import persistence.PersistenceContext;
import com.google.gson.*;
import java.lang.reflect.Type;
import java.time.LocalDate;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CustomerAppServer {
    private static final int PORT = 12345;
    private static final ShowProposalRepository showProposalRepository = PersistenceContext.repositories().showProposals();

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
                    if (command.equals("LIST_CUSTOMERS")) {
                        out.writeUTF(listCustomers());
                    } else if (command.startsWith("LIST_SHOWS_FOR_CUSTOMER")) {
                        String vatNumber = command.split(" ")[1];
                        out.writeUTF(listShowsForCustomer(vatNumber));
                    } else if (command.equals("LIST_SCHEDULED_SHOWS")) {
                        out.writeUTF(listScheduledShows());
                    } else if (command.equals("ACCEPT_REJECT_PROPOSAL")) { // Corrigir a lógica aqui
                        String jsonRequest = in.readUTF();
                        out.writeUTF(acceptOrRejectProposal(jsonRequest));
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
                    .registerTypeAdapter(LocalDate.class, new JsonSerializer<LocalDate>() {
                        @Override
                        public JsonElement serialize(LocalDate src, Type typeOfSrc, JsonSerializationContext context) {
                            return new JsonPrimitive(src.toString());
                        }
                    })
                    .registerTypeAdapter(LocalDate.class, new JsonDeserializer<LocalDate>() {
                        @Override
                        public LocalDate deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
                            return LocalDate.parse(json.getAsString());
                        }
                    })
                    .registerTypeAdapter(LocalTime.class, new JsonSerializer<LocalTime>() {
                        @Override
                        public JsonElement serialize(LocalTime src, Type typeOfSrc, JsonSerializationContext context) {
                            return new JsonPrimitive(src.toString());
                        }
                    })
                    .registerTypeAdapter(LocalTime.class, new JsonDeserializer<LocalTime>() {
                        @Override
                        public LocalTime deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
                            return LocalTime.parse(json.getAsString());
                        }
                    })
                    .create();
        }

        private String listScheduledShows() {
            List<ShowProposal> scheduledShows = (List<ShowProposal>) showProposalRepository.findAll();
            Gson gson = createGsonWithCustomAdapters();

            if (scheduledShows.isEmpty()) {
                return gson.toJson("None show scheduled.");
            }

            JsonArray showsArray = new JsonArray();
            for (ShowProposal proposal : scheduledShows) {
                JsonObject showJson = new JsonObject();
                showJson.addProperty("id", proposal.identity());
                showJson.addProperty("date", proposal.date().toString());
                showJson.addProperty("time", proposal.time().toString());
                showJson.addProperty("status", proposal.status().toString());

                JsonObject showRequestJson = new JsonObject();
                ShowRequest showRequest = proposal.showRequest();
                if (showRequest != null) {
                    showRequestJson.addProperty("place", showRequest.place() != null ? showRequest.place().toString() : "-");
                    showRequestJson.addProperty("description", showRequest.description() != null ? showRequest.description().toString() : "-");
                    showRequestJson.addProperty("numberDrones", showRequest.numberDrones() != null ? showRequest.numberDrones().toString() : "-");
                    showRequestJson.addProperty("duration", showRequest.duration() != null ? showRequest.duration().toString() : "-");

                    JsonObject customerJson = new JsonObject();
                    Customer customer = showRequest.customer();
                    if (customer != null) {
                        customerJson.addProperty("name", customer.name() != null ? customer.name().toString() : "-");
                        customerJson.addProperty("vatNumber", customer.vatNumber() != null ? customer.vatNumber().toString() : "-");
                    }
                    showRequestJson.add("customer", customerJson);
                }
                showJson.add("showRequest", showRequestJson);
                showsArray.add(showJson);
            }

            JsonObject response = new JsonObject();
            response.addProperty("message", "There are scheduled shows!");
            response.add("shows", showsArray);

            return gson.toJson(response);
        }

        private String acceptOrRejectProposal(String jsonRequest) {
            Gson gson = createGsonWithCustomAdapters();
            JsonObject request = gson.fromJson(jsonRequest, JsonObject.class);

            long proposalId = request.get("proposalId").getAsLong();
            String action = request.get("action").getAsString(); // "accept" ou "reject"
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

        private String listCustomers() {
            Gson gson = createGsonWithCustomAdapters();
            var customers = PersistenceContext.repositories().customers().findAll();
            List<Customer> customerList = new ArrayList<>();
            customers.forEach(customerList::add);

            // Sort by name
            customerList.sort(Comparator.comparing(c -> c.name().toString()));

            JsonArray array = new JsonArray();
            for (Customer c : customerList) {
                JsonObject obj = new JsonObject();
                obj.addProperty("name", c.name().toString());
                obj.addProperty("vatNumber", c.vatNumber().toString());
                array.add(obj);
            }
            return gson.toJson(array);
        }

        private String listShowsForCustomer(String vatNumber) {
            Gson gson = createGsonWithCustomAdapters();
            List<ShowProposal> shows = (List<ShowProposal>) showProposalRepository.findAll();
            JsonArray array = new JsonArray();
            for (ShowProposal s : shows) {
                if (s.showRequest().customer().vatNumber().toString().equals(vatNumber)) {
                    JsonObject obj = new JsonObject();
                    obj.addProperty("id", s.identity());
                    obj.addProperty("date", s.date().toString());
                    obj.addProperty("status", s.status().toString());

                    // Duration
                    if (s.showRequest().duration() != null) {
                        obj.addProperty("duration", s.showRequest().duration().toString());
                    }

                    // Total Drones (não há lista de drones, só o total)
                    obj.addProperty("totalDrones", s.totalDrones());

                    // Figures
                    JsonArray figuresArray = new JsonArray();
                    if (s.sequencesOfFigures() != null) {
                        for (var seq : s.sequencesOfFigures()) {
                            if (seq.figures() != null) {
                                for (Figure f : seq.figures()) {
                                    if (f != null && f.code() != null) {
                                        figuresArray.add(f.code().toString());
                                    }
                                }
                            }
                        }
                    }
                    obj.add("figures", figuresArray);

                    array.add(obj);
                }
            }
            return gson.toJson(array);
        }
    }
}