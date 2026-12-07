package com.apishield.dto.response;

import java.util.List;

public record RiskScoreResponse(
        double overallRiskScore,
        String riskLevel,
        int totalRiskPoints,
        int maximumRiskPoints,
        int totalEndpoints,
        List<EndpointRiskResponse> endpointRisks
) {

}
