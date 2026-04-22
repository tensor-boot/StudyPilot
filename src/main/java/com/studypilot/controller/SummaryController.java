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
public class SummaryController {

    private final SummaryService summaryService;

    @PostMapping("/generate")
    public ApiResponse<SummaryResultDto> generate(@RequestBody @Valid SummaryRequest request) {
        return ApiResponse.ok(summaryService.summarize(request.getDocumentId(), request.getMode(), request.getSessionKey()));
    }
}
