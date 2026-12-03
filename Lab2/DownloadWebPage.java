import java.net.*;
import java.io.*;

public class DownloadWebPage {

    public static void main(String[] args) {

        try {

            URL url = new URL(args[0]);

            BufferedReader br =
                new BufferedReader(
                    new InputStreamReader(
                        url.openStream()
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