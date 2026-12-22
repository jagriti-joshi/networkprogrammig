
import java.io.*;
import java.time.*;

public class SimpleLog {
    public static void main(String[] args) {
        try {
            FileWriter fw = new FileWriter("server.log", true);
            BufferedWriter bw = new BufferedWriter(fw);

            String message = "Server started successfully";

            bw.write(LocalDateTime.now() + " : " + message);
            bw.newLine();

            bw.close();

            System.out.println("Log entry written successfully.");

        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
