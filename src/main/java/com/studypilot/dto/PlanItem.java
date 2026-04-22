package com.studypilot.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PlanItem {
    private Integer day;
    private String focus;
    private String tasks;
    private Integer estimatedHours;
}
