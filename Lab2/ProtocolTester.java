import java.net.*;

public class ProtocolTester {

    public static void main(String[] args) {

        String[] protocols = {
            "http",
            "https",
            "ftp",
            "file"
        };

        for (String protocol : protocols) {

            try {

                URL url = new URL(
                    protocol,
                    "www.google.com",
                    "/"
                );

                System.out.println(
                    protocol + " is supported."
                );

            } catch (MalformedURLException e) {

                System.out.println(
                    protocol + " is not supported."
                );
            }
        }
    }
}