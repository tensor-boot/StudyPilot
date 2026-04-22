package com.studypilot.tool.impl;

import com.studypilot.dto.EmailSendRequest;
import com.studypilot.entity.EmailLog;
import com.studypilot.repository.EmailLogRepository;
import com.studypilot.tool.EmailToolService;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
/**
 * EmailToolServiceImpl: 业务服务层，承载可复用的领域逻辑与工具调用。
 */
public class EmailToolServiceImpl implements EmailToolService {

    private final JavaMailSender javaMailSender;
    private final EmailLogRepository emailLogRepository;

    @Override
    public String send(EmailSendRequest request) {
        EmailLog log = new EmailLog();
        log.setSessionKey(request.getSessionKey());
        log.setToEmail(request.getToEmail());
        log.setSubject(request.getSubject());
        log.setContent(request.getContent());
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(request.getToEmail());
            message.setSubject(request.getSubject());
            message.setText(request.getContent());
            javaMailSender.send(message);
            log.setStatus("SUCCESS");
            emailLogRepository.save(log);
            return "邮件发送成功";
        } catch (Exception ex) {
            log.setStatus("FAILED");
            log.setErrorMessage(ex.getMessage());
            emailLogRepository.save(log);
            return "邮件发送失败: " + ex.getMessage();
        }
    }
}
