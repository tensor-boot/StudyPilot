package com.studypilot.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
/**
 * PlanResult: DTO 对象，定义接口或模块间数据结构。
 */
public class PlanResult {
    private String subject;
    private Integer daysLeft;
    private Integer dailyHours;
    private String strategy;
    private List<PlanItem> items;
}
