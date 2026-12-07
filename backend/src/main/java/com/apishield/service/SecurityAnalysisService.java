
package com.apishield.service;

import com.apishield.dto.response.EndpointResponse;
import com.apishield.dto.response.SecurityFindingResponse;
import com.apishield.security.engine.SecurityEngine;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SecurityAnalysisService {

    private final SecurityEngine securityEngine;

    public SecurityAnalysisService(SecurityEngine securityEngine) {
        this.securityEngine = securityEngine;
    }

    public List<SecurityFindingResponse> analyze(
            List<EndpointResponse> endpoints
    ) {
        return securityEngine.analyze(endpoints);
    }
}
