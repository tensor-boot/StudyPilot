package com.studypilot.mcp;

import com.studypilot.dto.EmailSendRequest;
import com.studypilot.dto.ExtractedPlanParams;
import com.studypilot.dto.PlanResult;
import com.studypilot.dto.ReminderCreateRequest;
import com.studypilot.tool.EmailToolService;
import com.studypilot.tool.ReminderToolService;
import com.studypilot.service.PlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
/**
 * StudyMcpTools: 工具层能力，执行外部动作（邮件/提醒等）。
 */
public class StudyMcpTools {

    private final PlanService planService;
    private final EmailToolService emailToolService;
    private final ReminderToolService reminderToolService;

    @Tool(description = "Generate structured study plan")
    public PlanResult generateStudyPlan(String subject, Integer daysLeft, Integer dailyHours, String currentLevel, String target) {
        // MCP 能力直接复用内部 PlanService，避免重复实现。
        ExtractedPlanParams params = ExtractedPlanParams.builder()
                .subject(subject)
                .daysLeft(daysLeft)
                .dailyHours(dailyHours)
                .currentLevel(currentLevel)
                .target(target)
                .build();
        return planService.generate(params, "mcp-session");
    }

    @Tool(description = "Send learning result email")
    public String sendEmail(String toEmail, String subject, String content) {
        // MCP 工具执行外部动作时，仍统一走工具层并记录日志。
        EmailSendRequest req = new EmailSendRequest();
        req.setSessionKey("mcp-session");
        req.setToEmail(toEmail);
        req.setSubject(subject);
        req.setContent(content);
        return emailToolService.send(req);
    }

    @Tool(description = "Create reminder task")
    public Long createReminder(String title, String remindAt, String description) {
        // 提醒创建通过 ReminderToolService 落库，便于后续接真实日历。
        ReminderCreateRequest req = new ReminderCreateRequest();
        req.setSessionKey("mcp-session");
        req.setTitle(title);
        req.setRemindAt(java.time.LocalDateTime.parse(remindAt));
        req.setDescription(description);
        return reminderToolService.createOne(req);
    }
}
