import java.net.*;
import java.util.*;

public class DisplayCookies {

    public static void main(String[] args) throws Exception {

        CookieManager manager = new CookieManager();

        CookieStore store = manager.getCookieStore();

        URI uri = new URI("https://example.com");

        // Add sample cookies
        HttpCookie cookie1 =
                new HttpCookie("username", "Jagriti");

        HttpCookie cookie2 =
                new HttpCookie("course", "BCA");

        store.add(uri, cookie1);
        store.add(uri, cookie2);

        // Display all cookies
        System.out.println("All Stored Cookies:");

        List<HttpCookie> cookies = store.get(uri);

        for (HttpCookie cookie : cookies) {

            System.out.println("Name  : " + cookie.getName());

            System.out.println("Value : " + cookie.getValue());

            System.out.println("-------------------");
        }
    }
}