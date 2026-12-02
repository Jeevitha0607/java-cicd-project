package com.example;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class App {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException(
                "Cannot divide by zero"
            );
        }
        return (double) a / b;
    }

    public static void main(String[] args) throws IOException {

        HttpServer server = HttpServer.create(
            new InetSocketAddress("0.0.0.0", 8080), 0
        );

        server.createContext("/", exchange -> {

            String response =
    "Java CI/CD Application is Running!\n" +
    "Application: Java Maven Calculator\n" +
    "Status: SUCCESS\n" +
    "Deployment: AUTOMATED USING GITHUB ACTIONS!\n" +
    "Version: 2.0\n";

            exchange.getResponseHeaders().set(
                "Content-Type", "text/plain; charset=UTF-8"
            );

            exchange.sendResponseHeaders(200, response.length());

            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response.getBytes(
                    java.nio.charset.StandardCharsets.UTF_8
                ));
            }
        });

        server.createContext("/health", exchange -> {

            String response = "UP";

            exchange.sendResponseHeaders(200, response.length());

            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response.getBytes());
            }
        });

        server.start();

        System.out.println(
            "Java application started on port 8080"
        );
    }
}
