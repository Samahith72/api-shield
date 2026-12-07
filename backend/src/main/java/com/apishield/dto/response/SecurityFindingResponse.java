package com.apishield.dto.response;

public record SecurityFindingResponse(
        String ruleId,
        String title,
        String description,
        String severity,
        String path,
        String method,
        String recommendation
) {

}
