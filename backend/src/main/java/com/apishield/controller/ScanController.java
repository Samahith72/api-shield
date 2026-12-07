
package com.apishield.controller;

import com.apishield.dto.response.OpenApiParseResponse;
import com.apishield.dto.response.SecurityAnalysisResponse;
import com.apishield.parser.OpenApiParserService;
import com.apishield.service.SecurityAnalysisService;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

@RestController
@RequestMapping("/api/v1/scans")
public class ScanController {

    private final OpenApiParserService parserService;
    private final SecurityAnalysisService analysisService;

    public ScanController(
            OpenApiParserService parserService,
            SecurityAnalysisService analysisService
    ) {
        this.parserService = parserService;
        this.analysisService = analysisService;
    }

    @PostMapping(
            value = "/parse",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<OpenApiParseResponse> parseSpecification(
            @RequestParam("file") MultipartFile file
    ) throws IOException {

        validateFile(file);

        String content = new String(
                file.getBytes(),
                StandardCharsets.UTF_8
        );

        OpenApiParseResponse response =
                parserService.parse(content);

        return ResponseEntity.ok(response);
    }

    @PostMapping(
            value = "/analyze",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<SecurityAnalysisResponse> analyzeSpecification(
            @RequestParam("file") MultipartFile file
    ) throws IOException {

        validateFile(file);

        String content = new String(
                file.getBytes(),
                StandardCharsets.UTF_8
        );

        OpenApiParseResponse parsed =
                parserService.parse(content);

        SecurityAnalysisResponse report =
                analysisService.analyze(parsed);

        return ResponseEntity.ok(report);
    }

    private void validateFile(MultipartFile file) {

        if (file.isEmpty()) {
            throw new IllegalArgumentException(
                    "Please upload a file"
            );
        }

        String filename = file.getOriginalFilename();

        if (filename == null ||
                !(filename.toLowerCase(Locale.ROOT).endsWith(".json") ||
                  filename.toLowerCase(Locale.ROOT).endsWith(".yaml") ||
                  filename.toLowerCase(Locale.ROOT).endsWith(".yml"))) {

            throw new IllegalArgumentException(
                    "Only JSON and YAML files are supported"
            );
        }

        if (file.getSize() > 2 * 1024 * 1024) {
            throw new IllegalArgumentException(
                    "File size must not exceed 2 MB"
            );
        }
    }
}
