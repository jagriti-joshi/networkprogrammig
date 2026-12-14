
import java.io.*;
import java.net.*;

public class TimeClient {

    public static void main(String[] args) {

        try {
            Socket socket = new Socket("time.nist.gov", 13);
            socket.setSoTimeout(10000);

            BufferedReader input = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            System.out.println("Connected to Time Server.");

            String response;

            System.out.println("Current Date and Time:");

            while ((response = input.readLine()) != null) {
                System.out.println(response);
            }

            socket.close();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
