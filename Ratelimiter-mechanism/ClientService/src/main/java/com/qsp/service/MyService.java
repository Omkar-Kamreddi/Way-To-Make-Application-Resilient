package com.qsp.service;

import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MyService {

    @Autowired
    private IFeignClient client;

    @RateLimiter(name = "ratelimiterService" , fallbackMethod = "fallback")
    public String rateLimitedCall(){
        return client.unstableApi();
    }

    public String fallback(Throwable throwable){
        return "Too many requests..! Try later..!";
    }

}
