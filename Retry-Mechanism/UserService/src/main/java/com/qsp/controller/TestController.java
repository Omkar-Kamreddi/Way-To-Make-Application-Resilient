package com.qsp.controller;

import com.qsp.service.RetryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api")
public class TestController {

    @Autowired
    private RetryService service;

    @GetMapping("/call")
    public String call() {
        return service.callExternal();
    }

    @GetMapping("/slow-call")
    public String slow() throws Exception{
        return service.callSlow().get();
    }
}