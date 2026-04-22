package com.studypilot.workflow.handler;

import com.studypilot.dto.ChatResponse;
import com.studypilot.dto.EmailSendRequest;
import com.studypilot.entity.ConversationSession;
import com.studypilot.router.TaskType;
import com.studypilot.service.ConversationService;
import com.studypilot.tool.EmailToolService;
import com.studypilot.workflow.WorkflowHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
@RequiredArgsConstructor
/**
 * EmailWorkflowHandler: 工作流编排相关组件，负责按任务类型执行可解释的步骤。
 */
public class EmailWorkflowHandler implements WorkflowHandler {

    private final EmailToolService emailToolService;
    private final ConversationService conversationService;

    @Override
    public TaskType taskType() {
        return TaskType.EMAIL;
    }

    @Override
    public ChatResponse handle(ConversationSession session, String message) {
        // 从会话上下文读取“最近可发送结果”，支持“把刚才结果发邮箱”场景。
        String content = conversationService.getLastResultJson(session.getSessionKey());
        if (content == null || content.isBlank()) {
            return ChatResponse.builder().taskType("EMAIL").reply("当前会话没有可发送内容，请先生成计划/总结/问答结果。").build();
        }
        String email = extractEmail(message);
        if (email == null) {
            return ChatResponse.builder().taskType("EMAIL").reply("缺少邮箱参数，请提供收件邮箱地址。").build();
        }
        // 邮件动作统一走工具层，形成可审计的外部动作链路。
        EmailSendRequest req = new EmailSendRequest();
        req.setSessionKey(session.getSessionKey());
        req.setToEmail(email);
        req.setSubject("StudyPilot 学习结果");
        req.setContent(content);
        return ChatResponse.builder().taskType("EMAIL").reply(emailToolService.send(req)).payload(email).build();
    }

    private String extractEmail(String text) {
        Matcher matcher = Pattern.compile("[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+").matcher(text);
        return matcher.find() ? matcher.group() : null;
    }
}
