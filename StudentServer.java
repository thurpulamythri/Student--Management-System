import com.sun.net.httpserver.*;
import java.net.InetSocketAddress;
import java.util.*;

public class StudentServer {
    static List<String> students = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        
        server.createContext("/students", exchange -> {
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
            exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");

            if (exchange.getRequestMethod().equals("OPTIONS")) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }

            String response = "";
            if (exchange.getRequestMethod().equals("GET")) {
                response = "[" + String.join(",", students) + "]";
            }
            if (exchange.getRequestMethod().equals("POST")) {
                String body = new String(exchange.getRequestBody().readAllBytes());
                students.add(body);
                response = "{\"status\":\"saved\"}";
            }
            exchange.sendResponseHeaders(200, response.getBytes().length);
            exchange.getResponseBody().write(response.getBytes());
            exchange.close();
        });

        server.setExecutor(null);
        server.start();
        System.out.println("Backend Running on 8080...");
        while(true) { Thread.sleep(1000); }
    }
}
