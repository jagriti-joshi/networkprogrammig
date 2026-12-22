
import java.io.*;
import javax.net.ssl.*;

public class SecureServer {

    public static void main(String[] args) {

        try {
            System.setProperty("javax.net.ssl.keyStore",
                    "serverkeystore.p12");

            System.setProperty("javax.net.ssl.keyStorePassword",
                    "changeit");

            SSLServerSocketFactory factory =
                    (SSLServerSocketFactory)
                    SSLServerSocketFactory.getDefault();

            SSLServerSocket server =
                    (SSLServerSocket)
                    factory.createServerSocket(5000);

            System.out.println("Secure Server Started...");
            System.out.println("Waiting for Client...");

            SSLSocket socket = (SSLSocket) server.accept();

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter output = new PrintWriter(
                    socket.getOutputStream(), true);

            System.out.println("Client Connected.");

            String message = input.readLine();
            System.out.println("Client Message: " + message);

            output.println("Hello Client! Secure connection established.");

            socket.close();
            server.close();

        } catch (Exception e) {
            System.out.println("Server Error: " + e.getMessage());
        }
    }
}
