
import java.rmi.*;

public class AddClient {
    public static void main(String[] args) {
        try {
            AddInterface obj = (AddInterface)
                Naming.lookup("rmi://localhost/AddService");

            int a = 10;
            int b = 20;

            int result = obj.add(a, b);

            System.out.println("First Number: " + a);
            System.out.println("Second Number: " + b);
            System.out.println("Sum = " + result);
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}
