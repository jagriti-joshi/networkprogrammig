
import java.net.*;
import javax.net.ssl.*;
import java.io.*;
import java.util.regex.*;
import java.util.LinkedHashSet;

public class DictClient {

    public static void main(String[] args) {

        String word = args.length > 0 ? args[0] : "love";

        try {
            String host = "api.latindictionary.io";

            SSLSocket socket = (SSLSocket)
                SSLSocketFactory.getDefault().createSocket(host, 443);

            socket.setSoTimeout(20000);

            String encodedWord = URLEncoder.encode(word, "UTF-8")
                                             .replace("+", "%20");

            String path = "/api/v1/en-to-la/" + encodedWord;

            PrintWriter out = new PrintWriter(
                new OutputStreamWriter(
                    socket.getOutputStream(), "UTF-8"), true);

            BufferedReader in = new BufferedReader(
                new InputStreamReader(
                    socket.getInputStream(), "UTF-8"));

            // Send request to server
            out.println("GET " + path + " HTTP/1.1");
            out.println("Host: " + host);
            out.println("Connection: close");
            out.println("Accept: application/json");
            out.println();

            // Read HTTP response header
            String line;

            while ((line = in.readLine()) != null) {
                if (line.isEmpty()) {
                    break;
                }
            }

            // Read server response
            StringBuilder response = new StringBuilder();

            while ((line = in.readLine()) != null) {
                response.append(line);
            }

            System.out.println("English to Latin Translator");
            System.out.println("---------------------------");
            System.out.println("English Word: " + word);

            // Extract Latin dictionary words
            Pattern pattern = Pattern.compile(
                "\"hdwd\"\\s*:\\s*\"((?:\\\\.|[^\"\\\\])*)\""
            );

            Matcher matcher = pattern.matcher(response.toString());

            LinkedHashSet<String> translations =
                new LinkedHashSet<String>();

            while (matcher.find()) {
                translations.add(matcher.group(1));
            }

            if (translations.isEmpty()) {
                System.out.println("Latin translation not found.");
            } else {
                System.out.println("Latin Translation:");

                for (String translation : translations) {
                    System.out.println(translation);
                }
            }

            socket.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
