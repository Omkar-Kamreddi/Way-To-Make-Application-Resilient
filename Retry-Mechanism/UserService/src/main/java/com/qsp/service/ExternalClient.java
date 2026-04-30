package com.qsp.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "external-service", url = "http://localhost:8081")
public interface ExternalClient {

    @GetMapping("/unstable")
    String callUnstableApi();

    @GetMapping("/slow")
    String slow();

}