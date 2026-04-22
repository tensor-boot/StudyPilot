package com.studypilot.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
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
