package com.studypilot.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.studypilot.common.BizException;
import com.studypilot.dto.SummaryResultDto;
import com.studypilot.entity.KnowledgeDocument;
import com.studypilot.entity.SummaryResult;
import com.studypilot.repository.KnowledgeDocumentRepository;
import com.studypilot.repository.SummaryResultRepository;
import com.studypilot.service.SummaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
@RequiredArgsConstructor
/**
 * SummaryServiceImpl: 业务服务层，承载可复用的领域逻辑与工具调用。
 */
public class SummaryServiceImpl implements SummaryService {

    private final KnowledgeDocumentRepository knowledgeDocumentRepository;
    private final SummaryResultRepository summaryResultRepository;
    private final ObjectMapper objectMapper;

    @Override
    public SummaryResultDto summarize(Long documentId, String mode, String sessionKey) {
        KnowledgeDocument doc = knowledgeDocumentRepository.findById(documentId)
                .orElseThrow(() -> new BizException("DOC_NOT_FOUND", "文档不存在"));

        String[] sentences = doc.getContent().split("[。.!?]");
        SummaryResultDto dto = SummaryResultDto.builder()
                .mode(mode)
                .title(doc.getTitle())
                .highlights(Arrays.stream(sentences).limit(5).map(String::trim).filter(s -> !s.isBlank()).toList())
                .actions(Arrays.asList("按提纲复习", "整理错题", "完成两套练习"))
                .build();

        SummaryResult sr = new SummaryResult();
        sr.setSessionKey(sessionKey);
        sr.setDocumentId(documentId);
        sr.setMode(mode);
        try {
            sr.setSummaryJson(objectMapper.writeValueAsString(dto));
        } catch (JsonProcessingException e) {
            sr.setSummaryJson("{}");
        }
        summaryResultRepository.save(sr);
        return dto;
    }
}
