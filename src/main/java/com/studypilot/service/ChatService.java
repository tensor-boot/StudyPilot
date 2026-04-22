package com.studypilot.service;

import com.studypilot.dto.ChatRequest;
import com.studypilot.dto.ChatResponse;

/**
 * ChatService: 业务服务层，承载可复用的领域逻辑与工具调用。
 */
public interface ChatService {
    ChatResponse chat(ChatRequest request);
}
