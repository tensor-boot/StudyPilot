package com.studypilot.service.impl;

import com.studypilot.dto.ChatResponse;
import com.studypilot.entity.KnowledgeDocument;
import com.studypilot.rag.RagService;
import com.studypilot.service.QaService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
/**
 * QaServiceImpl: 业务服务层，承载可复用的领域逻辑与工具调用。
 */
public class QaServiceImpl implements QaService {

    private final RagService ragService;
    private final ChatClient chatClient;

    @Override
    public ChatResponse answer(String message) {
        // 先检索后回答：RAG 的核心约束，避免无依据生成。
        List<KnowledgeDocument> docs = ragService.retrieve(message);
        if (docs.isEmpty()) {
            return ChatResponse.builder()
                    .taskType("QA")
                    .reply("未命中课程资料，我不能基于空资料回答。请先导入相关文档。")
                    .payload(null)
                    .build();
        }
        String context = docs.stream().limit(3)
                .map(d -> "标题:" + d.getTitle() + " 内容:" + d.getContent())
                .reduce("", (a, b) -> a + "\n" + b);

        // 仅将检索到的资料作为上下文注入模型，确保回答可追溯。
        String reply = chatClient.prompt()
                .system("你是校园学习助手。必须基于提供资料回答，并附上来源标题。")
                .user("问题:" + message + "\n资料:\n" + context)
                .call()
                .content();

        return ChatResponse.builder()
                .taskType("QA")
                .reply(reply)
                .payload(docs.stream().limit(3).map(KnowledgeDocument::getTitle).toList())
                .build();
    }
}
