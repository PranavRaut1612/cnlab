import java.net.*;
import java.util.Scanner;

public class UDPClientTrig {
    public static void main(String[] args) {
        final int PORT = 8080;
        byte[] sendBuffer;
        byte[] receiveBuffer = new byte[1024];
        Scanner sc = new Scanner(System.in);

        try {
            DatagramSocket clientSocket = new DatagramSocket();
            InetAddress serverAddress = InetAddress.getByName("127.0.0.1");

            System.out.println("Trigonometric UDP Client");
            System.out.println("Use format: sin <angle>  or cos <angle>  or tan <angle>");
            System.out.println("Enter 'exit' to quit");

            while (true) {
                System.out.print("\nYou: ");
                String message = sc.nextLine();

                sendBuffer = message.getBytes();
                DatagramPacket sendPacket = new DatagramPacket(sendBuffer, sendBuffer.length, serverAddress, PORT);
                clientSocket.send(sendPacket);

                if (message.equalsIgnoreCase("exit")) {
                    System.out.println("Exiting client...");
                    break;
                }

                DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
                clientSocket.receive(receivePacket);

                String reply = new String(receivePacket.getData(), 0, receivePacket.getLength());
                System.out.println("Server: " + reply);
            }

            clientSocket.close();
            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
