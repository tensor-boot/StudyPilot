package com.studypilot.router;

import com.studypilot.dto.IntentResult;
import org.springframework.stereotype.Component;

@Component
/**
 * IntentRouter: 任务识别与路由相关定义。
 */
public class IntentRouter {

    public IntentResult route(String message) {
        String lower = message.toLowerCase();
        if ((lower.contains("计划") || lower.contains("复习计划") || lower.contains("study plan")) &&
                (lower.contains("邮件") || lower.contains("发到") || lower.contains("send"))) {
            return IntentResult.builder().taskType(TaskType.COMPOSITE).reason("plan + email intent").build();
        }
        if (lower.contains("提醒") || lower.contains("日历") || lower.contains("remind")) {
            return IntentResult.builder().taskType(TaskType.REMINDER).reason("reminder keyword").build();
        }
        if (lower.contains("邮件") || lower.contains("邮箱") || lower.contains("send")) {
            return IntentResult.builder().taskType(TaskType.EMAIL).reason("email keyword").build();
        }
        if (lower.contains("总结") || lower.contains("重点") || lower.contains("summary")) {
            return IntentResult.builder().taskType(TaskType.SUMMARY).reason("summary keyword").build();
        }
        if (lower.contains("计划") || lower.contains("安排") || lower.contains("study plan")) {
            return IntentResult.builder().taskType(TaskType.PLAN).reason("plan keyword").build();
        }
        return IntentResult.builder().taskType(TaskType.QA).reason("default QA").build();
    }
}
