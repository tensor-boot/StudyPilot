package com.studypilot.service;

import com.studypilot.dto.ChatRequest;
import com.studypilot.dto.ChatResponse;

public interface ChatService {
    ChatResponse chat(ChatRequest request);
}
