package org.example;

import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class AggregatorService {
    private final HttpClientService httpClientService;
    private final ExecutorService executor;

    public AggregatorService(HttpClientService httpClientService, int threadPoolSize) {
        this.httpClientService = httpClientService;
        this.executor = Executors.newFixedThreadPool(threadPoolSize);
    }

    public AggregatedResult aggregate(List<String> urls) throws InterruptedException {
        List<Callable<Result>> tasks = new ArrayList<>();
        for (String url : urls) {
            tasks.add(() -> httpClientService.sendRequest(url));
        }

        List<Future<Result>> futures = executor.invokeAll(tasks);

        AtomicInteger successCount = new AtomicInteger();
        AtomicInteger errorCount = new AtomicInteger();
        AtomicLong totalTime = new AtomicLong();

        for (Future<Result> future : futures) {
            try {
                Result result = future.get();
                if (result.isSuccess()) successCount.incrementAndGet();
                else errorCount.incrementAndGet();

                totalTime.addAndGet(result.getResponseTime());
            } catch (Exception e) {
                System.err.println("Error executing future: " + e.getMessage());
                errorCount.incrementAndGet();
            }
        }

        int completedRequests = successCount.get() + errorCount.get();
        double averageTime = completedRequests > 0 ? (double) totalTime.get() / completedRequests : 0.0;

        return new AggregatedResult(successCount.get(), errorCount.get(), averageTime);
    }

    public void shutdown() {
        executor.shutdown();
    }
}