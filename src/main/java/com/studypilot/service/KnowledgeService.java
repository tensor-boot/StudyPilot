package com.studypilot.service;

import com.studypilot.dto.KnowledgeImportRequest;
import com.studypilot.entity.KnowledgeDocument;

/**
 * KnowledgeService: 业务服务层，承载可复用的领域逻辑与工具调用。
 */
public interface KnowledgeService {
    KnowledgeDocument importDoc(KnowledgeImportRequest request);
}
