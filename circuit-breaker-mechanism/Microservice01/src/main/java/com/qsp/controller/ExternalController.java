package com.qsp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExternalController {

    @GetMapping("/get-info")
    public String getRandomInfo(){
        if(Math.random() < 0.7){
            throw new RuntimeException("Server failure!");
        }
        return "Success response!";
    }

    @GetMapping("/get-call")
    public String getTimeout() throws InterruptedException {
        Thread.sleep(5000);
        return "Slow Response!";
    }

}
