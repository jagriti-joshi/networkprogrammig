
import java.io.IOException;
import java.util.logging.*;

public class SimpleLog {

    public static void main(String[] args) {

        try {
            Logger logger = Logger.getLogger("MyLogger");

            FileHandler file =
                new FileHandler("mylog.txt", true);

            file.setFormatter(new SimpleFormatter());

            logger.addHandler(file);
            logger.setUseParentHandlers(false);

            logger.info("Program started.");
            logger.warning("This is a warning message.");
            logger.severe("This is an error message.");

            System.out.println("Log messages written successfully.");

            file.close();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
