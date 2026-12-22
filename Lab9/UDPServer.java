
import java.net.*;

public class UDPServer {
    public static void main(String[] args) {
        try {
            DatagramSocket socket =
                new DatagramSocket(5000);

            System.out.println("UDP Server Started...");

            byte[] receiveData = new byte[1024];

            DatagramPacket receivePacket =
                new DatagramPacket(
                    receiveData, receiveData.length);

            socket.receive(receivePacket);

            String message = new String(
                receivePacket.getData(),
                0, receivePacket.getLength());

            System.out.println("Client says: " + message);

            String reply = "Hello UDP Client";

            byte[] sendData = reply.getBytes();

            DatagramPacket sendPacket =
                new DatagramPacket(
                    sendData,
                    sendData.length,
                    receivePacket.getAddress(),
                    receivePacket.getPort());

            socket.send(sendPacket);

            System.out.println("Response sent to client.");

            socket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
