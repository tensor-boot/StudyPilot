package com.studypilot.service;

import com.studypilot.entity.ConversationSession;

public interface ConversationService {
    ConversationSession getOrCreateSession(String sessionKey);
    void saveUserMessage(ConversationSession session, String message, String taskType);
    void saveAssistantMessage(ConversationSession session, String message, String taskType, Object payload);
    String getLastResultJson(String sessionKey);
}
