import java.net.*;

public class ipversion {

    public static void main(String[] args) {

        try {
            InetAddress address = InetAddress.getByName(args[0]);

            if (address instanceof Inet4Address) {
                System.out.println(address + " is an IPv4 address.");
            } 
            else if (address instanceof Inet6Address) {
                System.out.println(address + " is an IPv6 address.");
            }

        } catch (UnknownHostException e) {
            System.out.println("Invalid IP address.");
        }
    }
}