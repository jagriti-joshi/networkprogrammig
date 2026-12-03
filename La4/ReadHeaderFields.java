import java.net.*;

public class ReadHeaderFields {

    public static void main(String[] args) {

        try {

            URL url = new URL("https://example.com");

            URLConnection connection = url.openConnection();

            System.out.println("Content Type: " +
                    connection.getContentType());

            System.out.println("Content Length: " +
                    connection.getContentLength());

            System.out.println("Date: " +
                    connection.getDate());

            System.out.println("Last Modified: " +
                    connection.getLastModified());

            System.out.println("Expiration: " +
                    connection.getExpiration());

        } catch (Exception e) {

            System.out.println("Error: " + e);
        }
    }
}