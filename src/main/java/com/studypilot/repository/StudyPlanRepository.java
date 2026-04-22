package com.studypilot.repository;

import com.studypilot.entity.StudyPlan;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * StudyPlanRepository: 数据访问层，封装实体的持久化操作。
 */
public interface StudyPlanRepository extends JpaRepository<StudyPlan, Long> {
}
