package com.studypilot.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SummaryRequest {
    private String sessionKey;
    @NotNull
    private Long documentId;
    @NotBlank
    private String mode;
}
