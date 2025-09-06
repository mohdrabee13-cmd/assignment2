import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) {
        String host = "localhost"; // server address
        int port = 1234;

        try (Socket socket = new Socket(host, port);
             BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader console = new BufferedReader(new InputStreamReader(System.in))) {

            // Read welcome message
            System.out.println(input.readLine());

            String userInput;
            while (true) {
                System.out.print("You: ");
                userInput = console.readLine();
                output.println(userInput);

                String serverResponse = input.readLine();
                System.out.println("Server: " + serverResponse);

                if ("Goodbye!".equalsIgnoreCase(serverResponse)) {
                    break;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
