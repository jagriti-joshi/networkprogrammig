import java.io.*;
import java.net.*;

public class SocketClient {

    public static void main(String[] args) {

        try {

            Socket socket = new Socket("example.com", 80);

            System.out.println("Connected to server.");

            PrintWriter out = new PrintWriter(
                socket.getOutputStream(), true
            );

            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            out.println("GET / HTTP/1.1");
            out.println("Host: example.com");
            out.println("Connection: close");
            out.println();

            String line;

            while ((line = in.readLine()) != null) {
                System.out.println(line);
            }

            socket.close();

        } catch (IOException e) {

            System.out.println("Error: " + e);
        }
    }
}