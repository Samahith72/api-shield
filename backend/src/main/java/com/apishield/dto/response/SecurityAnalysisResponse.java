
package com.apishield.dto.response;

import java.util.List;

public record SecurityAnalysisResponse(
        String apiTitle,
        String apiVersion,
        int totalEndpoints,
        int totalFindings,
        int highFindings,
        int mediumFindings,
        int lowFindings,
        List<EndpointResponse> endpoints,
        List<SecurityFindingResponse> findings,
        RiskScoreResponse riskScore
) {}
