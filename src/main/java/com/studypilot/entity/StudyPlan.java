package com.studypilot.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
/**
 * StudyPlan: JPA 实体定义，用于映射数据库表结构。
 */
public class StudyPlan extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sessionKey;
    private String subject;
    private Integer daysLeft;
    private Integer dailyHours;
    private String currentLevel;
    private String target;

    @Lob
    private String planJson;
}
