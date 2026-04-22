package com.studypilot.repository;

import com.studypilot.entity.ConversationMessage;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * ConversationMessageRepository: 数据访问层，封装实体的持久化操作。
 */
public interface ConversationMessageRepository extends JpaRepository<ConversationMessage, Long> {
}
