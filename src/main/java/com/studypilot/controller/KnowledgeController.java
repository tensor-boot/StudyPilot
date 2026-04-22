package com.studypilot.controller;

import com.studypilot.common.ApiResponse;
import com.studypilot.dto.KnowledgeImportRequest;
import com.studypilot.entity.KnowledgeDocument;
import com.studypilot.service.KnowledgeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/knowledge")
@RequiredArgsConstructor
/**
 * KnowledgeController: HTTP 接口层，负责参数接收、校验与统一响应封装。
 */
public class KnowledgeController {

    private final KnowledgeService knowledgeService;

    @PostMapping("/import")
    public ApiResponse<KnowledgeDocument> importDoc(@RequestBody @Valid KnowledgeImportRequest request) {
        return ApiResponse.ok(knowledgeService.importDoc(request));
    }
}
