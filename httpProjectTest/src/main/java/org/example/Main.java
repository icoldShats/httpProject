package org.example;

import java.net.http.HttpClient;
import java.util.List;
public class Main {
    public static void main(String[] args) throws InterruptedException {
        HttpClient httpClientService = HttpClient.newHttpClient();
        HttpClientService hs = new HttpClientService(httpClientService);
        AggregatorService aggregator = new AggregatorService(hs, 5);

        List<String> urls = List.of(
                "https://example.com",
                "https://google.com",
                "https://nonexistent.url"
        );

        AggregatedResult result = aggregator.aggregate(urls);
        System.out.println(result);

        aggregator.shutdown();
    }
}
