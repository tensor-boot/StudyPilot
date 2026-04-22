package com.studypilot.repository;

import com.studypilot.entity.EmailLog;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * EmailLogRepository: 数据访问层，封装实体的持久化操作。
 */
public interface EmailLogRepository extends JpaRepository<EmailLog, Long> {
}
