
package com.apishield.service;

import com.apishield.dto.response.*;
import com.apishield.security.engine.SecurityEngine;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SecurityAnalysisService {

    private final SecurityEngine securityEngine;

    public SecurityAnalysisService(SecurityEngine securityEngine) {
        this.securityEngine = securityEngine;
    }

    public SecurityAnalysisResponse analyze(
            OpenApiParseResponse parseResponse
    ) {

        List<SecurityFindingResponse> findings =
                securityEngine.analyze(parseResponse.endpoints());

        long high = findings.stream()
                .filter(f -> f.severity().equals("HIGH"))
                .count();

        long medium = findings.stream()
                .filter(f -> f.severity().equals("MEDIUM"))
                .count();

        long low = findings.stream()
                .filter(f -> f.severity().equals("LOW"))
                .count();

        return new SecurityAnalysisResponse(
                parseResponse.title(),
                parseResponse.version(),
                parseResponse.totalEndpoints(),
                findings.size(),
                (int) high,
                (int) medium,
                (int) low,
                parseResponse.endpoints(),
                findings
        );
    }
}
