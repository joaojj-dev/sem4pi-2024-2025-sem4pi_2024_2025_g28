package lapr4;

import eapli.shodrone.customermanagement.domain.Customer;
import eapli.shodrone.showmanagement.domain.entities.ShowProposal;
import eapli.shodrone.showmanagement.domain.entities.ShowRequest;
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
                    if (command.equals("LIST_SCHEDULED_SHOWS")) {
                        out.writeUTF(listScheduledShows());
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
                            return new JsonPrimitive(src.toString()); // Serializa como String (ISO-8601)
                        }
                    })
                    .registerTypeAdapter(LocalDate.class, new JsonDeserializer<LocalDate>() {
                        @Override
                        public LocalDate deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
                            return LocalDate.parse(json.getAsString()); // Desserializa a partir de String
                        }
                    })
                    .registerTypeAdapter(LocalTime.class, new JsonSerializer<LocalTime>() {
                        @Override
                        public JsonElement serialize(LocalTime src, Type typeOfSrc, JsonSerializationContext context) {
                            return new JsonPrimitive(src.toString()); // Serializa como String (HH:mm:ss)
                        }
                    })
                    .registerTypeAdapter(LocalTime.class, new JsonDeserializer<LocalTime>() {
                        @Override
                        public LocalTime deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
                            return LocalTime.parse(json.getAsString()); // Desserializa a partir de String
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
    }
}