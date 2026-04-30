package com.qsp.controller;

import com.qsp.service.DemoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/api")
public class DemoController {

    @Autowired
    private DemoService service;

    @GetMapping("/slow-call")
    public String handleMethod() throws ExecutionException, InterruptedException {
        return service.getInfo().get();
    }

}
