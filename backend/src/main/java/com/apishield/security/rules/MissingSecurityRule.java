package com.apishield.security.rules;

import java.util.Optional;
import com.apishield.security.engine.Severity;

import org.springframework.stereotype.Component;

import com.apishield.dto.response.EndpointResponse;
import com.apishield.dto.response.SecurityFindingResponse;

@Component 
public class MissingSecurityRule implements SecurityRule{

    @Override 
    public String getRuleId(){
        return "AS-001";
    }

    @Override 
    public Optional<SecurityFindingResponse> evaluate(
        EndpointResponse endpoint
    ){
        if(endpoint.securityRequired()){
            return Optional.empty();
        }

        return Optional.of(
            new SecurityFindingResponse(
                getRuleId(),
                "Missing Security Requirement",
                "This endpoint does not declare an effective security requirement in its OpenAPI specification",
                Severity.HIGH.name(),
                endpoint.path(),
                endpoint.method(),
                "Document an appropriate authentication and authorization requirement for this endpoint"
            )
        );
    }
}
