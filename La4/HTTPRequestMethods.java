import java.net.*;

public class HTTPRequestMethods {

    public static void main(String[] args) {

        try {

            URL url = new URL("https://example.com");

            HttpURLConnection connection =
                    (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("GET");

            System.out.println("Request Method: " +
                    connection.getRequestMethod());

            System.out.println("Response Code: " +
                    connection.getResponseCode());

            connection.disconnect();

        } catch (Exception e) {

            System.out.println("Error: " + e);
        }
    }
}