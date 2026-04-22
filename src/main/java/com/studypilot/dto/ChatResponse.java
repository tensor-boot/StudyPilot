package com.studypilot.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ChatResponse {
    private String taskType;
    private String reply;
    private Object payload;
}
