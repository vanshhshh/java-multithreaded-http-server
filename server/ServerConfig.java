package server;

public class ServerConfig {
    public static final int PORT = 8080;
    public static final int CORE_THREADS = Runtime.getRuntime().availableProcessors();
    public static final int MAX_THREADS = CORE_THREADS * 2;
    public static final int QUEUE_CAPACITY = 1000;
    public static final int SOCKET_TIMEOUT_MS = 5000;
}
