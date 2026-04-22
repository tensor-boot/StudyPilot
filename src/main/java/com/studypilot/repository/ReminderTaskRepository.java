package com.studypilot.repository;

import com.studypilot.entity.ReminderTask;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReminderTaskRepository extends JpaRepository<ReminderTask, Long> {
}
