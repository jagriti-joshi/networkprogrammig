import java.net.*;
import java.util.*;

public class InterfaceLister {

    public static void main(String[] args) throws Exception {

        Enumeration<NetworkInterface> interfaces =
                NetworkInterface.getNetworkInterfaces();

        while (interfaces.hasMoreElements()) {

            NetworkInterface ni = interfaces.nextElement();

            System.out.println("name:" + ni.getName()
                    + " (" + ni.getDisplayName() + ")"
                    + " index: " + ni.getIndex()
                    + " addresses:");

            Enumeration<InetAddress> addresses =
                    ni.getInetAddresses();

            while (addresses.hasMoreElements()) {
                System.out.println(
                        addresses.nextElement() + ";");
            }

            System.out.println();
        }
    }
}