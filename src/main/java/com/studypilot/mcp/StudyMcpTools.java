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
public class StudyMcpTools {

    private final PlanService planService;
    private final EmailToolService emailToolService;
    private final ReminderToolService reminderToolService;

    @Tool(description = "Generate structured study plan")
    public PlanResult generateStudyPlan(String subject, Integer daysLeft, Integer dailyHours, String currentLevel, String target) {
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
        EmailSendRequest req = new EmailSendRequest();
        req.setSessionKey("mcp-session");
        req.setToEmail(toEmail);
        req.setSubject(subject);
        req.setContent(content);
        return emailToolService.send(req);
    }

    @Tool(description = "Create reminder task")
    public Long createReminder(String title, String remindAt, String description) {
        ReminderCreateRequest req = new ReminderCreateRequest();
        req.setSessionKey("mcp-session");
        req.setTitle(title);
        req.setRemindAt(java.time.LocalDateTime.parse(remindAt));
        req.setDescription(description);
        return reminderToolService.createOne(req);
    }
}
