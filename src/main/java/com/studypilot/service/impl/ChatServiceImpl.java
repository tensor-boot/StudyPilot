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
/**
 * ChatServiceImpl: 业务服务层，承载可复用的领域逻辑与工具调用。
 */
public class ChatServiceImpl implements ChatService {

    private final IntentRouter intentRouter;
    private final ConversationService conversationService;
    private final WorkflowDispatcher workflowDispatcher;

    @Override
    public ChatResponse chat(ChatRequest request) {
        // 1) 初始化会话（不存在则创建），确保上下文可追踪。
        ConversationSession session = conversationService.getOrCreateSession(request.getSessionKey());
        // 2) 路由识别任务类型（QA/PLAN/SUMMARY/...）。
        IntentResult intent = intentRouter.route(request.getMessage());
        // 3) 持久化用户输入，便于审计与上下文连续性。
        conversationService.saveUserMessage(session, request.getMessage(), intent.getTaskType().name());
        // 4) 调用对应 workflow 执行任务链路。
        ChatResponse response = workflowDispatcher.dispatch(intent.getTaskType(), session, request.getMessage());
        // 5) 记录助手输出并缓存最近结果（用于邮件/提醒等后续动作）。
        conversationService.saveAssistantMessage(session, response.getReply(), response.getTaskType(), response.getPayload());
        return response;
    }
}
