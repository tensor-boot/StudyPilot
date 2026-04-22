package com.studypilot.workflow;

import com.studypilot.common.BizException;
import com.studypilot.dto.ChatResponse;
import com.studypilot.entity.ConversationSession;
import com.studypilot.router.TaskType;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WorkflowDispatcher {

    private final List<WorkflowHandler> handlers;

    public WorkflowDispatcher(List<WorkflowHandler> handlers) {
        this.handlers = handlers;
    }

    public ChatResponse dispatch(TaskType taskType, ConversationSession session, String message) {
        return handlers.stream()
                .filter(h -> h.taskType() == taskType)
                .findFirst()
                .orElseThrow(() -> new BizException("NO_WORKFLOW", "未找到任务工作流: " + taskType))
                .handle(session, message);
    }
}
