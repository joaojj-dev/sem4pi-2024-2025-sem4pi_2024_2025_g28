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
        try (DataInputStream in = new DataInputStream(clientSocket.getInputStream());
            DataOutputStream out = new DataOutputStream(clientSocket.getOutputStream())) {
            String line;
            while (true) {
                try {
                    line = in.readUTF();

                    if (line.equals("Test Drones")) {
                        System.out.println("Testing");

                        StringBuilder sb = new StringBuilder();

                        ProcessBuilder pb = new ProcessBuilder("./SCOMP/FullSimulation/simulacao");

                        Process process = pb.start();

                        BufferedWriter writer = new BufferedWriter(
                                new OutputStreamWriter(process.getOutputStream()));

                        line = in.readUTF();

                        writer.write(line + "\n");
                        System.out.println("Num Drones:" + line);

                        line = in.readUTF();

                        writer.write(line+ "\n");
                        System.out.println("Time Steps:" + line);

                        // min and max X
                        writer.write("0"+ "\n");
                        writer.write("5"+ "\n");
                        System.out.println("X");
                        // min and max Y
                        writer.write("0"+ "\n");
                        writer.write("5"+ "\n");
                        System.out.println("Y");
                        // min and max Z
                        writer.write("0"+ "\n");
                        writer.write("5"+ "\n");
                        System.out.println("Z");
                        // Max Collisions
                        writer.write("5"+ "\n");
                        writer.flush();
                        System.out.println("Col");

                        Thread t = new Thread(() -> {
                            try (BufferedReader br = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                                String output;
                                while ((output = br.readLine()) != null) {
                                    System.out.println(output);
                                }
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        });
                        t.start();

                        process.waitFor();

                        t.join();

                        if (process.exitValue() == 0) {
                            out.writeUTF("TEST SUCCESS");
                        } else {
                            out.writeUTF("TEST FAIL");
                        }

                        out.writeUTF("Test Done");
                    } else {
                        System.out.println(line);
                    }


                } catch (EOFException e) {
                    System.out.println("Cliente desconectado.");
                    break;
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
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