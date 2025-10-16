package utils;

import java.util.function.Supplier;

public class Logger {
    private static java.util.logging.Logger instance;
    
    private Logger() {}
    public static java.util.logging.Logger getInstance() {
        if(instance == null) {
            instance = java.util.logging.Logger.getLogger(Logger.class.getName());
        }

        return instance;
    }

    public static void info(Supplier<String> messagSupplier) {
        getInstance().info(messagSupplier.get());
    }

    public static void info(String message) {
        getInstance().info(message);
    }
}
