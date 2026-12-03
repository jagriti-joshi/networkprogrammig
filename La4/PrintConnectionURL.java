import java.net.*;

public class PrintConnectionURL {

    public static void main(String[] args) {

        try {

            URL url = new URL("https://hafoss.edu.np");

            URLConnection connection = url.openConnection();

            System.out.println("URL: " + connection.getURL());

        } catch (Exception e) {

            System.out.println("Error: " + e);
        }
    }
}