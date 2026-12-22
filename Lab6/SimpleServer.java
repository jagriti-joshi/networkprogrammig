
import java.io.*;
import java.net.*;

public class SimpleServer {
    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(5000);
            System.out.println("Server is waiting for client...");

            Socket socket = server.accept();
            System.out.println("Client connected!");

            PrintWriter out = new PrintWriter(
                socket.getOutputStream(), true);

            out.println("Hello Client! Connection successful.");

            socket.close();
            server.close();
        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
