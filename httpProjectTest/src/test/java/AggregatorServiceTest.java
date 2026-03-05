import org.example.AggregatedResult;
import org.example.AggregatorService;
import org.example.HttpClientService;
import org.example.Result;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AggregatorServiceTest {

    private final HttpClientService httpClientService = mock(HttpClientService.class);
    private final AggregatorService aggregator = new AggregatorService(httpClientService, 3);

    @AfterEach
    void tearDown() {
        aggregator.shutdown();
    }

    @Test
    void shouldAggregateResultsCorrectly() throws InterruptedException {
        when(httpClientService.sendRequest("url1")).thenReturn(new Result(true, 100));
        when(httpClientService.sendRequest("url2")).thenReturn(new Result(false, 200));
        when(httpClientService.sendRequest("url3")).thenReturn(new Result(true, 300));

        AggregatedResult result = aggregator.aggregate(List.of("url1", "url2", "url3"));

        assertNotNull(result);
        assertEquals(2, result.getSuccessCount());
        assertEquals(1, result.getErrorCount());
        assertEquals(200.0, result.getAverageResponseTime());
    }
}
