
import java.io.*;
import java.net.*;
import java.time.*;
import java.util.concurrent.*;

public class ThreadPoolDaytimeServer {
    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(5003);

            ExecutorService pool =
                Executors.newFixedThreadPool(5);

            System.out.println("Daytime Server Started...");

            while (true) {
                Socket socket = server.accept();

                pool.execute(() -> {
                    try {
                        PrintWriter out = new PrintWriter(
                            socket.getOutputStream(), true);

                        out.println("Current Date and Time: "
                            + LocalDateTime.now());

                        System.out.println(
                            "Client request handled.");

                        socket.close();

                    } catch (IOException e) {
                        System.out.println(e);
                    }
                });
            }

        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
