
package com.apishield.security.rules;

import com.apishield.dto.response.EndpointResponse;
import com.apishield.dto.response.SecurityFindingResponse;
import com.apishield.security.engine.Severity;

import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class DeprecatedEndpointRule implements SecurityRule {

    @Override
    public String getRuleId() {
        return "AS-007";
    }

    @Override
    public Optional<SecurityFindingResponse> evaluate(
            EndpointResponse endpoint
    ) {

        if (!endpoint.deprecated()) {
            return Optional.empty();
        }

        return Optional.of(
                new SecurityFindingResponse(
                        getRuleId(),
                        "Deprecated Endpoint",
                        "This API endpoint is marked as deprecated.",
                        Severity.LOW.name(),
                        endpoint.path(),
                        endpoint.method(),
                        "Review usage of this endpoint and migrate consumers to its supported replacement."
                )
        );
    }
}
