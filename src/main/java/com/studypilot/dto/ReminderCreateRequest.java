package com.studypilot.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
/**
 * ReminderCreateRequest: DTO 对象，定义接口或模块间数据结构。
 */
public class ReminderCreateRequest {
    private String sessionKey;
    @NotBlank
    private String title;
    @NotNull
    private LocalDateTime remindAt;
    private String description;
}
