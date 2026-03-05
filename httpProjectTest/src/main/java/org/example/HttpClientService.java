package org.example;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HttpClientService {
    private final HttpClient client;

    public HttpClientService(HttpClient client) {
        this.client = client;
    }

    public Result sendRequest(String url) {
        System.out.println("Start request: " + url);
        long startTime = System.currentTimeMillis();

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            long responseTime = System.currentTimeMillis() - startTime;
            boolean success = response.statusCode() == 200;

            System.out.println("Completed request: " + url + " success=" + success + " time=" + responseTime + "ms");
            return new Result(success, responseTime);

        } catch (Exception e) {
            System.err.println("Error request: " + url + " - " + e.getMessage());
            return new Result(false, 0L);
        }
    }
}