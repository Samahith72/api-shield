package com.apishield.service;

import org.springframework.stereotype.Service;

import com.apishield.dto.response.HealthResponse;

@Service 
public class HealthService {

    public HealthResponse getHealth(){
        return new HealthResponse(
            "APIShield AI",
            "UP",
            "1.0.0",
            "APIShield AI is running successfully"
        );
    }
}
