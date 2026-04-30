package com.qsp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MyService {

    @Autowired
    private IFeignClient client;

    public String getInfo(){
        return client.demo();
    }

}
