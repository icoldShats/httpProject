import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        HttpClientService httpClientService = new HttpClientService();
        AggregatorService aggregator = new AggregatorService(httpClientService, 5);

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
