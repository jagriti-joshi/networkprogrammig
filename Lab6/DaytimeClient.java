
import java.io.*;
import java.net.*;

public class DaytimeClient {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5002);

            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

            System.out.println(in.readLine());

            socket.close();
        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
