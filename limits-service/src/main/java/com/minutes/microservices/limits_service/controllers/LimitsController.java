package com.minutes.microservices.limits_service.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.minutes.microservices.limits_service.bean.Limits;
import com.minutes.microservices.limits_service.configuration.Configuration;


import org.springframework.web.bind.annotation.GetMapping;



@RestController

public class LimitsController {
    

    private final Configuration configuration;


    LimitsController(Configuration configuration) {
        this.configuration = configuration;
    }

    
   

    @GetMapping("/limits")  
    public Limits retrieveLimits() {
        return  new Limits(configuration.getMinimum(),configuration.getMaximum());
    }
    
}
  
