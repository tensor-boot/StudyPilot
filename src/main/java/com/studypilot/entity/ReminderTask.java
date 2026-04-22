package com.studypilot.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
/**
 * ReminderTask: JPA 实体定义，用于映射数据库表结构。
 */
public class ReminderTask extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sessionKey;
    private String title;
    private LocalDateTime remindAt;

    @Lob
    private String description;

    private String status;
}
