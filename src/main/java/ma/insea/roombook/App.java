package ma.insea.roombook;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.concurrent.Executors;

public class App {
    public static void main(String[] args) throws IOException {
        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "5000"));
        HttpServer server = HttpServer.create(new InetSocketAddress("0.0.0.0", port), 0);
        server.createContext("/sante", exchange -> respond(exchange, 200, "{\"statut\":\"ok\"}"));
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            if (path.equals("/")) {
                respond(exchange, 200, "{\"application\":\"RoomBook API\",\"endpoints\":[\"/sante\",\"/api/salles\",\"/api/reservations\"]}");
            } else if (path.equals("/api/salles")) {
                respond(exchange, 200, "[{\"id\":1,\"nom\":\"Salle A\",\"capacite\":30},{\"id\":2,\"nom\":\"Salle B\",\"capacite\":20}]");
            } else if (path.equals("/api/reservations")) {
                respond(exchange, 200, "[{\"salle\":\"Salle A\",\"utilisateur\":\"Etudiant\",\"participants\":20}]");
            } else {
                respond(exchange, 404, "{\"erreur\":\"Not found\"}");
            }
        });
        server.setExecutor(Executors.newFixedThreadPool(4));
        server.start();
        System.out.println("RoomBook API demarree sur le port " + port);
    }
    private static void respond(com.sun.net.httpserver.HttpExchange exchange, int status, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.sendResponseHeaders(status, bytes.length);
        try (var out = exchange.getResponseBody()) { out.write(bytes); }
    }
}
