package httpjdbc;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Server {

    private static final List<String> NOTES = new CopyOnWriteArrayList<>();

    public static HttpServer start(int port) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), port), 0);
        
        server.createContext("/health", ex -> {
            if (ex.getRequestMethod().equals("GET")) {
                respond(ex, 200, "text/plain", "ok");
            } else {
                respond(ex, 405, "text/plain", "method not allowed");
            }
        });

        server.createContext("/notes", Server::handleNotes);
        server.start();

        return server;
    }

    public static void handleNotes(HttpExchange ex) throws IOException {
        switch (ex.getRequestMethod()) {
            case "GET" -> respond(ex, 200, "application/json", "[" + String.join(",", NOTES) + "]");
            case "POST" -> {
                String note = new String(ex.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
                NOTES.add(note);
                respond(ex, 201, "application/json", note);
            }
            default -> respond(ex, 405, "text/plain", "method not allowed");
        }
    }

    private static void respond(HttpExchange ex, int status, String type, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        try (ex) {
            ex.getResponseHeaders().set("Content-Type", type + "; charset=utf-8");
            ex.sendResponseHeaders(status, bytes.length == 0 ? -1 : bytes.length);
            ex.getResponseBody().write(bytes);
        }
    }
}
