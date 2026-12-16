package api;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import core.Robo4WD;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

public class TelemetriaServer {
    private static final Robo4WD robo = new Robo4WD();

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8085), 0);
        server.createContext("/", TelemetriaServer::handleIndex);
        server.createContext("/api/telemetria", TelemetriaServer::handleTelemetria);
        server.createContext("/api/modo", TelemetriaServer::handleModo);
        server.setExecutor(null);
        System.out.println("Servidor Telemetria Robo 4WD ativo em http://localhost:8085");
        server.start();
    }

    private static void handleIndex(HttpExchange ex) throws IOException {
        byte[] html = Files.readAllBytes(Paths.get("web/index.html"));
        ex.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        ex.sendResponseHeaders(200, html.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(html);
        }
    }

    private static void handleTelemetria(HttpExchange ex) throws IOException {
        byte[] json = robo.gerarEstadoJson().getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        ex.sendResponseHeaders(200, json.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(json);
        }
    }

    private static void handleModo(HttpExchange ex) throws IOException {
        String query = ex.getRequestURI().getQuery();
        if (query != null && query.contains("tipo=")) {
            String tipo = query.split("tipo=")[1].split("&")[0];
            if ("RECARREGAR".equalsIgnoreCase(tipo) || "ZERAR_ODOMETRO".equalsIgnoreCase(tipo)) {
                robo.executarComandoManual(tipo);
            } else {
                robo.alternarModo(tipo);
            }
        }
        handleTelemetria(ex);
    }
}

