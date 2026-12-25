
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

    private static final int PASS_MARK = 41;
    private static final int A_GRADE_MARK = 85;

    public static void main(String[] args) throws IOException {
        String regNo = System.getenv().getOrDefault("REG_NO", "unknown");
        String gitSha = System.getenv().getOrDefault("GIT_SHA", "dev");

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/", ex ->
            send(ex, 200, "GradeBook - RegNo: " + regNo + "\n")
        );

        server.createContext("/health", ex -> send(ex, 200, "OK\n"));

        server.createContext("/version", ex -> send(ex, 200, gitSha + "\n"));

        server.createContext("/grade", ex -> {
            Map<String, String> params =
                query(ex.getRequestURI().getRawQuery());

            String value = params.get("marks");

            if (value == null || value.isEmpty()) {
                send(ex, 400, "Invalid marks\n");
                return;
            }

            int marks;

            try {
                marks = Integer.parseInt(value);
            } catch (NumberFormatException e) {
                send(ex, 400, "Invalid marks\n");
                return;
            }

            if (marks < 0 || marks > 100) {
                send(ex, 400, "Invalid marks\n");
                return;
            }

            send(ex, 200, calculateGrade(marks) + "\n");
        });

        server.start();
        System.out.println(
            "GradeBook running on port 8080, version " + gitSha
        );
    }

    public static String calculateGrade(int marks) {

    if (marks < 0 || marks > 100) {
        throw new IllegalArgumentException(
            "Marks must be between 0 and 100"
        );
    }

    if (marks >= 85) {
        return "A";
    }

    if (marks >= 41) {
        return "PASS";
    }

    return "FAIL";
}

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

    static void send(HttpExchange ex, int code, String body)
            throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);

        ex.getResponseHeaders().set(
            "Content-Type", "text/plain; charset=utf-8"
        );

        ex.sendResponseHeaders(code, bytes.length);

        try (OutputStream os = ex.getResponseBody()) {
            os.write(bytes);
        }
    }
}
