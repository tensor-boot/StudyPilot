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
public class KnowledgeController {

    private final KnowledgeService knowledgeService;

    @PostMapping("/import")
    public ApiResponse<KnowledgeDocument> importDoc(@RequestBody @Valid KnowledgeImportRequest request) {
        return ApiResponse.ok(knowledgeService.importDoc(request));
    }
}
