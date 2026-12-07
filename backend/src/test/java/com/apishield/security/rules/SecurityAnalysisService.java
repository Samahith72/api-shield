
package com.apishield.security.rules;

import com.apishield.dto.response.EndpointResponse;
import com.apishield.security.engine.Severity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MissingSecurityRuleTest {

    private final MissingSecurityRule rule =
            new MissingSecurityRule();

    @Test
    void shouldDetectMissingSecurity() {

        EndpointResponse endpoint = new EndpointResponse(
                "/api/users",
                "GET",
                "Get users",
                "getUsers",
                false,
                false
        );

        var result = rule.evaluate(endpoint);

        assertTrue(result.isPresent());

        assertEquals(
                "AS-001",
                result.get().ruleId()
        );

        assertEquals(
                Severity.HIGH.name(),
                result.get().severity()
        );
    }

    @Test
    void shouldNotReportWhenSecurityIsPresent() {

        EndpointResponse endpoint = new EndpointResponse(
                "/api/users",
                "GET",
                "Get users",
                "getUsers",
                true,
                false
        );

        var result = rule.evaluate(endpoint);

        assertTrue(result.isEmpty());
    }
}
