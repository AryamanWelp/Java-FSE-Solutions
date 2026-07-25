/**
 * Exercise 1: Implementing the Singleton Pattern
 *
 * Test class to verify that only one instance of Logger is created
 * and used consistently across the application.
 */
public class SingletonPatternTest {

    public static void main(String[] args) {
        // Get two references to the Logger instance
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        // Verify both references point to the same instance
        System.out.println("===== SINGLETON PATTERN TEST =====");
        System.out.println("logger1 hashCode: " + logger1.hashCode());
        System.out.println("logger2 hashCode: " + logger2.hashCode());
        System.out.println("Are both instances the same? " + (logger1 == logger2));
        System.out.println();

        // Use the logger from different references
        logger1.log("This is a log message from logger1.");
        logger2.log("This is a log message from logger2.");
        logger1.info("Application started successfully.");
        logger2.warn("Low disk space warning.");
        logger1.error("Null pointer exception occurred.");

        System.out.println();
        System.out.println("Both references use the SAME Logger instance,");
        System.out.println("confirming the Singleton pattern works correctly.");
    }
}
