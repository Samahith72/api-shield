
package com.apishield.security.engine;

import com.apishield.dto.response.EndpointResponse;
import com.apishield.dto.response.SecurityFindingResponse;
import com.apishield.security.rules.SecurityRule;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class SecurityEngine {

    private final List<SecurityRule> securityRules;

    public SecurityEngine(List<SecurityRule> securityRules) {
        this.securityRules = securityRules;
    }

    public List<SecurityFindingResponse> analyze(
            List<EndpointResponse> endpoints
    ) {

        List<SecurityFindingResponse> findings =
                new ArrayList<>();

        for (EndpointResponse endpoint : endpoints) {

            for (SecurityRule rule : securityRules) {

                rule.evaluate(endpoint)
                        .ifPresent(findings::add);
            }
        }

        return findings;
    }
}
