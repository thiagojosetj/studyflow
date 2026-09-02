package io.github.thiagojosetj.studyflow.health;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/v1/health", produces = MediaType.APPLICATION_JSON_VALUE)
public class HealthController {

    @GetMapping
    @Operation(summary = "Check API availability")
    @ApiResponse(responseCode = "200", description = "The API is available")
    public HealthResponse health() {
        return HealthResponse.up();
    }
}
