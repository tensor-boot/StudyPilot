package com.studypilot.service;

import com.studypilot.entity.ConversationSession;

/**
 * ConversationService: 业务服务层，承载可复用的领域逻辑与工具调用。
 */
public interface ConversationService {
    ConversationSession getOrCreateSession(String sessionKey);
    void saveUserMessage(ConversationSession session, String message, String taskType);
    void saveAssistantMessage(ConversationSession session, String message, String taskType, Object payload);
    String getLastResultJson(String sessionKey);
}
