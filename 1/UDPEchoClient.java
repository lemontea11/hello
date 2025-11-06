import java.net.*;
import java.util.Scanner;

public class UDPEchoClient {
    public static void main(String[] args) throws Exception {
        String host = "127.0.0.1";
        int port = 5000;

        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName(host);

        Scanner scanner = new Scanner(System.in);
        byte[] buffer = new byte[1024];

        System.out.println("UDP Echo Client. Type 'bye' to quit.");

        while (true) {
            System.out.print("you> ");
            String message = scanner.nextLine();

            // Send to server
            DatagramPacket packet = new DatagramPacket(
                message.getBytes(), message.length(), address, port);
            socket.send(packet);

            if (message.equalsIgnoreCase("bye")) break;

            // Receive echo
            DatagramPacket response = new DatagramPacket(buffer, buffer.length);
            socket.receive(response);
            String reply = new String(response.getData(), 0, response.getLength());
            System.out.println(reply);
        }
        socket.close();
    }
}