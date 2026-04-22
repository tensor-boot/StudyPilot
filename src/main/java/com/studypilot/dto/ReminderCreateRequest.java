package com.studypilot.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReminderCreateRequest {
    private String sessionKey;
    @NotBlank
    private String title;
    @NotNull
    private LocalDateTime remindAt;
    private String description;
}
