import java.io.*;
import java.net.*;

public class GetRequest {

    public static void main(String[] args) {

        try {

            URL url = new URL(
                "https://www.google.com/search?q=java"
            );

            URLConnection connection = url.openConnection();

            BufferedReader br =
                new BufferedReader(
                    new InputStreamReader(
                        connection.getInputStream()
                    )
                );

            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();

        } catch (Exception e) {

            System.out.println("Error: " + e);
        }
    }
}