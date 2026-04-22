package com.studypilot.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EmailSendRequest {
    private String sessionKey;
    @NotBlank
    @Email
    private String toEmail;
    @NotBlank
    private String subject;
    private String content;
}
