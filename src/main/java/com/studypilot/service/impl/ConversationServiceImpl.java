package com.studypilot.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.studypilot.entity.ConversationMessage;
import com.studypilot.entity.ConversationSession;
import com.studypilot.repository.ConversationMessageRepository;
import com.studypilot.repository.ConversationSessionRepository;
import com.studypilot.service.ConversationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
/**
 * ConversationServiceImpl: 业务服务层，承载可复用的领域逻辑与工具调用。
 */
public class ConversationServiceImpl implements ConversationService {

    private final ConversationSessionRepository sessionRepository;
    private final ConversationMessageRepository messageRepository;
    private final ObjectMapper objectMapper;

    @Override
    public ConversationSession getOrCreateSession(String sessionKey) {
        return sessionRepository.findBySessionKey(sessionKey)
                .orElseGet(() -> {
                    ConversationSession session = new ConversationSession();
                    session.setSessionKey(sessionKey);
                    session.setUserId("demo-user");
                    return sessionRepository.save(session);
                });
    }

    @Override
    public void saveUserMessage(ConversationSession session, String message, String taskType) {
        ConversationMessage cm = new ConversationMessage();
        cm.setSession(session);
        cm.setRole("user");
        cm.setContent(message);
        cm.setTaskType(taskType);
        messageRepository.save(cm);
    }

    @Override
    public void saveAssistantMessage(ConversationSession session, String message, String taskType, Object payload) {
        ConversationMessage cm = new ConversationMessage();
        cm.setSession(session);
        cm.setRole("assistant");
        cm.setContent(message);
        cm.setTaskType(taskType);
        messageRepository.save(cm);
        if (payload != null) {
            try {
                session.setLastResultJson(objectMapper.writeValueAsString(payload));
                sessionRepository.save(session);
            } catch (JsonProcessingException ignored) {
                session.setLastResultJson(message);
                sessionRepository.save(session);
            }
        }
    }

    @Override
    public String getLastResultJson(String sessionKey) {
        return sessionRepository.findBySessionKey(sessionKey).map(ConversationSession::getLastResultJson).orElse(null);
    }
}
