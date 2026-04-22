package com.studypilot.service.impl;

import com.studypilot.dto.ChatRequest;
import com.studypilot.dto.ChatResponse;
import com.studypilot.dto.IntentResult;
import com.studypilot.entity.ConversationSession;
import com.studypilot.router.IntentRouter;
import com.studypilot.service.ChatService;
import com.studypilot.service.ConversationService;
import com.studypilot.workflow.WorkflowDispatcher;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChatServiceImpl implements ChatService {

    private final IntentRouter intentRouter;
    private final ConversationService conversationService;
    private final WorkflowDispatcher workflowDispatcher;

    @Override
    public ChatResponse chat(ChatRequest request) {
        ConversationSession session = conversationService.getOrCreateSession(request.getSessionKey());
        IntentResult intent = intentRouter.route(request.getMessage());
        conversationService.saveUserMessage(session, request.getMessage(), intent.getTaskType().name());
        ChatResponse response = workflowDispatcher.dispatch(intent.getTaskType(), session, request.getMessage());
        conversationService.saveAssistantMessage(session, response.getReply(), response.getTaskType(), response.getPayload());
        return response;
    }
}
