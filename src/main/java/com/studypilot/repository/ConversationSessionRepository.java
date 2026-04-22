package com.studypilot.repository;

import com.studypilot.entity.ConversationSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * ConversationSessionRepository: 数据访问层，封装实体的持久化操作。
 */
public interface ConversationSessionRepository extends JpaRepository<ConversationSession, Long> {
    Optional<ConversationSession> findBySessionKey(String sessionKey);
}
