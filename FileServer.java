import java.io.*;
import java.net.*;

public class FileServer {
    public static void main(String[] args) {
        int PORT = 9090;
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Waiting for file request on port " + PORT);
            Socket socket = serverSocket.accept();

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            String filename = in.readLine();

            File file = new File(filename);
            if (!file.exists()) {
                System.out.println("File not found: " + filename);
                socket.close();
                return;
            }

            FileInputStream fis = new FileInputStream(file);
            OutputStream out = socket.getOutputStream();

            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }

            fis.close();
            socket.close();
            System.out.println("File sent successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
