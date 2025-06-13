package BackOfficeServer;

import java.io.*;
import java.net.*;

public class BackOfficeServerSocket {
    private static final int PORT = 12345;

    public void startServer() {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Servidor BackOffice à escuta na porta " + PORT);
            while (true) {
                Socket clientSocket = serverSocket.accept();
                new Thread(() -> handleClient(clientSocket)).start();
            }
        } catch (IOException e) {
            System.err.println("Erro no servidor: " + e.getMessage());
        }
    }

    private void handleClient(Socket clientSocket) {
        try (DataInputStream in = new DataInputStream(clientSocket.getInputStream())) {
            String line;
            while (true) {
                try {
                    line = in.readUTF();
                    System.out.println("Mensagem recebida: " + line);
                } catch (EOFException e) {
                    System.out.println("Cliente desconectado.");
                    break;
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao comunicar com cliente: " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
            } catch (IOException ignored) {}
        }
    }

    public static void main(String[] args) {
        new BackOfficeServerSocket().startServer();
    }
}