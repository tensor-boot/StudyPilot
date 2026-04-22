package com.studypilot.tool;

import com.studypilot.dto.PlanResult;
import com.studypilot.dto.ReminderCreateRequest;

import java.time.LocalTime;
import java.util.List;

public interface ReminderToolService {
    Long createOne(ReminderCreateRequest request);
    List<Long> createByPlan(String sessionKey, PlanResult planResult, LocalTime time);
}
