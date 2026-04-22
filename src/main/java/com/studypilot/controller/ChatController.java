package com.studypilot.controller;

import com.studypilot.common.ApiResponse;
import com.studypilot.dto.ChatRequest;
import com.studypilot.dto.ChatResponse;
import com.studypilot.service.ChatService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
/**
 * ChatController: HTTP 接口层，负责参数接收、校验与统一响应封装。
 */
public class ChatController {

    private final ChatService chatService;

    @PostMapping("/chat")
    public ApiResponse<ChatResponse> chat(@RequestBody @Valid ChatRequest request) {
        return ApiResponse.ok(chatService.chat(request));
    }
}
