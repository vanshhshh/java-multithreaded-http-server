package routing;

import http.HttpRequest;
import http.HttpResponse;

/**
 * Functional interface for handling HTTP routes.
 * Each route maps to exactly one handler.
 */
@FunctionalInterface
public interface RouterHandler {
    HttpResponse handle(HttpRequest request);
}
