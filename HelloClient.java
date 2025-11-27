import java.io.*;
import java.net.*;

public class HelloClient {
    public static void main(String[] args) {
        int PORT = 8080;
        String SERVER_IP = "127.0.0.1";
        try (Socket socket = new Socket(SERVER_IP, PORT)) {
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            out.println("Hello from Client!");
            String serverMsg = in.readLine();
            System.out.println("Server: " + serverMsg);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
