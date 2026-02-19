public class AggregatedResult {
    private final int successCount;
    private final int errorCount;
    private final double averageResponseTime;

    public AggregatedResult(int successCount, int errorCount, double averageResponseTime) {
        this.successCount = successCount;
        this.errorCount = errorCount;
        this.averageResponseTime = averageResponseTime;
    }

    @Override
    public String toString() {
        return "AggregatedResult{" +
                "successCount=" + successCount +
                ", errorCount=" + errorCount +
                ", averageResponseTime=" + averageResponseTime +
                " ms}";
    }
}
