
package com.apishield.security.scoring;

import com.apishield.dto.response.EndpointResponse;
import com.apishield.dto.response.RiskScoreResponse;
import com.apishield.dto.response.SecurityFindingResponse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RiskScoringServiceTest {

    private RiskScoringService scoringService;

    @BeforeEach
    void setUp() {
        scoringService = new RiskScoringService();
    }

    @Test
    void shouldCalculateHighRiskForHighFinding() {

        List<EndpointResponse> endpoints = List.of(
                new EndpointResponse(
                        "/users", "GET", "Get users",
                        "getUsers", false, false
                )
        );

        List<SecurityFindingResponse> findings = List.of(
                new SecurityFindingResponse(
                        "AS-001", "Missing Security",
                        "Security not documented", "HIGH",
                        "/users", "GET", "Add security"
                )
        );

        RiskScoreResponse result =
                scoringService.calculate(endpoints, findings);

        assertEquals(70.0, result.overallRiskScore());
        assertEquals("HIGH", result.riskLevel());
        assertEquals(7, result.totalRiskPoints());
    }

    @Test
    void shouldCapEndpointRiskAtTen() {

        List<EndpointResponse> endpoints = List.of(
                new EndpointResponse(
                        "/users", "GET", "Get users",
                        "getUsers", false, false
                )
        );

        List<SecurityFindingResponse> findings = List.of(
                new SecurityFindingResponse(
                        "AS-001", "Finding 1", "Description",
                        "HIGH", "/users", "GET", "Fix it"
                ),
                new SecurityFindingResponse(
                        "AS-002", "Finding 2", "Description",
                        "HIGH", "/users", "GET", "Fix it"
                )
        );

        RiskScoreResponse result =
                scoringService.calculate(endpoints, findings);

        assertEquals(100.0, result.overallRiskScore());
        assertEquals(10, result.totalRiskPoints());
    }

    @Test
    void shouldReturnZeroWhenNoFindingsExist() {

        List<EndpointResponse> endpoints = List.of(
                new EndpointResponse(
                        "/users", "GET", "Get users",
                        "getUsers", true, false
                )
        );

        RiskScoreResponse result =
                scoringService.calculate(endpoints, List.of());

        assertEquals(0.0, result.overallRiskScore());
        assertEquals("LOW", result.riskLevel());
        assertEquals(0, result.totalRiskPoints());
    }

    @Test
    void shouldReturnZeroWhenThereAreNoEndpoints() {

        RiskScoreResponse result =
                scoringService.calculate(List.of(), List.of());

        assertEquals(0.0, result.overallRiskScore());
        assertEquals(0, result.maximumRiskPoints());
        assertEquals("LOW", result.riskLevel());
    }
}
