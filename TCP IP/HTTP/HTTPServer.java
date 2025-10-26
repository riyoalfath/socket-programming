import java.io.*;
import java.net.*;
import com.sun.net.httpserver.*;

public class HTTPServer {
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(50100), 0);

        server.createContext("/", exchange -> {
            byte[] data = exchange.getRequestBody().readAllBytes();
            String message = new String(data);
            String response = message.toUpperCase();
            exchange.sendResponseHeaders(200, response.length());
            exchange.getResponseBody().write(response.getBytes());
            exchange.close();
        });

        server.start();
    }
}