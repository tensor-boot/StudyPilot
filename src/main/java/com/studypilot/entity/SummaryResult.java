package com.studypilot.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
/**
 * SummaryResult: JPA 实体定义，用于映射数据库表结构。
 */
public class SummaryResult extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sessionKey;
    private Long documentId;
    private String mode;

    @Lob
    private String summaryJson;
}
