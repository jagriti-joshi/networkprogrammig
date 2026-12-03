import java.io.*;
import java.net.*;

public class ReachableTest {

    public static void main(String[] args) {

        try {
            InetAddress address =
                    InetAddress.getByName("google.com");

            if (address.isReachable(5000)) {
                System.out.println("Remote system is reachable.");
            } else {
                System.out.println("Remote system is not reachable.");
            }

        } catch (UnknownHostException e) {
            System.out.println("Host not found.");
        } catch (IOException e) {
            System.out.println("Error checking reachability.");
        }
    }
}