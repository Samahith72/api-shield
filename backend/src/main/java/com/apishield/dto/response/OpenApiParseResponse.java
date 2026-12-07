package com.apishield.dto.response;

import java.util.List;

public record OpenApiParseResponse(
        String title,
        String version,
        int totalEndpoints,
        List<EndpointResponse> endpoints
) {
}
