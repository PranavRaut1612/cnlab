import java.net.*;

public class UDPServerHello {
    public static void main(String[] args) {
        final int PORT = 8080;
        byte[] receiveBuffer = new byte[1024];
        byte[] sendBuffer;

        try {
            DatagramSocket serverSocket = new DatagramSocket(PORT);
            System.out.println("UDP Server is running on port " + PORT + "...");

            DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);

            // 1. Wait for client message
            serverSocket.receive(receivePacket);
            String clientMessage = new String(receivePacket.getData(), 0, receivePacket.getLength());
            System.out.println("Client: " + clientMessage);

            // 2. Send reply
            String reply = "Hello Client!";
            sendBuffer = reply.getBytes();

            InetAddress clientAddress = receivePacket.getAddress();
            int clientPort = receivePacket.getPort();

            DatagramPacket sendPacket = new DatagramPacket(sendBuffer, sendBuffer.length, clientAddress, clientPort);
            serverSocket.send(sendPacket);
            System.out.println("Sent reply to client.");

            serverSocket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

