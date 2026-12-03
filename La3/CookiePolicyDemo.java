import java.net.*;

public class CookiePolicyDemo {

    public static void main(String[] args) {

        CookiePolicy policy = new CookiePolicy() {

            public boolean shouldAccept(
                    URI uri, HttpCookie cookie) {

                if (uri.getHost().endsWith(".gov")) {
                    return false;
                }

                return true;
            }
        };

        CookieManager manager = new CookieManager();

        manager.setCookiePolicy(policy);

        System.out.println("Cookie Policy Demonstration");

        URI govURI = URI.create("https://example.gov");
        URI normalURI = URI.create("https://example.com");

        HttpCookie cookie = new HttpCookie("user", "Jagriti");

        System.out.println(
            ".gov domain: " +
            policy.shouldAccept(govURI, cookie)
        );

        System.out.println(
            ".com domain: " +
            policy.shouldAccept(normalURI, cookie)
        );
    }
}