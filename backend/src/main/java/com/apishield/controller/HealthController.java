package com.apishield.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.apishield.dto.response.HealthResponse;
import com.apishield.service.HealthService;

@RestController 
@RequestMapping ("/api/v1/health")
public class HealthController {

    private final HealthService healthService;

    public HealthController(HealthService healthService) {
        this.healthService = healthService;
    }

    @GetMapping 
    public HealthResponse getHealth(){
        return healthService.getHealth();
    }

}
