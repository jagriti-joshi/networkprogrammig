import java.io.*;
import java.net.*;
import java.text.*;
import java.util.Date;

public class Daytime {

    public static void main(String[] args) {

        try {
            Socket socket = new Socket("time.nist.gov", 13);
            socket.setSoTimeout(15000);

            InputStream in = socket.getInputStream();

            StringBuilder time = new StringBuilder();

            InputStreamReader reader =
                    new InputStreamReader(in, "ASCII");

            int c;

            while ((c = reader.read()) != -1) {
                time.append((char) c);
            }

            socket.close();

            String[] pieces = time.toString().trim().split("\\s+");

            String dateTime =
                    pieces[1] + " " + pieces[2] + " UTC";

            DateFormat format =
                    new SimpleDateFormat("yy-MM-dd HH:mm:ss z");

            Date date = format.parse(dateTime);

            System.out.println("Current Date and Time: " + date);

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}