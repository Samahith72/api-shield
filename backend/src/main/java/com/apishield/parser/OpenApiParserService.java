
package com.apishield.parser;

import com.apishield.dto.response.EndpointResponse;
import com.apishield.dto.response.OpenApiParseResponse;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.PathItem;
import io.swagger.v3.parser.OpenAPIV3Parser;
import io.swagger.v3.parser.core.models.ParseOptions;
import io.swagger.v3.parser.core.models.SwaggerParseResult;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class OpenApiParserService {

    public OpenApiParseResponse parse(String content) {

        ParseOptions options = new ParseOptions();
        options.setResolve(true);

        SwaggerParseResult result =
                new OpenAPIV3Parser().readContents(
                        content,
                        null,
                        options
                );

        OpenAPI openAPI = result.getOpenAPI();

        if (openAPI == null) {
            throw new IllegalArgumentException(
                    "Invalid OpenAPI specification: " +
                    result.getMessages()
            );
        }

        List<EndpointResponse> endpoints = new ArrayList<>();

        if (openAPI.getPaths() != null) {

            for (Map.Entry<String, PathItem> entry :
                    openAPI.getPaths().entrySet()) {

                String path = entry.getKey();
                PathItem pathItem = entry.getValue();

                Map<PathItem.HttpMethod, Operation> operations =
                        pathItem.readOperationsMap();

                for (Map.Entry<PathItem.HttpMethod, Operation> operationEntry :
                        operations.entrySet()) {

                    PathItem.HttpMethod method = operationEntry.getKey();
                    Operation operation = operationEntry.getValue();

                    boolean securityRequired;

                    if (operation.getSecurity() != null) {
                        securityRequired =
                                !operation.getSecurity().isEmpty();
                    } else {
                        securityRequired =
                                openAPI.getSecurity() != null &&
                                !openAPI.getSecurity().isEmpty();
                    }

                    EndpointResponse endpoint = new EndpointResponse(
                            path,
                            method.name(),
                            operation.getSummary(),
                            operation.getOperationId(),
                            securityRequired,
                            Boolean.TRUE.equals(operation.getDeprecated())
                    );

                    endpoints.add(endpoint);
                }
            }
        }

        String title = openAPI.getInfo() != null
                ? openAPI.getInfo().getTitle()
                : "Untitled API";

        String version = openAPI.getInfo() != null
                ? openAPI.getInfo().getVersion()
                : "Unknown";

        return new OpenApiParseResponse(
                title,
                version,
                endpoints.size(),
                endpoints
        );
    }
}
