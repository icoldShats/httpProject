import java.util.List;

public class Main {
    public static void main(String[] args) {
        HttpClientService httpClientService = new HttpClientService();
        AggregatorService aggregator = new AggregatorService(httpClientService, 5);

        List<String> urls = List.of(
                "https://example.com",
                "https://google.com",
                "https://nonexistent.url"
        );

        try {
            AggregatedResult result = aggregator.aggregate(urls);
            System.out.println(result);
        } catch (InterruptedException e) {
            System.err.println("Aggregation interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        } finally {
            aggregator.shutdown();
        }
    }
}
