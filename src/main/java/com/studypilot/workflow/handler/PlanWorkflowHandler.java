package com.studypilot.workflow.handler;

import com.studypilot.dto.ChatResponse;
import com.studypilot.dto.ExtractedPlanParams;
import com.studypilot.dto.PlanResult;
import com.studypilot.entity.ConversationSession;
import com.studypilot.router.TaskType;
import com.studypilot.service.PlanService;
import com.studypilot.workflow.WorkflowHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
/**
 * PlanWorkflowHandler: 工作流编排相关组件，负责按任务类型执行可解释的步骤。
 */
public class PlanWorkflowHandler implements WorkflowHandler {

    private final PlanService planService;

    @Override
    public TaskType taskType() {
        return TaskType.PLAN;
    }

    @Override
    public ChatResponse handle(ConversationSession session, String message) {
        // Step1: 参数抽取（由后端规则逻辑完成）。
        ExtractedPlanParams params = planService.extractParams(message);
        List<String> missing = params.missingFields();
        if (!missing.isEmpty()) {
            // Step2: 参数校验失败时直接返回缺失字段，不继续生成。
            return ChatResponse.builder()
                    .taskType("PLAN")
                    .reply("缺少必要参数: " + String.join(",", missing))
                    .payload(missing)
                    .build();
        }
        // Step3: 生成结构化计划并返回。
        PlanResult result = planService.generate(params, session.getSessionKey());
        return ChatResponse.builder()
                .taskType("PLAN")
                .reply("学习计划已生成，可继续要求我发送邮件或创建提醒。")
                .payload(result)
                .build();
    }
}
