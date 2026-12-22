
import java.net.*;

public class MulticastReceiver {
    public static void main(String[] args) {
        try {
            String hostname = InetAddress.getLocalHost()
                    .getHostName();

            System.out.println("Hostname: " + hostname);

            InetAddress group =
                    InetAddress.getByName("230.0.0.1");

            NetworkInterface network =
                    NetworkInterface.getByInetAddress(
                            InetAddress.getLocalHost());

            MulticastSocket socket =
                    new MulticastSocket(5000);

            socket.joinGroup(
                    new InetSocketAddress(group, 5000),
                    network);

            System.out.println(
                    "Joined multicast group: " + group);

            System.out.println(
                    "Waiting for multicast data...");

            byte[] data = new byte[1024];

            DatagramPacket packet =
                    new DatagramPacket(data, data.length);

            socket.receive(packet);

            String message = new String(
                    packet.getData(),
                    0,
                    packet.getLength());

            System.out.println(
                    "Received multicast message: " + message);

            socket.leaveGroup(
                    new InetSocketAddress(group, 5000),
                    network);

            socket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
