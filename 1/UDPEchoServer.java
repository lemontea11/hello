import java.net.*;

public class UDPEchoServer {
    public static void main(String[] args) throws Exception {
        int port = 5000;
        DatagramSocket socket = new DatagramSocket(port);
        System.out.println("UDP Echo Server running on port " + port);

        byte[] buffer = new byte[1024];

        while (true) {
            // Receive packet from any client
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            socket.receive(packet);

            // Get message
            String received = new String(packet.getData(), 0, packet.getLength());
            System.out.println("Received: " + received);

            if (received.equalsIgnoreCase("bye")) {
                String bye = "Goodbye!";
                DatagramPacket response = new DatagramPacket(
                    bye.getBytes(), bye.length(), packet.getAddress(), packet.getPort());
                socket.send(response);
                break;
            }

            // Echo back
            String echo = "echo: " + received;
            DatagramPacket response = new DatagramPacket(
                echo.getBytes(), echo.length(), packet.getAddress(), packet.getPort());
            socket.send(response);
        }
        socket.close();
    }
}