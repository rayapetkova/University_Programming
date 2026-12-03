import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        String serverAddress = "localhost";
        int port = 8080;

        Scanner consoleInput = new Scanner(System.in);

        try (
            Socket socket = new Socket(serverAddress, port);
            Scanner in = new Scanner(socket.getInputStream());
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        ) {
            System.out.println("Свързан към 127.0.0.1:" + port);

            while (true) {
                String messageToSend = consoleInput.nextLine();
                out.println(messageToSend);

                if (messageToSend.equals("/quit")) {
                    System.out.println("Връзката е затворена.");
                    break;
                }

                if (!in.hasNextLine()) {
                    System.out.println("Сървърът затвори връзката.");
                    break;
                }

                String serverResponse = in.nextLine();
                if (serverResponse.equals("/quit")) {
                    System.out.println("Сървърът затвори връзката.");
                    break;
                }

                System.out.println("[Сървър] " + serverResponse);
            }
        } catch (UnknownHostException e) {
            System.err.println("Непознат хост: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Не може да се осъществи връзка със сървъра: " + e.getMessage());
        }
    }

}
