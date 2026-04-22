package com.studypilot.repository;

import com.studypilot.entity.ReminderTask;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * ReminderTaskRepository: 数据访问层，封装实体的持久化操作。
 */
public interface ReminderTaskRepository extends JpaRepository<ReminderTask, Long> {
}
