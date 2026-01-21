package server;

import http.HttpRequest;
import http.HttpResponse;
import routing.Router;
import util.Logger;
import util.Metrics;

import java.io.*;
import java.net.Socket;

public class ClientHandler implements Runnable {

    private final Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        Logger.info("Connection accepted from " +
                socket.getRemoteSocketAddress());

        try (
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            OutputStream out = socket.getOutputStream()
        ) {
            
            HttpRequest request = HttpRequest.parse(in);

            Logger.info("Request received: " +
                    request.method + " " + request.path);

            
            HttpResponse response = Router.route(request);

            
            out.write(response.toBytes());
            out.flush();

            
            Metrics.incrementRequests();

            Logger.info("Response sent to " +
                    socket.getRemoteSocketAddress());

        } catch (Exception e) {
            Logger.error("Error handling client " +
                    socket.getRemoteSocketAddress() +
                    " : " + e.getMessage());
        } finally {
            try {
                socket.close();
                Logger.info("Connection closed for " +
                        socket.getRemoteSocketAddress());
            } catch (IOException e) {
                Logger.error("Failed to close socket: " + e.getMessage());
            }
        }
    }
}
