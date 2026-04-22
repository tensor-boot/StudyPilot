package com.studypilot.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class PlanResult {
    private String subject;
    private Integer daysLeft;
    private Integer dailyHours;
    private String strategy;
    private List<PlanItem> items;
}
