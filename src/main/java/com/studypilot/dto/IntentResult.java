package com.studypilot.dto;

import com.studypilot.router.TaskType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class IntentResult {
    private TaskType taskType;
    private String reason;
}
