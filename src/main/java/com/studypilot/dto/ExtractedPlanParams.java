package com.studypilot.dto;

import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
/**
 * ExtractedPlanParams: DTO 对象，定义接口或模块间数据结构。
 */
public class ExtractedPlanParams {
    private String subject;
    private Integer daysLeft;
    private Integer dailyHours;
    private String currentLevel;
    private String target;

    public List<String> missingFields() {
        List<String> missing = new ArrayList<>();
        if (subject == null || subject.isBlank()) missing.add("subject");
        if (daysLeft == null) missing.add("daysLeft");
        if (dailyHours == null) missing.add("dailyHours");
        if (currentLevel == null || currentLevel.isBlank()) missing.add("currentLevel");
        if (target == null || target.isBlank()) missing.add("target");
        return missing;
    }
}
