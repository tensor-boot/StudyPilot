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
public class ReminderController {

    private final ReminderToolService reminderToolService;

    @PostMapping("/create")
    public ApiResponse<Long> create(@RequestBody @Valid ReminderCreateRequest request) {
        return ApiResponse.ok(reminderToolService.createOne(request));
    }
}
