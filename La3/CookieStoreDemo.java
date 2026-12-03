import java.net.*;
import java.util.*;

public class CookieStoreDemo {

    public static void main(String[] args) throws Exception {

        CookieManager manager = new CookieManager();

        CookieStore store = manager.getCookieStore();

        URI uri = new URI("https://example.com");

        // Add cookies
        HttpCookie cookie1 =
                new HttpCookie("username", "Jagriti");

        HttpCookie cookie2 =
                new HttpCookie("course", "BCA");

        store.add(uri, cookie1);
        store.add(uri, cookie2);

        System.out.println("Cookies added successfully.");

        // Read cookies
        System.out.println("\nStored Cookies:");

        List<HttpCookie> cookies = store.get(uri);

        for (HttpCookie cookie : cookies) {
            System.out.println(
                cookie.getName() + " = " + cookie.getValue()
            );
        }

        // Delete a cookie
        store.remove(uri, cookie1);

        System.out.println("\nAfter deleting username:");

        for (HttpCookie cookie : store.get(uri)) {
            System.out.println(
                cookie.getName() + " = " + cookie.getValue()
            );
        }
    }
}