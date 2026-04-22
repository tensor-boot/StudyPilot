package com.studypilot.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ChatRequest {
    @NotBlank
    private String sessionKey;

    @NotBlank
    private String message;
}
