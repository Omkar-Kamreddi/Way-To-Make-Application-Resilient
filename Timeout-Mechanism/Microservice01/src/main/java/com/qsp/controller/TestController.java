package com.qsp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/slow")
    public String demo() throws InterruptedException {
        Thread.sleep(2500);
        return "Slow Call..!";
    }
}
