import java.net.*;
import java.io.*;
import java.lang.Math;

public class UDPServerTrig {
    public static void main(String[] args) {
        final int PORT = 8080;
        byte[] receiveBuffer = new byte[1024];
        byte[] sendBuffer;

        try {
            DatagramSocket serverSocket = new DatagramSocket(PORT);
            System.out.println("Trigonometric UDP Server running on port " + PORT + "...");

            while (true) {
                DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
                serverSocket.receive(receivePacket);

                String input = new String(receivePacket.getData(), 0, receivePacket.getLength()).trim();
                System.out.println("Client request: " + input);

                InetAddress clientAddress = receivePacket.getAddress();
                int clientPort = receivePacket.getPort();

                if (input.equalsIgnoreCase("exit")) {
                    System.out.println("Server shutting down...");
                    break;
                }

                // Parse input: e.g., "sin 1.57"
                String[] parts = input.split(" ");
                String func = parts[0];
                double angle = Double.parseDouble(parts[1]);
                double result = 0.0;

                switch (func.toLowerCase()) {
                    case "sin":
                        result = Math.sin(angle);
                        break;
                    case "cos":
                        result = Math.cos(angle);
                        break;
                    case "tan":
                        result = Math.tan(angle);
                        break;
                    default:
                        sendBuffer = "Invalid function!".getBytes();
                        DatagramPacket errorPacket = new DatagramPacket(sendBuffer, sendBuffer.length, clientAddress, clientPort);
                        serverSocket.send(errorPacket);
                        continue;
                }

                String reply = func + "(" + angle + ") = " + String.format("%.4f", result);
                sendBuffer = reply.getBytes();

                DatagramPacket sendPacket = new DatagramPacket(sendBuffer, sendBuffer.length, clientAddress, clientPort);
                serverSocket.send(sendPacket);
            }

            serverSocket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
