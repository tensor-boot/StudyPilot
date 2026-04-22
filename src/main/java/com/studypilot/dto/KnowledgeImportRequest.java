package com.studypilot.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class KnowledgeImportRequest {
    @NotBlank
    private String title;
    @NotBlank
    private String subject;
    @NotBlank
    private String content;
    private String source;
}
