package org.example;
public class Result {
    private boolean success;
    private long responseTime;

    public Result(boolean success, long responseTime) {
        this.success = success;
        this.responseTime = responseTime;
    }

    public boolean isSuccess() {
        return success;
    }

    public long getResponseTime() {
        return responseTime;
    }
}
