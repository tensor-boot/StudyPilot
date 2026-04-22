package com.studypilot.controller;

import com.studypilot.common.ApiResponse;
import com.studypilot.dto.ReminderCreateRequest;
import com.studypilot.tool.ReminderToolService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reminder")
@RequiredArgsConstructor
/**
 * ReminderController: HTTP 接口层，负责参数接收、校验与统一响应封装。
 */
public class ReminderController {

    private final ReminderToolService reminderToolService;

    @PostMapping("/create")
    public ApiResponse<Long> create(@RequestBody @Valid ReminderCreateRequest request) {
        return ApiResponse.ok(reminderToolService.createOne(request));
    }
}
