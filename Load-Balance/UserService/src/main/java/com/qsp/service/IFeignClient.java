package com.qsp.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "RestApi")
public interface IFeignClient {
    @GetMapping("/info")
    public String demo();
}
