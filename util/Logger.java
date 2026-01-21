package util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * Asynchronous, thread-safe logger.
 */
public class Logger {

    private static final BlockingQueue<String> logQueue =
            new LinkedBlockingQueue<>();

    private static final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    static {
        Thread loggerThread = new Thread(() -> {
            while (true) {
                try {
                    String message = logQueue.take();
                    System.out.println(message);
                } catch (InterruptedException ignored) {}
            }
        });

        loggerThread.setDaemon(true);
        loggerThread.start();
    }

    public static void info(String message) {
        log("INFO", message);
    }

    public static void error(String message) {
        log("ERROR", message);
    }

    private static void log(String level, String message) {
        String timestamp = LocalDateTime.now().format(formatter);
        logQueue.offer(
                "[" + level + "] " + timestamp + " - " + message
        );
    }
}
