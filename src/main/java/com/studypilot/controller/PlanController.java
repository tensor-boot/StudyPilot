package com.studypilot.controller;

import com.studypilot.common.ApiResponse;
import com.studypilot.dto.ExtractedPlanParams;
import com.studypilot.dto.PlanGenerateRequest;
import com.studypilot.dto.PlanResult;
import com.studypilot.service.PlanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/plan")
@RequiredArgsConstructor
public class PlanController {

    private final PlanService planService;

    @PostMapping("/generate")
    public ApiResponse<PlanResult> generate(@RequestBody @Valid PlanGenerateRequest request) {
        ExtractedPlanParams params = ExtractedPlanParams.builder()
                .subject(request.getSubject())
                .daysLeft(request.getDaysLeft())
                .dailyHours(request.getDailyHours())
                .currentLevel(request.getCurrentLevel())
                .target(request.getTarget())
                .build();
        return ApiResponse.ok(planService.generate(params, request.getSessionKey()));
    }
}
