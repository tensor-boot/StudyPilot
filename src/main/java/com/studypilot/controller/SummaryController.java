package com.studypilot.controller;

import com.studypilot.common.ApiResponse;
import com.studypilot.dto.SummaryRequest;
import com.studypilot.dto.SummaryResultDto;
import com.studypilot.service.SummaryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/summary")
@RequiredArgsConstructor
/**
 * SummaryController: HTTP 接口层，负责参数接收、校验与统一响应封装。
 */
public class SummaryController {

    private final SummaryService summaryService;

    @PostMapping("/generate")
    public ApiResponse<SummaryResultDto> generate(@RequestBody @Valid SummaryRequest request) {
        return ApiResponse.ok(summaryService.summarize(request.getDocumentId(), request.getMode(), request.getSessionKey()));
    }
}
