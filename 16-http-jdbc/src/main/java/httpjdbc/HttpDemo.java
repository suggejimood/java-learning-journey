package httpjdbc;

import com.sun.net.httpserver.HttpServer;

public class HttpDemo {

    public static void main(String[] args) throws Exception {
        HttpServer server = Server.start(0);
        String url = "http://localhost:" + server.getAddress().getPort();
        try {
            System.out.println("GET /health: " + Client.get(url + "/health"));
            System.out.println("POST /notes: " + Client.postJson(url + "/notes", "{\"title\":\"Java öğren\"}"));
            System.out.println("POST /health: " + Client.postJson(url + "/health", "{}"));
            System.out.println("GET /notes (async): " + Client.getAsync(url + "/notes").join());
        } finally {
            server.stop(0);
        }
    }
}
