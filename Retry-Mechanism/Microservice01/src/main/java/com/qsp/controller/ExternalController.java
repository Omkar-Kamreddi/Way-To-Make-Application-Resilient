package com.qsp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExternalController {

    @GetMapping("/unstable")
    public String unstable() {
        if (Math.random() < 0.7) {
            throw new RuntimeException("Random failure");
        }
        return "Success";
    }

    @GetMapping("/slow")
    public String slow() throws InterruptedException {
        Thread.sleep(7000);
        return "Slow response";
    }
}
