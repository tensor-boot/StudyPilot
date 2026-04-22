package com.studypilot.rag;

import com.studypilot.entity.KnowledgeDocument;
import com.studypilot.repository.KnowledgeDocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RagService {

    private final KnowledgeDocumentRepository knowledgeDocumentRepository;

    public List<KnowledgeDocument> retrieve(String question) {
        String[] parts = question.split("\\s+");
        if (parts.length == 0) {
            return List.of();
        }
        return knowledgeDocumentRepository.searchByKeyword(parts[0]);
    }
}
