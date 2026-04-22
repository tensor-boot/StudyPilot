package com.studypilot.tool;

import com.studypilot.dto.EmailSendRequest;

public interface EmailToolService {
    String send(EmailSendRequest request);
}
