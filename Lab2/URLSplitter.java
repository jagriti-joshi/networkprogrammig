import java.net.*;

public class URLSplitter {

    public static void main(String[] args) {

        try {

            URL url = new URL(
                "https://www.google.com:443/search?q=java#top");

            System.out.println("Protocol : " + url.getProtocol());
            System.out.println("Host     : " + url.getHost());
            System.out.println("Port     : " + url.getPort());
            System.out.println("Path     : " + url.getPath());
            System.out.println("Query    : " + url.getQuery());
            System.out.println("File     : " + url.getFile());
            System.out.println("Ref      : " + url.getRef());

        } catch (MalformedURLException e) {
            System.out.println("Invalid URL");
        }
    }
}