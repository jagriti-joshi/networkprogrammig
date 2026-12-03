import java.net.*;

public class ipandhostnameoflocalmachine {

    public static void main(String[] args) {

        try {

            InetAddress me =
                    InetAddress.getLocalHost();

            System.out.println("Host Name: "
                    + me.getHostName());

            System.out.println("IP Address: "
                    + me.getHostAddress());

        } catch (UnknownHostException e) {

            System.out.println("Unable to find local host");
        }
    }
}