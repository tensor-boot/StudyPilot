package com.studypilot.workflow.handler;

import com.studypilot.dto.ChatResponse;
import com.studypilot.dto.ReminderCreateRequest;
import com.studypilot.entity.ConversationSession;
import com.studypilot.router.TaskType;
import com.studypilot.tool.ReminderToolService;
import com.studypilot.workflow.WorkflowHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
/**
 * ReminderWorkflowHandler: 工作流编排相关组件，负责按任务类型执行可解释的步骤。
 */
public class ReminderWorkflowHandler implements WorkflowHandler {

    private final ReminderToolService reminderToolService;

    @Override
    public TaskType taskType() {
        return TaskType.REMINDER;
    }

    @Override
    public ChatResponse handle(ConversationSession session, String message) {
        // Demo 版时间解析采用轻规则；时间不明确时返回缺失提示。
        if (!message.contains("点")) {
            return ChatResponse.builder().taskType("REMINDER").reply("缺少提醒时间字段，请指定具体时间。").build();
        }
        // 真实执行动作：落库创建提醒任务。
        ReminderCreateRequest req = new ReminderCreateRequest();
        req.setSessionKey(session.getSessionKey());
        req.setTitle(message);
        req.setDescription("由 Agent 创建");
        req.setRemindAt(LocalDateTime.now().plusDays(1).withHour(20).withMinute(0));
        Long id = reminderToolService.createOne(req);
        return ChatResponse.builder().taskType("REMINDER").reply("提醒创建成功").payload(id).build();
    }
}
