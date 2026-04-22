package com.studypilot.service;

import com.studypilot.dto.KnowledgeImportRequest;
import com.studypilot.entity.KnowledgeDocument;

public interface KnowledgeService {
    KnowledgeDocument importDoc(KnowledgeImportRequest request);
}
