package com.studypilot.controller;

import com.studypilot.common.ApiResponse;
import com.studypilot.dto.EmailSendRequest;
import com.studypilot.tool.EmailToolService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
@RequiredArgsConstructor
/**
 * EmailController: HTTP 接口层，负责参数接收、校验与统一响应封装。
 */
public class EmailController {

    private final EmailToolService emailToolService;

    @PostMapping("/send")
    public ApiResponse<String> send(@RequestBody @Valid EmailSendRequest request) {
        return ApiResponse.ok(emailToolService.send(request));
    }
}
