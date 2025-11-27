import java.io.*;
import java.net.*;

public class FileClient {
    public static void main(String[] args) {
        int PORT = 9090;
        String SERVER_IP = "127.0.0.1";
        String filename = "sample.txt"; // File to request

        try (Socket socket = new Socket(SERVER_IP, PORT)) {
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            out.println(filename);

            FileOutputStream fos = new FileOutputStream("received_" + filename);
            InputStream in = socket.getInputStream();

            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = in.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }

            fos.close();
            System.out.println("File received and saved as received_" + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
