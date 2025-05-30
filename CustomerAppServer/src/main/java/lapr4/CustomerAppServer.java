package lapr4;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CustomerAppServer {
    private static final int PORT = 12345;
    private static Map<String, String> proposals = new HashMap<>();
    private static List<String> shows = new ArrayList<>();

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Servidor iniciado na porta " + PORT);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                new Thread(new ClientHandler(clientSocket)).start();
            }
        } catch (IOException e) {
            System.err.println("Erro no servidor: " + e.getMessage());
        }
    }

    private static class ClientHandler implements Runnable {
        private Socket clientSocket;

        public ClientHandler(Socket socket) {
            this.clientSocket = socket;
        }

        @Override
        public void run() {
            try (DataInputStream in = new DataInputStream(clientSocket.getInputStream());
                 DataOutputStream out = new DataOutputStream(clientSocket.getOutputStream())) {

                String command;
                while ((command = in.readUTF()) != null) {
                    if (command.startsWith("ADD_PROPOSAL")) {
                        String[] parts = command.split(" ", 3);
                        String id = parts[1];
                        String proposal = parts[2];
                        proposals.put(id, proposal);
                        out.writeUTF("Proposta adicionada: " + id);
                    } else if (command.startsWith("GET_PROPOSAL")) {
                        String id = command.split(" ")[1];
                        String proposal = proposals.getOrDefault(id, "Proposta não encontrada.");
                        out.writeUTF(proposal);
                    } else if (command.equals("LIST_SHOWS")) {
                        out.writeUTF(listShows());
                    } else if (command.startsWith("ADD_SHOW")) {
                        String show = command.substring(9);
                        System.out.println("Adicionando show: " + show);
                        shows.add(show);
                        out.writeUTF("Show adicionado: " + show);
                    } else if (command.startsWith("ANALYZE_PROPOSAL")) {
                        String id = command.split(" ")[1];
                        String proposal = proposals.getOrDefault(id, "Proposta não encontrada.");
                        out.writeUTF("Detalhes da proposta: " + proposal);
                    } else if (command.startsWith("ACCEPT_PROPOSAL")) {
                        String id = command.split(" ")[1];
                        out.writeUTF("Proposta " + id + " aceita.");
                    } else if (command.startsWith("REJECT_PROPOSAL")) {
                        String[] parts = command.split(" ", 3);
                        String id = parts[1];
                        String feedback = parts.length > 2 ? parts[2] : "Sem feedback.";
                        out.writeUTF("Proposta " + id + " rejeitada. Feedback: " + feedback);
                    } else if (command.equals("LIST_SHOW_DATES")) {
                        out.writeUTF(listShowDates());
                    } else if (command.startsWith("GET_SHOW_INFO")) {
                        String showName = command.substring(14);
                        out.writeUTF("Detalhes do show: " + showName);
                    } else if (command.startsWith("TEST_SHOW")) {
                        String showName = command.substring(10);
                        out.writeUTF("Show selecionado para teste: " + showName);
                    } else if (command.startsWith("CONNECT_DRONE")) {
                        String droneId = command.split(" ")[1];
                        out.writeUTF("Drone " + droneId + " conectado ao simulador.");
                    } else {
                        out.writeUTF("Comando inválido.");
                    }
                }
            } catch (IOException e) {
                System.out.println("Conexão encerrada.");
            }
        }

        private synchronized String listShows() {
            if (shows.isEmpty()) {
                return "Nenhum show disponível.";
            }
            StringBuilder sb = new StringBuilder("Shows disponíveis:\n");
            for (String show : shows) {
                sb.append("- ").append(show).append("\n");
            }
            return sb.toString();
        }

        private synchronized String listShowDates() {
            if (shows.isEmpty()) {
                return "Nenhum show agendado.";
            }
            StringBuilder sb = new StringBuilder("Datas dos shows:\n");
            for (String show : shows) {
                sb.append("- ").append(show).append("\n"); // Adicione lógica para incluir datas reais
            }
            return sb.toString();
        }
    }
}