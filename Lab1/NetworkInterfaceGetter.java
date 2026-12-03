import java.net.*;

public class NetworkInterfaceGetter {
    public static void main(String[] args) {
        try {
            NetworkInterface ni = NetworkInterface.getByInetAddress(
                    InetAddress.getLocalHost()
            );

            System.out.println("Interface: " + ni.getName());

            for (InetAddress address : java.util.Collections.list(ni.getInetAddresses())) {
                System.out.println(address);
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}