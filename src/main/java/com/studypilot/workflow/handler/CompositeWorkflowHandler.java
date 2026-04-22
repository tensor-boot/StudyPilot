package com.studypilot.workflow.handler;

import com.studypilot.dto.ChatResponse;
import com.studypilot.dto.EmailSendRequest;
import com.studypilot.dto.ExtractedPlanParams;
import com.studypilot.dto.PlanResult;
import com.studypilot.entity.ConversationSession;
import com.studypilot.router.TaskType;
import com.studypilot.service.PlanService;
import com.studypilot.tool.EmailToolService;
import com.studypilot.workflow.WorkflowHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
@RequiredArgsConstructor
/**
 * CompositeWorkflowHandler: 工作流编排相关组件，负责按任务类型执行可解释的步骤。
 */
public class CompositeWorkflowHandler implements WorkflowHandler {

    private final PlanService planService;
    private final EmailToolService emailToolService;

    @Override
    public TaskType taskType() {
        return TaskType.COMPOSITE;
    }

    @Override
    public ChatResponse handle(ConversationSession session, String message) {
        // 复合流程: 前置任务（计划生成） -> 后置任务（邮件发送）。
        ExtractedPlanParams params = planService.extractParams(message);
        if (!params.missingFields().isEmpty()) {
            return ChatResponse.builder().taskType("COMPOSITE")
                    .reply("复合任务失败，计划参数缺失: " + String.join(",", params.missingFields())).build();
        }
        PlanResult plan = planService.generate(params, session.getSessionKey());
        String email = extractEmail(message);
        if (email == null) {
            return ChatResponse.builder().taskType("COMPOSITE").reply("计划已生成，但缺少邮箱参数，无法发送。").payload(plan).build();
        }
        // 后置动作必须通过 Tool 执行，避免模型直接“假执行”。
        EmailSendRequest req = new EmailSendRequest();
        req.setSessionKey(session.getSessionKey());
        req.setToEmail(email);
        req.setSubject("StudyPilot 复习计划");
        req.setContent(plan.toString());
        String sendResult = emailToolService.send(req);
        return ChatResponse.builder().taskType("COMPOSITE")
                .reply("复合任务完成: 先生成计划，再发送邮件。" + sendResult)
                .payload(plan)
                .build();
    }

    private String extractEmail(String text) {
        Matcher matcher = Pattern.compile("[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+").matcher(text);
        return matcher.find() ? matcher.group() : null;
    }
}
