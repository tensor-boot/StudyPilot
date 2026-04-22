package com.studypilot.workflow;

import com.studypilot.dto.ChatResponse;
import com.studypilot.entity.ConversationSession;
import com.studypilot.router.TaskType;

public interface WorkflowHandler {
    TaskType taskType();
    ChatResponse handle(ConversationSession session, String message);
}
