
import java.net.*;

public class MulticastSender {
    public static void main(String[] args) {
        try {
            MulticastSocket socket =
                    new MulticastSocket();

            InetAddress group =
                    InetAddress.getByName("230.0.0.1");

            String message = "Hello Multicast Receiver";

            byte[] data = message.getBytes();

            DatagramPacket packet =
                    new DatagramPacket(
                            data,
                            data.length,
                            group,
                            5000);

            socket.send(packet);

            System.out.println(
                    "Multicast message sent successfully.");

            socket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
