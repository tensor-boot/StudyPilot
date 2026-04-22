package com.studypilot.service;

import com.studypilot.dto.SummaryResultDto;

public interface SummaryService {
    SummaryResultDto summarize(Long documentId, String mode, String sessionKey);
}
