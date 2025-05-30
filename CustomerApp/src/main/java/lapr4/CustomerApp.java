package lapr4;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class CustomerApp {
    private static final String SERVER_ADDRESS = "127.0.0.1"; // localHost ip
    private static final int SERVER_PORT = 12345;

    public static void main(String[] args) {
        try (Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT);
             DataInputStream in = new DataInputStream(socket.getInputStream());
             DataOutputStream out = new DataOutputStream(socket.getOutputStream());
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Conectado ao servidor.");

            while (true) {
                System.out.println("\nEscolha uma opção:");
                System.out.println("1. Adicionar proposta");
                System.out.println("2. Obter proposta");
                System.out.println("3. Listar shows");
                System.out.println("4. Adicionar show");
                System.out.println("5. Sair");
                /*System.out.println("6. Analisar proposta");
                System.out.println("7. Aceitar proposta");
                System.out.println("8. Rejeitar proposta");
                System.out.println("9. Listar datas dos shows");
                System.out.println("10. Obter informações do show");
                System.out.println("11. Testar show");
                System.out.println("12. Conectar drone ao simulador");*/
                System.out.print("Opção: ");
                int option = scanner.nextInt();
                scanner.nextLine(); // Consumir a quebra de linha

                if (option == 1) {
                    System.out.print("ID da proposta: ");
                    String id = scanner.nextLine();
                    System.out.print("Descrição da proposta: ");
                    String proposal = scanner.nextLine();
                    out.writeUTF("ADD_PROPOSAL " + id + " " + proposal);
                    System.out.println("Resposta do servidor: " + in.readUTF());
                } else if (option == 2) {
                    System.out.print("ID da proposta: ");
                    String id = scanner.nextLine();
                    out.writeUTF("GET_PROPOSAL " + id);
                    System.out.println("Resposta do servidor: " + in.readUTF());
                } else if (option == 3) {
                    out.writeUTF("LIST_SHOWS");
                    System.out.println("Resposta do servidor:\n" + in.readUTF());
                } else if (option == 4) {
                    System.out.print("Nome do show: ");
                    String show = scanner.nextLine();
                    out.writeUTF("ADD_SHOW " + show);
                    System.out.println("Resposta do servidor: " + in.readUTF());
                } else if (option == 5) {
                    System.out.println("Encerrando...");
                    break;
                } else if (option == 6) {
                    System.out.print("ID da proposta: ");
                    String id = scanner.nextLine();
                    out.writeUTF("ANALYZE_PROPOSAL " + id);
                    System.out.println("Resposta do servidor: " + in.readUTF());
                } else if (option == 7) {
                    System.out.print("ID da proposta: ");
                    String id = scanner.nextLine();
                    out.writeUTF("ACCEPT_PROPOSAL " + id);
                    System.out.println("Resposta do servidor: " + in.readUTF());
                } else if (option == 8) {
                    System.out.print("ID da proposta: ");
                    String id = scanner.nextLine();
                    System.out.print("Feedback (opcional): ");
                    String feedback = scanner.nextLine();
                    out.writeUTF("REJECT_PROPOSAL " + id + " " + feedback);
                    System.out.println("Resposta do servidor: " + in.readUTF());
                } else if (option == 9) {
                    out.writeUTF("LIST_SHOW_DATES");
                    System.out.println("Resposta do servidor:\n" + in.readUTF());
                } else if (option == 10) {
                    System.out.print("Nome do show: ");
                    String showName = scanner.nextLine();
                    out.writeUTF("GET_SHOW_INFO " + showName);
                    System.out.println("Resposta do servidor: " + in.readUTF());
                } else if (option == 11) {
                    System.out.print("Nome do show: ");
                    String showName = scanner.nextLine();
                    out.writeUTF("TEST_SHOW " + showName);
                    System.out.println("Resposta do servidor: " + in.readUTF());
                } else if (option == 12) {
                    System.out.print("ID do drone: ");
                    String droneId = scanner.nextLine();
                    out.writeUTF("CONNECT_DRONE " + droneId);
                    System.out.println("Resposta do servidor: " + in.readUTF());
                } else {
                    System.out.println("Opção inválida.");
                }
            }
        } catch (IOException e) {
            System.err.println("Erro de conexão: " + e.getMessage());
        }
    }
}