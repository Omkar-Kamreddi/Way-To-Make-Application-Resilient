package com.qsp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @GetMapping("/info")
    public String unstableApi(){
        if(Math.random() < 0.7){
            throw new RuntimeException("Server not available..!");
        }
        return "Success Response..!";
    }

}
