package com.studypilot.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
/**
 * SummaryResultDto: DTO 对象，定义接口或模块间数据结构。
 */
public class SummaryResultDto {
    private String mode;
    private String title;
    private List<String> highlights;
    private List<String> actions;
}
