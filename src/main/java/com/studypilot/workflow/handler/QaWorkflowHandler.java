package com.studypilot.workflow.handler;

import com.studypilot.dto.ChatResponse;
import com.studypilot.entity.ConversationSession;
import com.studypilot.router.TaskType;
import com.studypilot.service.QaService;
import com.studypilot.workflow.WorkflowHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
/**
 * QaWorkflowHandler: 工作流编排相关组件，负责按任务类型执行可解释的步骤。
 */
public class QaWorkflowHandler implements WorkflowHandler {

    private final QaService qaService;

    @Override
    public TaskType taskType() {
        return TaskType.QA;
    }

    @Override
    public ChatResponse handle(ConversationSession session, String message) {
        return qaService.answer(message);
    }
}
