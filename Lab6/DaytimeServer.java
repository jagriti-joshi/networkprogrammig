
import java.io.*;
import java.net.*;
import java.util.Date;

public class DaytimeServer {

    public static void main(String[] args) {

        // Start server in a separate thread
        Thread serverThread = new Thread(() -> {
            try {
                ServerSocket server = new ServerSocket(5000);
                System.out.println("Daytime Server Started...");

                while (true) {
                    Socket socket = server.accept();

                    Thread clientThread = new Thread(() -> {
                        try {
                            PrintWriter output = new PrintWriter(
                                socket.getOutputStream(), true);

                            output.println(
                                "Current Date and Time: " + new Date());

                            socket.close();

                        } catch (IOException e) {
                            System.out.println(e.getMessage());
                        }
                    });

                    clientThread.start();
                }

            } catch (IOException e) {
                System.out.println("Server Error: " + e.getMessage());
            }
        });

        serverThread.start();

        // Connect client to the server
        try {
            Thread.sleep(500);

            Socket client = new Socket("localhost", 5000);

            BufferedReader input = new BufferedReader(
                new InputStreamReader(client.getInputStream()));

            System.out.println("Client Connected.");
            System.out.println("Server Response: " + input.readLine());

            client.close();

        } catch (Exception e) {
            System.out.println("Client Error: " + e.getMessage());
        }
    }
}
