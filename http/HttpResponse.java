// http/HttpResponse.java
package http;

public class HttpResponse {

    private final String body;
    private final int statusCode;

    public HttpResponse(int statusCode, String body) {
        this.statusCode = statusCode;
        this.body = body;
    }

    public byte[] toBytes() {
        String response =
                "HTTP/1.1 " + statusCode + " OK\r\n" +
                "Content-Length: " + body.length() + "\r\n" +
                "Content-Type: text/plain\r\n" +
                "\r\n" +
                body;
        return response.getBytes();
    }
}
