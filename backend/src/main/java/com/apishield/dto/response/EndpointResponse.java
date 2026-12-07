
package com.apishield.dto.response;

public record EndpointResponse(
        String path,
        String method,
        String summary,
        String operationId,
        boolean securityRequired,
        boolean deprecated
) {}
