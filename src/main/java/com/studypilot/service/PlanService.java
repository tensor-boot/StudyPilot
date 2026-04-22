package com.studypilot.service;

import com.studypilot.dto.ExtractedPlanParams;
import com.studypilot.dto.PlanResult;

public interface PlanService {
    ExtractedPlanParams extractParams(String message);
    PlanResult generate(ExtractedPlanParams params, String sessionKey);
}
