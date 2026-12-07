package com.apishield.security.rules;

import java.util.Optional;

import com.apishield.dto.response.EndpointResponse;
import com.apishield.dto.response.SecurityFindingResponse;

public interface SecurityRule {

    String getRuleId();

    Optional<SecurityFindingResponse> evaluate(
            EndpointResponse endpoint
    );

}
