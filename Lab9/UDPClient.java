
import java.net.*;

public class UDPClient {
    public static void main(String[] args) {
        try {
            DatagramSocket socket = new DatagramSocket();

            String message = "Hello UDP Server";

            byte[] data = message.getBytes();

            InetAddress address =
                InetAddress.getByName("localhost");

            DatagramPacket packet =
                new DatagramPacket(
                    data, data.length, address, 5000);

            socket.send(packet);

            System.out.println("Message sent to server.");

            byte[] receiveData = new byte[1024];

            DatagramPacket receivePacket =
                new DatagramPacket(
                    receiveData, receiveData.length);

            socket.receive(receivePacket);

            String response = new String(
                receivePacket.getData(),
                0, receivePacket.getLength());

            System.out.println("Server says: " + response);

            socket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
