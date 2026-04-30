package com.qsp.service;

import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class DemoService {

    @Autowired
    private IFeingClient client;

    @TimeLimiter(name="timelimiterService", fallbackMethod = "timeOut")
    @Bulkhead(name = "timeLimiterService", type = Bulkhead.Type.THREADPOOL)
    public CompletableFuture<String> getInfo(){
        return CompletableFuture.supplyAsync(()->client.demo());
    }

    public CompletableFuture<String> timeOut(Throwable t) {
        return CompletableFuture.completedFuture("Fallback because time exceeded!");
    }

}
