package com.studypilot.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
/**
 * EmailLog: JPA 实体定义，用于映射数据库表结构。
 */
public class EmailLog extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sessionKey;
    private String toEmail;
    private String subject;

    @Lob
    private String content;

    private String status;
    private String errorMessage;
}
