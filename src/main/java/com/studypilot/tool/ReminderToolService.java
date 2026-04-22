package com.studypilot.tool;

import com.studypilot.dto.PlanResult;
import com.studypilot.dto.ReminderCreateRequest;

import java.time.LocalTime;
import java.util.List;

/**
 * ReminderToolService: 业务服务层，承载可复用的领域逻辑与工具调用。
 */
public interface ReminderToolService {
    Long createOne(ReminderCreateRequest request);
    List<Long> createByPlan(String sessionKey, PlanResult planResult, LocalTime time);
}
