package com.example.healthcheckUp.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Data
@Builder
@Slf4j
@NoArgsConstructor
@AllArgsConstructor
public class HealthResponse {
    private String appName;
    private String timestamp;
    private String buildVersion;
    private String configMode;
}
