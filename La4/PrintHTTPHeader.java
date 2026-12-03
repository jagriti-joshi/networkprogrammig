import java.net.*;

public class PrintHTTPHeader {

    public static void main(String[] args) {

        try {

            URL url = new URL("https://example.com");

            URLConnection connection = url.openConnection();

            for (int i = 0; ; i++) {

                String headerName = connection.getHeaderFieldKey(i);
                String headerValue = connection.getHeaderField(i);

                if (headerName == null && headerValue == null) {
                    break;
                }

                if (headerName == null) {
                    System.out.println(headerValue);
                } else {
                    System.out.println(
                        headerName + ": " + headerValue
                    );
                }
            }

        } catch (Exception e) {

            System.out.println("Error: " + e);
        }
    }
}