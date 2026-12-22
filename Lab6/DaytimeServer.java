
import java.io.*;
import java.net.*;
import java.time.*;

public class DaytimeServer {
    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(5002);
            System.out.println("Daytime Server Started...");

            while (true) {
                Socket socket = server.accept();

                Thread t = new Thread(() -> {
                    try {
                        PrintWriter out = new PrintWriter(
                            socket.getOutputStream(), true);

                        out.println("Current Date and Time: "
                            + LocalDateTime.now());

                        socket.close();
                    } catch (IOException e) {
                        System.out.println(e);
                    }
                });

                t.start();
            }
        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
