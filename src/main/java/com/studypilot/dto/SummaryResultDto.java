package com.studypilot.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class SummaryResultDto {
    private String mode;
    private String title;
    private List<String> highlights;
    private List<String> actions;
}
