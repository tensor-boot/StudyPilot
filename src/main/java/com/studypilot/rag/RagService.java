package com.studypilot.rag;

import com.studypilot.entity.KnowledgeDocument;
import com.studypilot.repository.KnowledgeDocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
/**
 * RagService: 业务服务层，承载可复用的领域逻辑与工具调用。
 */
public class RagService {

    private final KnowledgeDocumentRepository knowledgeDocumentRepository;

    public List<KnowledgeDocument> retrieve(String question) {
        // 轻量检索实现：基于关键词命中文档标题/正文，优先保证 Demo 可跑通。
        String[] parts = question.split("\\s+");
        if (parts.length == 0) {
            return List.of();
        }
        return knowledgeDocumentRepository.searchByKeyword(parts[0]);
    }
}
