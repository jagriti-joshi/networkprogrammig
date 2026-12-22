
import java.io.*;
import java.net.*;
import java.time.*;

public class TimeServer {
    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(5001);
            System.out.println("Time Server started...");

            Socket socket = server.accept();

            PrintWriter out = new PrintWriter(
                socket.getOutputStream(), true);

            out.println("Current Date and Time: " + LocalDateTime.now());

            socket.close();
            server.close();
        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
