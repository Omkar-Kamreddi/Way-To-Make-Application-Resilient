package com.qsp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @Autowired
    private Environment environment;

    @GetMapping("/info")
    public String demo(){
        String PORT = environment.getProperty("local.server.port");
        return "Response from PORT : "+PORT;
    }

}
