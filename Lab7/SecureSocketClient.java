
import javax.net.ssl.*;

public class SecureSocketClient {

    public static void main(String[] args) {

        String host = "google.com";
        int port = 443;

        try {
            SSLSocketFactory factory =
                (SSLSocketFactory) SSLSocketFactory.getDefault();

            SSLSocket socket =
                (SSLSocket) factory.createSocket(host, port);

            SSLParameters parameters = socket.getSSLParameters();
            parameters.setEndpointIdentificationAlgorithm("HTTPS");
            socket.setSSLParameters(parameters);

            socket.startHandshake();

            System.out.println("Secure Connection Established Successfully!");
            System.out.println("Server Name: " + host);
            System.out.println("Port Number: " + port);
            System.out.println("SSL/TLS Protocol: " +
                socket.getSession().getProtocol());
            System.out.println("Cipher Suite: " +
                socket.getSession().getCipherSuite());

            socket.close();

        } catch (Exception e) {
            System.out.println("Connection Error: " + e.getMessage());
        }
    }
}
