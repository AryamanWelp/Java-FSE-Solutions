/**
 * Exercise 1: Implementing the Singleton Pattern
 *
 * Logger class that follows the Singleton design pattern.
 * Only one instance of this class can exist throughout the application lifecycle.
 * This ensures consistent logging across all components.
 */
public class Logger {

    // Step 1: Private static instance of the class (volatile for thread safety)
    private static volatile Logger instance;

    // Step 2: Private constructor to prevent external instantiation
    private Logger() {
        // Prevent instantiation via reflection
        if (instance != null) {
            throw new RuntimeException("Use getInstance() to get the single instance of Logger.");
        }
    }

    // Step 3: Public static method to get the instance (Thread-safe with double-checked locking)
    public static Logger getInstance() {
        if (instance == null) {
            synchronized (Logger.class) {
                if (instance == null) {
                    instance = new Logger();
                }
            }
        }
        return instance;
    }

    // Logging methods
    public void log(String message) {
        System.out.println("[LOG]  " + java.time.LocalDateTime.now() + " : " + message);
    }

    public void info(String message) {
        System.out.println("[INFO] " + java.time.LocalDateTime.now() + " : " + message);
    }

    public void warn(String message) {
        System.out.println("[WARN] " + java.time.LocalDateTime.now() + " : " + message);
    }

    public void error(String message) {
        System.out.println("[ERROR] " + java.time.LocalDateTime.now() + " : " + message);
    }
}
