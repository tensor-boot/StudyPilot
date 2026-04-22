package com.studypilot.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
/**
 * KnowledgeImportRequest: DTO 对象，定义接口或模块间数据结构。
 */
public class KnowledgeImportRequest {
    @NotBlank
    private String title;
    @NotBlank
    private String subject;
    @NotBlank
    private String content;
    private String source;
}
