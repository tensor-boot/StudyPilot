package com.studypilot.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
/**
 * ChatRequest: DTO 对象，定义接口或模块间数据结构。
 */
public class ChatRequest {
    @NotBlank
    private String sessionKey;

    @NotBlank
    private String message;
}
