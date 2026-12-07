
package com.apishield.service;

import com.apishield.dto.response.OpenApiParseResponse;
import com.apishield.dto.response.SecurityAnalysisResponse;
import com.apishield.dto.response.SecurityFindingResponse;
import com.apishield.dto.response.RiskScoreResponse;

import com.apishield.security.engine.SecurityEngine;
import com.apishield.security.scoring.RiskScoringService;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SecurityAnalysisService {

    private final SecurityEngine securityEngine;
    private final RiskScoringService riskScoringService;

    public SecurityAnalysisService(
            SecurityEngine securityEngine,
            RiskScoringService riskScoringService
    ) {
        this.securityEngine = securityEngine;
        this.riskScoringService = riskScoringService;
    }

    public SecurityAnalysisResponse analyze(
            OpenApiParseResponse parseResponse
    ) {

        // Step 1: Analyze API endpoints
        List<SecurityFindingResponse> findings =
                securityEngine.analyze(parseResponse.endpoints());

        // Step 2: Calculate severity counts
        int high = (int) findings.stream()
                .filter(f -> f.severity().equals("HIGH"))
                .count();

        int medium = (int) findings.stream()
                .filter(f -> f.severity().equals("MEDIUM"))
                .count();

        int low = (int) findings.stream()
                .filter(f -> f.severity().equals("LOW"))
                .count();

        // Step 3: Calculate overall risk score
        RiskScoreResponse riskScore =
                riskScoringService.calculate(
                        parseResponse.endpoints(),
                        findings
                );

        // Step 4: Build final scan response
        return new SecurityAnalysisResponse(
                parseResponse.title(),
                parseResponse.version(),
                parseResponse.totalEndpoints(),
                findings.size(),
                high,
                medium,
                low,
                parseResponse.endpoints(),
                findings,
                riskScore
        );
    }
}
