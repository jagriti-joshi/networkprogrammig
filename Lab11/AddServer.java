
import java.rmi.*;
import java.rmi.registry.*;

public class AddServer {
    public static void main(String[] args) {
        try {
            AddServerImpl obj = new AddServerImpl();

            LocateRegistry.createRegistry(1099);

            Naming.rebind("rmi://localhost/AddService", obj);

            System.out.println("RMI Server Started...");
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}
