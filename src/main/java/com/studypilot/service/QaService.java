package com.studypilot.service;

import com.studypilot.dto.ChatResponse;

public interface QaService {
    ChatResponse answer(String message);
}
