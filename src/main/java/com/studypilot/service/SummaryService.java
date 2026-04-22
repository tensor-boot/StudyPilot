package com.studypilot.service;

import com.studypilot.dto.SummaryResultDto;

/**
 * SummaryService: 业务服务层，承载可复用的领域逻辑与工具调用。
 */
public interface SummaryService {
    SummaryResultDto summarize(Long documentId, String mode, String sessionKey);
}
