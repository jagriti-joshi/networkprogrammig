import java.net.*;

public class CanonicalHostName {

    public static void main(String[] args) {

        try {
            InetAddress address =
                    InetAddress.getByName("208.201.239.100");

            System.out.println(address.getCanonicalHostName());

        } catch (UnknownHostException e) {
            System.out.println("Host not found.");
        }
    }
}