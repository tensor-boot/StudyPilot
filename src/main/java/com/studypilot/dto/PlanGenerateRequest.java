package com.studypilot.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PlanGenerateRequest {
    private String sessionKey;
    @NotBlank
    private String subject;
    @Min(1)
    private Integer daysLeft;
    @Min(1)
    private Integer dailyHours;
    @NotBlank
    private String currentLevel;
    @NotBlank
    private String target;
}
