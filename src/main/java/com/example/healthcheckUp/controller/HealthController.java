package com.example.healthcheckUp.controller;


import com.example.healthcheckUp.config.AppConfig;
import com.example.healthcheckUp.model.HealthResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Objects;

@RestController
public class HealthController {

    private final AppConfig appConfig;

    public HealthController(AppConfig appConfig) {
        this.appConfig = appConfig;
    }

    @GetMapping("/health/details")
    public HealthResponse getHealthDetails() {
        String buildVersion = System.getenv("BUILD_VERSION");
        return HealthResponse.builder()
                .appName(appConfig.getName())
                .timestamp(LocalDateTime.now().toString())
                .buildVersion(Objects.requireNonNullElse(buildVersion, "not-set"))
                .configMode(appConfig.getMode())
                .build();
    }


}
