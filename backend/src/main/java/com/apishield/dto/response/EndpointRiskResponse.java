
package com.apishield.dto.response;

public record EndpointRiskResponse(
        String path,
        String method,
        int riskPoints,
        String riskLevel,
        int totalFindings
) {
}
