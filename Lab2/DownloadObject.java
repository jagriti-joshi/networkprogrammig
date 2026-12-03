import java.io.*;
import java.net.*;

public class DownloadObject {

    public static void main(String[] args) {

        try {

            URL url = new URL("https://example.com");

            URLConnection connection = url.openConnection();

            InputStream in = connection.getInputStream();

            FileOutputStream out =
                    new FileOutputStream("downloaded.html");

            int data;

            while ((data = in.read()) != -1) {
                out.write(data);
            }

            in.close();
            out.close();

            System.out.println("Object downloaded successfully.");

        } catch (IOException e) {

            System.out.println("Error: " + e);
        }
    }
}