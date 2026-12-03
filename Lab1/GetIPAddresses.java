import java.net.*;

public class GetIPAddresses {

    public static void main(String[] args) {

        try {
            InetAddress[] addresses =
                    InetAddress.getAllByName(args[0]);

            boolean ipv4Found = false;
            boolean ipv6Found = false;

            for (InetAddress address : addresses) {

                if (address instanceof Inet4Address) {
                    System.out.println(
                            "IPv4 Address: " + address.getHostAddress());
                    ipv4Found = true;

                } else if (address instanceof Inet6Address) {
                    System.out.println(
                            "IPv6 Address: " + address.getHostAddress());
                    ipv6Found = true;
                }
            }

            if (!ipv4Found) {
                System.out.println("No IPv4 address found.");
            }

            if (!ipv6Found) {
                System.out.println("No IPv6 address found.");
            }

        } catch (UnknownHostException e) {
            System.out.println("Host not found.");
        }
    }
}