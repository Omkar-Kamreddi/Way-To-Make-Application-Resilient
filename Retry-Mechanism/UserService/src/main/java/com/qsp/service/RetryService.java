package com.qsp.service;

import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class RetryService {

    @Autowired
    private ExternalClient client;

    // RETRY
    @Retry(name = "retryService", fallbackMethod = "fallback")
    public String callExternal() {
        return client.callUnstableApi();
    }

    // use TimeLimiter
    @TimeLimiter(name = "timeLimiterService", fallbackMethod = "timeOut")
    public CompletableFuture<String> callSlow() {
        return CompletableFuture.supplyAsync(() -> client.slow());
    }

    public String fallback(Throwable t) {
        return "Fallback after retries failed!";
    }

    public CompletableFuture<String> timeOut(Throwable t) {
        return CompletableFuture.completedFuture("Fallback because time exceeded!");
    }
}