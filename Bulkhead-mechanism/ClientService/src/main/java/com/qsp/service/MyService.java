package com.qsp.service;

import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class MyService {

    @Autowired
    private IFeignClient client;

    @CircuitBreaker(name = "cbService", fallbackMethod = "fallbackMethod")
    @Bulkhead(name="bulkheadService",type = Bulkhead.Type.THREADPOOL)
    public CompletableFuture<String> bulkheadCall(){
        return CompletableFuture.supplyAsync(()->client.unstableApi());
    }


    public CompletableFuture<String> fallbackMethod(Throwable throwable){
        return CompletableFuture.completedFuture("Bulkhead Fallback..!");
    }

}
