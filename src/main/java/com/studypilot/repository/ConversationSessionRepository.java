package com.studypilot.repository;

import com.studypilot.entity.ConversationSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ConversationSessionRepository extends JpaRepository<ConversationSession, Long> {
    Optional<ConversationSession> findBySessionKey(String sessionKey);
}
