import java.net.*;

public class FormURLEncoding {

    public static void main(String[] args) {

        try {

            String original =
                    "Java Networking Lab";

            String encoded =
                    URLEncoder.encode(original, "UTF-8");

            String decoded =
                    URLDecoder.decode(encoded, "UTF-8");

            System.out.println("Original String : " + original);
            System.out.println("Encoded String  : " + encoded);
            System.out.println("Decoded String  : " + decoded);

        } catch (Exception e) {

            System.out.println("Error: " + e);
        }
    }
}