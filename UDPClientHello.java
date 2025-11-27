
import java.net.*;
import java.util.Scanner;

public class UDPClientHello {
    public static void main(String[] args) {
        final int PORT = 8080;
        byte[] sendBuffer;
        byte[] receiveBuffer = new byte[1024];

        try {
            DatagramSocket clientSocket = new DatagramSocket();
            InetAddress serverAddress = InetAddress.getByName("127.0.0.1");

            // 1. Send message to server
            String message = "Hello Server!";
            sendBuffer = message.getBytes();

            DatagramPacket sendPacket = new DatagramPacket(sendBuffer, sendBuffer.length, serverAddress, PORT);
            clientSocket.send(sendPacket);
            System.out.println("Message sent to server.");

            // 2. Receive reply
            DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
            clientSocket.receive(receivePacket);

            String serverMessage = new String(receivePacket.getData(), 0, receivePacket.getLength());
            System.out.println("Server: " + serverMessage);

            clientSocket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
