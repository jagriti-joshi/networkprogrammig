
import java.io.*;
import java.net.*;

public class SocketClient {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("example.com", 80);

            System.out.println("Connected to server.");
            System.out.println("Server Address: " +
                    socket.getInetAddress());
            System.out.println("Server Port: " +
                    socket.getPort());
            System.out.println("Local Port: " +
                    socket.getLocalPort());

            socket.close();
            System.out.println("Connection closed.");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
