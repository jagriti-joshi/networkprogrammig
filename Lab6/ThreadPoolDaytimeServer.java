
import java.io.*;
import java.net.*;
import java.util.Date;
import java.util.concurrent.*;

public class ThreadPoolDaytimeServer {

    public static void main(String[] args) {

        try {
            ServerSocket server = new ServerSocket(5001);

            ExecutorService pool =
                Executors.newFixedThreadPool(5);

            System.out.println("Thread Pool Daytime Server Started...");

            while (true) {

                Socket socket = server.accept();

                System.out.println("Client Connected.");

                pool.execute(() -> {
                    try {
                        PrintWriter output = new PrintWriter(
                            socket.getOutputStream(), true);

                        output.println("Current Date and Time: " +
                                new Date());

                        System.out.println("Date and Time Sent to Client: "
                                + new Date());

                        socket.close();

                    } catch (IOException e) {
                        System.out.println(e.getMessage());
                    }
                });
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
