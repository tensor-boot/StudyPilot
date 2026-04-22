package com.studypilot.service;

import com.studypilot.dto.ExtractedPlanParams;
import com.studypilot.dto.PlanResult;

/**
 * PlanService: 业务服务层，承载可复用的领域逻辑与工具调用。
 */
public interface PlanService {
    ExtractedPlanParams extractParams(String message);
    PlanResult generate(ExtractedPlanParams params, String sessionKey);
}
