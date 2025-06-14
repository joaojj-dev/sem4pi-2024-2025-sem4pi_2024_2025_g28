package lapr4;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.time.LocalTime;
import java.util.List;
import com.google.gson.*;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import eapli.framework.io.util.Console;
import eapli.shodrone.customermanagement.domain.Customer;
import eapli.shodrone.customermanagement.domain.VatNumber;
import eapli.shodrone.customermanagement.repositories.CustomerRepository;
import eapli.shodrone.figuremanagement.application.FigureService;
import eapli.shodrone.figuremanagement.domain.Figure;
import eapli.shodrone.figuremanagement.repositories.FigureRepository;
import eapli.shodrone.showmanagement.domain.entities.ShowRequest;
import eapli.shodrone.showmanagement.repositories.ShowRequestRepository;
import persistence.PersistenceContext;
import usermanagement.domain.ShodronePasswordPolicy;

import java.lang.reflect.Type;
import java.time.LocalDate;

public class TestingApp {
    private static final String SERVER_ADDRESS = "172.29.105.37";
    private static final int SERVER_PORT = 12345;
    private static final CustomerRepository customerRepository = PersistenceContext.repositories().customers();
    private static final ShowRequestRepository showRequestRepository = PersistenceContext.repositories().showRequests();

    public static void main(String[] args) {
        try (Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT);
             DataInputStream in = new DataInputStream(socket.getInputStream());
             DataOutputStream out = new DataOutputStream(socket.getOutputStream());) {

            List<Customer> customers = customerRepository.findAll();

            for (Customer customer : customers) {
                System.out.println(customer);
            }

            String vat = Console.readLine("Choose Vat Number of Customer to test Requests: ");

            while (!customerRepository.containsOfIdentity(new VatNumber(vat))) {
                vat = Console.readLine("Invalid Vat Number choose again: ");
            }

            Customer customer = customerRepository.ofIdentity(new VatNumber(vat)).get();

            List<ShowRequest> toTest = showRequestRepository.findByCustomer(customer);

            boolean passed = true;
            for (ShowRequest request: toTest) {
                System.out.println(request);
                out.writeUTF("Test Drone");
                int numDrones = request.numberDrones().numberDrones();
                int time = request.duration().hour() * 60 + request.duration().minute();
                out.writeUTF(String.valueOf(numDrones));
                System.out.println(time);
                out.writeUTF(String.valueOf(time));

                String res = in.readUTF();

                if(res.equals("TEST SUCCESS")){
                    System.out.println("SIMULATION SUCCESSFUL");
                } else if (res.equals("TEST FAIL")) {
                    passed = false;
                    System.out.println("SIMULATION FAILED");
                }
            }

            if(passed){
                System.out.println("ALL TESTS PASSED");
            } else {
                System.out.println("ALL TESTS FAILED");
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