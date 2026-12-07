
package com.apishield.security.scoring;

import com.apishield.dto.response.EndpointRiskResponse;
import com.apishield.dto.response.EndpointResponse;
import com.apishield.dto.response.RiskScoreResponse;
import com.apishield.dto.response.SecurityFindingResponse;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RiskScoringService {

    private static final int MAX_ENDPOINT_RISK = 10;

    private int getSeverityWeight(String severity) {
        return switch (severity.toUpperCase()) {
            case "CRITICAL" -> 10;
            case "HIGH" -> 7;
            case "MEDIUM" -> 4;
            case "LOW" -> 2;
            default -> 0;
        };
    }

    private String getRiskLevel(double score) {
        if (score >= 75) {
            return "CRITICAL";
        } else if (score >= 50) {
            return "HIGH";
        } else if (score >= 25) {
            return "MEDIUM";
        } else {
            return "LOW";
        }
    }

    public RiskScoreResponse calculate(
            List<EndpointResponse> endpoints,
            List<SecurityFindingResponse> findings
    ) {

        List<EndpointRiskResponse> endpointRisks = new ArrayList<>();

        int totalRiskPoints = 0;

        for (EndpointResponse endpoint : endpoints) {

            int endpointPoints = 0;
            int endpointFindings = 0;

            for (SecurityFindingResponse finding : findings) {

                if (endpoint.path().equals(finding.path())
                        && endpoint.method().equalsIgnoreCase(finding.method())) {

                    endpointPoints += getSeverityWeight(finding.severity());
                    endpointFindings++;
                }
            }

            endpointPoints = Math.min(endpointPoints, MAX_ENDPOINT_RISK);

            totalRiskPoints += endpointPoints;

            endpointRisks.add(new EndpointRiskResponse(
                    endpoint.path(),
                    endpoint.method(),
                    endpointPoints,
                    getRiskLevel(endpointPoints * 10.0),
                    endpointFindings
            ));
        }

        int maximumRiskPoints = endpoints.size() * MAX_ENDPOINT_RISK;

        double overallScore = maximumRiskPoints == 0
                ? 0.0
                : (totalRiskPoints * 100.0) / maximumRiskPoints;

        return new RiskScoreResponse(
                Math.round(overallScore * 100.0) / 100.0,
                getRiskLevel(overallScore),
                totalRiskPoints,
                maximumRiskPoints,
                endpoints.size(),
                endpointRisks
        );
    }
}
