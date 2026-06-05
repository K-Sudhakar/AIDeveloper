package com.genzeon.aideveloper.web;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public final class WebServerJavaApp {
    private WebServerJavaApp() {
    }

    public static void main(String[] args) throws IOException {
        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", WebServerJavaApp::home);
        server.createContext("/home/error", WebServerJavaApp::error);
        server.start();
        System.out.println("Web server running at http://localhost:" + port);
    }

    private static void home(HttpExchange exchange) throws IOException {
        respond(exchange, 200, """
                <!doctype html>
                <html><head><title>Java Converted MCP Server</title></head>
                <body><h1>Java Converted Web App</h1><p>This replaces the ASP.NET MVC starter endpoint.</p></body></html>
                """);
    }

    private static void error(HttpExchange exchange) throws IOException {
        respond(exchange, 500, "Error");
    }

    private static void respond(HttpExchange exchange, int statusCode, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().add("Content-Type", "text/html; charset=utf-8");
        exchange.sendResponseHeaders(statusCode, bytes.length);
        exchange.getResponseBody().write(bytes);
        exchange.close();
    }
}
