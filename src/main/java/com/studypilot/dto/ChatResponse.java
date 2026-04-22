package com.studypilot.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
/**
 * ChatResponse: DTO 对象，定义接口或模块间数据结构。
 */
public class ChatResponse {
    private String taskType;
    private String reply;
    private Object payload;
}
