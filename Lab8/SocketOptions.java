
import java.net.*;
import java.nio.channels.*;

public class SocketOptions {
    public static void main(String[] args) {
        try {
            System.out.println("ServerSocketChannel Options:");
            try (ServerSocketChannel ssc =
                     ServerSocketChannel.open()) {
                for (SocketOption<?> option :
                     ssc.supportedOptions()) {
                    System.out.println(option.name());
                }
            }

            System.out.println("\nSocketChannel Options:");
            try (SocketChannel sc = SocketChannel.open()) {
                for (SocketOption<?> option :
                     sc.supportedOptions()) {
                    System.out.println(option.name());
                }
            }

            System.out.println("\nDatagramChannel Options:");
            try (DatagramChannel dc =
                     DatagramChannel.open()) {
                for (SocketOption<?> option :
                     dc.supportedOptions()) {
                    System.out.println(option.name());
                }
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
