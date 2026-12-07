package com.apishield.dto.response;

public record HealthResponse(
     String application,
    String status,
    String version,
    String message
) {
}


