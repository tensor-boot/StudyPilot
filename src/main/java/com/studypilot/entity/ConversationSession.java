package com.studypilot.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
/**
 * ConversationSession: JPA 实体定义，用于映射数据库表结构。
 */
public class ConversationSession extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String sessionKey;

    private String userId;

    @Lob
    private String lastResultJson;
}
