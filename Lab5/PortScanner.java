import java.net.*;

public class PortScanner {
    public static void main(String[] args) {
        String host = "localhost";

        System.out.println("Port Scanning on " + host);

        for (int port = 1; port <= 1024; port++) {
            try {
                Socket socket = new Socket();
                socket.connect(new InetSocketAddress(host, port), 200);

                System.out.println("Port " + port + " is OPEN");

                socket.close();
            } catch (Exception e) {
                // Port is closed or unavailable
            }
        }

        System.out.println("Port Scanning Completed.");
    }
}