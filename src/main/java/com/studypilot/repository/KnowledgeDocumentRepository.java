package com.studypilot.repository;

import com.studypilot.entity.KnowledgeDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * KnowledgeDocumentRepository: 数据访问层，封装实体的持久化操作。
 */
public interface KnowledgeDocumentRepository extends JpaRepository<KnowledgeDocument, Long> {

    @Query("""
            select k from KnowledgeDocument k
            where lower(k.content) like lower(concat('%', :keyword, '%'))
               or lower(k.title) like lower(concat('%', :keyword, '%'))
            """)
    List<KnowledgeDocument> searchByKeyword(@Param("keyword") String keyword);
}
