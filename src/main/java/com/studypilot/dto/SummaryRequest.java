package com.studypilot.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
/**
 * SummaryRequest: DTO 对象，定义接口或模块间数据结构。
 */
public class SummaryRequest {
    private String sessionKey;
    @NotNull
    private Long documentId;
    @NotBlank
    private String mode;
}
