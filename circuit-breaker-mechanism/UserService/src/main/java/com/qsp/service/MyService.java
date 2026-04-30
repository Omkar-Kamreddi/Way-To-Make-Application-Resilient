package com.qsp.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MyService {

    @Autowired
    private IFeignClient client;

    @CircuitBreaker(name="cbService",fallbackMethod = "fallbackMethod")
    public String getInfo(){
        return client.getRandomInfo();
    }

    public String fallbackMethod(Throwable throwable){
        return "Fallback Method Executed..!";
    }

}
