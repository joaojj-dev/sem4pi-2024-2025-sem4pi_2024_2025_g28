package lprog;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.time.LocalTime;
import java.util.Scanner;
import com.google.gson.*;
import java.lang.reflect.Type;
import java.time.LocalDate;

public class CustomerApp {
    private static final String SERVER_ADDRESS = "127.0.0.1";
    private static final int SERVER_PORT = 12345;

    public static void main(String[] args) {
        try (Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT);
             DataInputStream in = new DataInputStream(socket.getInputStream());
             DataOutputStream out = new DataOutputStream(socket.getOutputStream());
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Connected to server.");

            while (true) {
                System.out.println("\nChoose an option:");
                System.out.println("1. List Scheduled Shows of a Customer");
                System.out.println("2. Accept/Reject Proposal");
                System.out.println("3. List Show Info");
                System.out.println("4. Exit");
                System.out.print("Option: ");
                int option = scanner.nextInt();
                scanner.nextLine();

                if (option == 1) {
                    out.writeUTF("LIST_SCHEDULED_SHOWS");
                    out.writeUTF("{}");
                    String jsonResponse = in.readUTF();
                    Gson gson = createGsonWithCustomAdapters();
                    JsonObject response = gson.fromJson(jsonResponse, JsonObject.class);
                    JsonArray customers = response.getAsJsonArray("customers");

                    if (customers.size() == 0) {
                        System.out.println("No customers found.");
                        continue;
                    }

                    System.out.println("Available Customers:");
                    for (int i = 0; i < customers.size(); i++) {
                        JsonObject customer = customers.get(i).getAsJsonObject();
                        System.out.println((i + 1) + ". Name: " + customer.get("name").getAsString() +
                                " | VAT: " + customer.get("vatNumber").getAsString());
                    }
                    System.out.print("Select customer number: ");
                    int customerIndex = scanner.nextInt();
                    scanner.nextLine();
                    if (customerIndex < 1 || customerIndex > customers.size()) {
                        System.out.println("Invalid customer selection.");
                        continue;
                    }
                    String vatNumber = customers.get(customerIndex - 1).getAsJsonObject().get("vatNumber").getAsString();

                    JsonObject request = new JsonObject();
                    request.addProperty("vatNumber", vatNumber);
                    out.writeUTF("LIST_SCHEDULED_SHOWS");
                    out.writeUTF(request.toString());

                    String showsResponse = in.readUTF();
                    JsonObject showsObj = gson.fromJson(showsResponse, JsonObject.class);

                    System.out.println("Server Message: " + showsObj.get("message").getAsString());
                    JsonArray shows = showsObj.getAsJsonArray("shows");


                    if (shows.isEmpty()) {
                        System.out.println("There is no scheduled shows.");
                        continue;
                    }
                    System.out.println("Scheduled Shows:");
                    for (JsonElement showElement : shows) {
                        JsonObject show = showElement.getAsJsonObject();
                        System.out.println("Show ID: " + show.get("id").getAsString());
                        System.out.println("Date: " + show.get("date").getAsString());
                        System.out.println("Time: " + show.get("time").getAsString());
                        System.out.println("Status: " + show.get("status").getAsString());

                        JsonObject showRequest = show.getAsJsonObject("showRequest");
                        System.out.println("Place: " + (showRequest.has("place") && showRequest.get("place").isJsonPrimitive() ? showRequest.get("place").getAsString() : "-"));
                        System.out.println("Description: " + (showRequest.has("description") && showRequest.get("description").isJsonPrimitive() ? showRequest.get("description").getAsString() : "-"));
                        System.out.println("Number of Drones: " + (showRequest.has("numberDrones") && showRequest.get("numberDrones").isJsonPrimitive() ? showRequest.get("numberDrones").getAsString() : "-"));
                        System.out.println("Duration: " + (showRequest.has("duration") && showRequest.get("duration").isJsonPrimitive() ? showRequest.get("duration").getAsString() : "-"));

                        JsonObject customer = showRequest.getAsJsonObject("customer");
                        System.out.println("Customer Name: " + (customer.has("name") && customer.get("name").isJsonPrimitive() ? customer.get("name").getAsString() : "-"));
                        System.out.println("Customer VAT: " + (customer.has("vatNumber") && customer.get("vatNumber").isJsonPrimitive() ? customer.get("vatNumber").getAsString() : "-"));
                    }
                    System.out.println();
                } else if (option == 2) {
                    out.writeUTF("LIST_SCHEDULED_SHOWS");
                    out.writeUTF("{}");
                    String jsonResponse = in.readUTF();
                    Gson gson = createGsonWithCustomAdapters();
                    JsonObject response = gson.fromJson(jsonResponse, JsonObject.class);
                    JsonArray customers = response.getAsJsonArray("customers");

                    if (customers.size() == 0) {
                        System.out.println("No customers found.");
                        continue;
                    }

                    System.out.println("Available Customers:");
                    for (int i = 0; i < customers.size(); i++) {
                        JsonObject customer = customers.get(i).getAsJsonObject();
                        System.out.println((i + 1) + ". Name: " + customer.get("name").getAsString() +
                                " | VAT: " + customer.get("vatNumber").getAsString());
                    }
                    System.out.print("Select customer number: ");
                    int customerIndex = scanner.nextInt();
                    scanner.nextLine();
                    if (customerIndex < 1 || customerIndex > customers.size()) {
                        System.out.println("Invalid customer selection.");
                        continue;
                    }
                    String vatNumber = customers.get(customerIndex - 1).getAsJsonObject().get("vatNumber").getAsString();

                    JsonObject requestShows = new JsonObject();
                    requestShows.addProperty("vatNumber", vatNumber);
                    out.writeUTF("LIST_SCHEDULED_SHOWS");
                    out.writeUTF(requestShows.toString());

                    String showsResponse = in.readUTF();
                    JsonObject showsObj = gson.fromJson(showsResponse, JsonObject.class);
                    JsonArray shows = showsObj.getAsJsonArray("shows");
                    System.out.println("Available Show Proposals:");
                    for (JsonElement showElement : shows) {
                        JsonObject show = showElement.getAsJsonObject();
                        String id = show.has("id") ? show.get("id").getAsString() : "Unknown ID";

                        JsonObject showRequest = show.getAsJsonObject("showRequest");
                        String description = showRequest.has("description") ? showRequest.get("description").getAsString() : "No description available";

                        System.out.println("ID: " + id + " | Description: " + description);
                    }

                    System.out.print("Enter Proposal ID: ");
                    long proposalId = scanner.nextLong();
                    scanner.nextLine();

                    System.out.println("Select action:");
                    System.out.println("1. Accept");
                    System.out.println("2. Reject");
                    int actionOption = scanner.nextInt();
                    scanner.nextLine();
                    String action = actionOption == 1 ? "accept" : "reject";

                    System.out.print("Do you want to provide feedback? (yes/no): ");
                    String feedbackOption = scanner.nextLine();
                    String feedback = "";
                    if ("yes".equalsIgnoreCase(feedbackOption)) {
                        System.out.print("Enter feedback: ");
                        feedback = scanner.nextLine();
                    }

                    JsonObject request = new JsonObject();
                    request.addProperty("proposalId", proposalId);
                    request.addProperty("action", action);
                    if (!feedback.isBlank()) {
                        request.addProperty("feedback", feedback);
                    }

                    out.writeUTF("ACCEPT_REJECT_PROPOSAL");
                    out.writeUTF(request.toString());

                    String responseMessage = in.readUTF();
                    System.out.println("Server Response: " + responseMessage);
                }
                else if (option == 3) {
                    out.writeUTF("LIST_SCHEDULED_SHOWS");
                    out.writeUTF("{}");
                    String jsonResponse = in.readUTF();
                    Gson gson = createGsonWithCustomAdapters();
                    JsonObject response = gson.fromJson(jsonResponse, JsonObject.class);
                    JsonArray customers = response.getAsJsonArray("customers");

                    if (customers.size() == 0) {
                        System.out.println("No customers found.");
                        continue;
                    }

                    System.out.println("Available Customers:");
                    for (int i = 0; i < customers.size(); i++) {
                        JsonObject customer = customers.get(i).getAsJsonObject();
                        System.out.println((i + 1) + ". Name: " + customer.get("name").getAsString() +
                                " | VAT: " + customer.get("vatNumber").getAsString());
                    }
                    System.out.print("Select customer number: ");
                    int customerIndex = scanner.nextInt();
                    scanner.nextLine();
                    if (customerIndex < 1 || customerIndex > customers.size()) {
                        System.out.println("Invalid customer selection.");
                        continue;
                    }
                    String vatNumber = customers.get(customerIndex - 1).getAsJsonObject().get("vatNumber").getAsString();

                    JsonObject request = new JsonObject();
                    request.addProperty("vatNumber", vatNumber);
                    out.writeUTF("LIST_SHOW_INFO");
                    out.writeUTF(request.toString());

                    String showsResponse = in.readUTF();
                    JsonObject showsObj = gson.fromJson(showsResponse, JsonObject.class);
                    JsonArray shows = showsObj.getAsJsonArray("shows");

                    if (shows.size() == 0) {
                        System.out.println("This customer has no scheduled shows.");
                    } else {
                        System.out.println("Shows of the customer:");
                        for (JsonElement elem : shows) {
                            JsonObject s = elem.getAsJsonObject();
                            System.out.println("--------------------------------------------------");
                            System.out.println("Show ID: " + s.get("id").getAsString());
                            System.out.println("Date: " + s.get("date").getAsString());
                            System.out.println("Status: " + s.get("status").getAsString());
                            if (s.has("duration")) {
                                System.out.println("Duration: " + s.get("duration").getAsString());
                            }
                            if (s.has("totalDrones")) {
                                System.out.println("Total Drones: " + s.get("totalDrones").getAsString());
                            }
                            if (s.has("figures")) {
                                System.out.println("Figures:");
                                JsonArray figures = s.getAsJsonArray("figures");
                                for (JsonElement fig : figures) {
                                    System.out.println("  - " + fig.getAsString());
                                }
                            }
                        }
                        System.out.println("--------------------------------------------------");
                    }
                }
                else if (option == 4) {
                    System.out.println("Terminating...");
                    break;
                } else {
                    System.out.println("Invalid option.");
                }
            }
        } catch (IOException e) {
            System.err.println("Connection error: " + e.getMessage());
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
}