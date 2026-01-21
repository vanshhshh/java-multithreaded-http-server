package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class HttpServer {

    private final ExecutorService threadPool;

    public HttpServer() {
        this.threadPool = new ThreadPoolExecutor(
                ServerConfig.CORE_THREADS,
                ServerConfig.MAX_THREADS,
                60,
                TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(ServerConfig.QUEUE_CAPACITY),
                new ThreadPoolExecutor.AbortPolicy()
        );
    }

    public void start() throws IOException {
        try (ServerSocket serverSocket = new ServerSocket(ServerConfig.PORT)) {
            System.out.println("Server started on port " + ServerConfig.PORT);

            while (true) {
                Socket client = serverSocket.accept();
                client.setSoTimeout(ServerConfig.SOCKET_TIMEOUT_MS);
                threadPool.submit(new ClientHandler(client));
            }
        }
    }
}
