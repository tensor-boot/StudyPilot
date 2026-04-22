package com.studypilot.workflow;

import com.studypilot.dto.ChatResponse;
import com.studypilot.entity.ConversationSession;
import com.studypilot.router.TaskType;

/**
 * WorkflowHandler: 工作流编排相关组件，负责按任务类型执行可解释的步骤。
 */
public interface WorkflowHandler {
    TaskType taskType();
    ChatResponse handle(ConversationSession session, String message);
}
