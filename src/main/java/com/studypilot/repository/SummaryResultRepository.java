package com.studypilot.repository;

import com.studypilot.entity.SummaryResult;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * SummaryResultRepository: 数据访问层，封装实体的持久化操作。
 */
public interface SummaryResultRepository extends JpaRepository<SummaryResult, Long> {
}
