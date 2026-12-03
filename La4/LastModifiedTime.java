import java.net.*;
import java.util.*;

public class LastModifiedTime {

    public static void main(String[] args) {

        try {

            URL url = new URL("https://example.com");

            URLConnection connection = url.openConnection();

            long time = connection.getLastModified();

            if (time == 0) {

                System.out.println(
                    "Last modified time is not available."
                );

            } else {

                Date date = new Date(time);

                System.out.println(
                    "Last Modified Time: " + date
                );
            }

        } catch (Exception e) {

            System.out.println("Error: " + e);
        }
    }
}