package com.qburst.java11;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class JavaFeatures {
    public static void main(String[] args) throws IOException, InterruptedException {
        // HttpClient
        callApi();

        //strip()
        String str = "   Hello   ";
        System.out.println("strip() method: " + str.strip());
        System.out.println("stripLeading() method: " + str.stripLeading());
        System.out.println("stripTrailing() method: " + str.stripTrailing());

        System.out.println("trim() method: " + str.trim());
    }

    public static void callApi() throws IOException, InterruptedException {
        HttpResponse<String> response;
        try (HttpClient client = HttpClient.newHttpClient()) {

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://example.com"))
                    .GET()
                    .build();

            response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );
        }

        System.out.println(response.statusCode());
        System.out.println(response.body());
    }
}
