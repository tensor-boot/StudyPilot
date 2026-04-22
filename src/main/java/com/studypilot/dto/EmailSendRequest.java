package com.studypilot.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
/**
 * EmailSendRequest: DTO 对象，定义接口或模块间数据结构。
 */
public class EmailSendRequest {
    private String sessionKey;
    @NotBlank
    @Email
    private String toEmail;
    @NotBlank
    private String subject;
    private String content;
}
