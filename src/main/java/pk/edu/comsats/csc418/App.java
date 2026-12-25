package pk.edu.comsats.csc418;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class App {

    public static void main(String[] args) throws IOException {
        String regNo = System.getenv().getOrDefault("REG_NO", "unknown");
        String gitSha = System.getenv().getOrDefault("GIT_SHA", "dev");

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/", ex -> send(ex, 200, "GradeBook - RegNo: " + regNo + "\n"));
        server.createContext("/health", ex -> send(ex, 200, "OK\n"));
        server.createContext("/version", ex -> send(ex, 200, gitSha + "\n"));
        // TODO (Task 2): add the /grade endpoint using your personal boundaries

        server.start();
        System.out.println("GradeBook running on port 8080, version " + gitSha);
    }

    /** Splits a raw query string such as "marks=75&x=1" into a map. */
    static Map<String, String> query(String raw) {
        Map<String, String> m = new HashMap<>();
        if (raw == null || raw.isEmpty()) {
            return m;
        }
        for (String pair : raw.split("&")) {
            String[] kv = pair.split("=", 2);
            m.put(kv[0], kv.length > 1 ? kv[1] : "");
        }
        return m;
    }

    static void send(HttpExchange ex, int code, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "text/plain; charset=utf-8");
        ex.sendResponseHeaders(code, bytes.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(bytes);
        }
    }
}
