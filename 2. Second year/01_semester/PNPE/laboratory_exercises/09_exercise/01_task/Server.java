import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Server {
    public static void main(String[] args) {
        int port = 8080;
        Scanner consoleInput = new Scanner(System.in);

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.printf("Сървърът слуша на порт %d%n", port);

            try (
                Socket clientSocket = serverSocket.accept();
                Scanner in = new Scanner(clientSocket.getInputStream());
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
            ) {
                System.out.println("Клиентът се свърза от: " + clientSocket.getInetAddress());

                while (in.hasNextLine()) {
                    String receivedMessage = in.nextLine();

                    if (receivedMessage.equals("/quit")) {
                        System.out.println("Клиентът напусна чата. Сървърът спира.");
                        break;
                    }

                    System.out.println("[Клиент] " + receivedMessage);

                    String reply = consoleInput.nextLine();
                    out.println(reply);

                    if (reply.equals("/quit")) {
                        System.out.println("Сървърът прекрати чата.");
                        break;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Грешка при сървъра: " + e.getMessage());
        }
    }
}
