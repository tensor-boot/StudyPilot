package com.studypilot.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.studypilot.dto.ExtractedPlanParams;
import com.studypilot.dto.PlanItem;
import com.studypilot.dto.PlanResult;
import com.studypilot.entity.StudyPlan;
import com.studypilot.repository.StudyPlanRepository;
import com.studypilot.service.PlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
/**
 * PlanServiceImpl: 业务服务层，承载可复用的领域逻辑与工具调用。
 */
public class PlanServiceImpl implements PlanService {

    private final StudyPlanRepository studyPlanRepository;
    private final ObjectMapper objectMapper;

    @Override
    public ExtractedPlanParams extractParams(String message) {
        // Demo 版使用规则抽取，稳定且易解释；后续可替换为 LLM 结构化抽取。
        Integer days = extractInt(message, "(\\d+)\\s*天");
        Integer hours = extractInt(message, "(\\d+)\\s*小时");
        String subject = message.contains("数据库") ? "数据库" : message.contains("操作系统") ? "操作系统" : null;
        String current = message.contains("零基础") ? "beginner" : "intermediate";
        String target = message.contains("高分") ? "exam-high-score" : "pass-exam";
        return ExtractedPlanParams.builder()
                .subject(subject)
                .daysLeft(days)
                .dailyHours(hours)
                .currentLevel(current)
                .target(target)
                .build();
    }

    @Override
    public PlanResult generate(ExtractedPlanParams params, String sessionKey) {
        // 按天生成结构化学习任务，便于后续提醒拆分和邮件发送。
        List<PlanItem> items = new ArrayList<>();
        for (int i = 1; i <= params.getDaysLeft(); i++) {
            items.add(PlanItem.builder()
                    .day(i)
                    .focus("Day " + i + " - " + params.getSubject() + " 核心专题")
                    .tasks("概念复习 + 习题演练 + 错题回顾")
                    .estimatedHours(params.getDailyHours())
                    .build());
        }
        PlanResult result = PlanResult.builder()
                .subject(params.getSubject())
                .daysLeft(params.getDaysLeft())
                .dailyHours(params.getDailyHours())
                .strategy(params.getCurrentLevel() + " -> " + params.getTarget())
                .items(items)
                .build();

        StudyPlan sp = new StudyPlan();
        sp.setSessionKey(sessionKey);
        sp.setSubject(result.getSubject());
        sp.setDaysLeft(result.getDaysLeft());
        sp.setDailyHours(result.getDailyHours());
        sp.setCurrentLevel(params.getCurrentLevel());
        sp.setTarget(params.getTarget());
        try {
            sp.setPlanJson(objectMapper.writeValueAsString(result));
        } catch (JsonProcessingException e) {
            sp.setPlanJson("{}");
        }
        studyPlanRepository.save(sp);
        return result;
    }

    private Integer extractInt(String message, String regex) {
        Matcher m = Pattern.compile(regex).matcher(message);
        return m.find() ? Integer.parseInt(m.group(1)) : null;
    }
}
