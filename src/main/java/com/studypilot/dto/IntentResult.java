package com.studypilot.dto;

import com.studypilot.router.TaskType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
/**
 * IntentResult: DTO 对象，定义接口或模块间数据结构。
 */
public class IntentResult {
    private TaskType taskType;
    private String reason;
}
