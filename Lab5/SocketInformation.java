import java.net.*;

public class SocketInformation {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("example.com", 80);

            System.out.println("Socket Information");
            System.out.println("-------------------");

            System.out.println("Local Address: " +
                    socket.getLocalAddress());

            System.out.println("Local Port: " +
                    socket.getLocalPort());

            System.out.println("Remote Address: " +
                    socket.getInetAddress());

            System.out.println("Remote Port: " +
                    socket.getPort());

            System.out.println("Socket Connected: " +
                    socket.isConnected());

            socket.close();

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}