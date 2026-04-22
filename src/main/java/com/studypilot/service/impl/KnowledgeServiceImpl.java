package com.studypilot.service.impl;

import com.studypilot.dto.KnowledgeImportRequest;
import com.studypilot.entity.KnowledgeDocument;
import com.studypilot.repository.KnowledgeDocumentRepository;
import com.studypilot.service.KnowledgeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KnowledgeServiceImpl implements KnowledgeService {

    private final KnowledgeDocumentRepository repository;

    @Override
    public KnowledgeDocument importDoc(KnowledgeImportRequest request) {
        KnowledgeDocument doc = new KnowledgeDocument();
        doc.setTitle(request.getTitle());
        doc.setSubject(request.getSubject());
        doc.setContent(request.getContent());
        doc.setSource(request.getSource());
        return repository.save(doc);
    }
}
