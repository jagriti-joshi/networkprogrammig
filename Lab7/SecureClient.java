
import java.io.*;
import javax.net.ssl.*;

public class SecureClient {

    public static void main(String[] args) {

        try {
            System.setProperty("javax.net.ssl.trustStore",
                    "clienttruststore.p12");

            System.setProperty("javax.net.ssl.trustStorePassword",
                    "changeit");

            SSLSocketFactory factory =
                    (SSLSocketFactory) SSLSocketFactory.getDefault();

            SSLSocket socket =
                    (SSLSocket) factory.createSocket("localhost", 5000);

            SSLParameters parameters = socket.getSSLParameters();
            parameters.setEndpointIdentificationAlgorithm("HTTPS");
            socket.setSSLParameters(parameters);

            socket.startHandshake();

            PrintWriter output = new PrintWriter(
                    socket.getOutputStream(), true);

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            output.println("Hello Server!");

            System.out.println("Connected to Secure Server.");
            System.out.println("Server Response: " + input.readLine());

            socket.close();

        } catch (Exception e) {
            System.out.println("Client Error: " + e.getMessage());
        }
    }
}
