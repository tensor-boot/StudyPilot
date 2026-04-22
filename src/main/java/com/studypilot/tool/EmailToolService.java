package com.studypilot.tool;

import com.studypilot.dto.EmailSendRequest;

/**
 * EmailToolService: 业务服务层，承载可复用的领域逻辑与工具调用。
 */
public interface EmailToolService {
    String send(EmailSendRequest request);
}
