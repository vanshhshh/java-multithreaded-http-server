package routing;

import http.HttpRequest;
import http.HttpResponse;

import java.util.HashMap;
import java.util.Map;

public class Router {

    private static final Map<String, RouterHandler> routes = new HashMap<>();

    static {
        routes.put("/health", req -> new HttpResponse(200, "OK"));

        routes.put("/hello", req ->
                new HttpResponse(200, "Hello from Java Server"));

        routes.put("/metrics", req ->
                new HttpResponse(200,
                        "Total Requests: " + util.Metrics.getRequests()));
    }

    public static HttpResponse route(HttpRequest request) {
        if (request == null || request.path == null) {
            return new HttpResponse(400, "Bad Request");
        }

        RouterHandler handler = routes.get(request.path);
        if (handler == null) {
            return new HttpResponse(404, "Not Found");
        }

        return handler.handle(request);
    }
}
