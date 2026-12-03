import java.net.*;

public class URISplitter {

    public static void main(String[] args) {

        try {

            URI uri = new URI(
                "https://www.example.com:8080/folder/page.html?name=java#top"
            );

            System.out.println("Scheme    : " + uri.getScheme());
            System.out.println("Host      : " + uri.getHost());
            System.out.println("Port      : " + uri.getPort());
            System.out.println("Path      : " + uri.getPath());
            System.out.println("Query     : " + uri.getQuery());
            System.out.println("Fragment  : " + uri.getFragment());
            System.out.println("Authority : " + uri.getAuthority());

        } catch (URISyntaxException e) {

            System.out.println("Invalid URI");

        }
    }
}