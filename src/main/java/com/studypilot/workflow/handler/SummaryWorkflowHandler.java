package com.studypilot.workflow.handler;

import com.studypilot.dto.ChatResponse;
import com.studypilot.dto.SummaryResultDto;
import com.studypilot.entity.ConversationSession;
import com.studypilot.repository.KnowledgeDocumentRepository;
import com.studypilot.router.TaskType;
import com.studypilot.service.SummaryService;
import com.studypilot.workflow.WorkflowHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
/**
 * SummaryWorkflowHandler: 工作流编排相关组件，负责按任务类型执行可解释的步骤。
 */
public class SummaryWorkflowHandler implements WorkflowHandler {

    private final SummaryService summaryService;
    private final KnowledgeDocumentRepository knowledgeDocumentRepository;

    @Override
    public TaskType taskType() {
        return TaskType.SUMMARY;
    }

    @Override
    public ChatResponse handle(ConversationSession session, String message) {
        Long docId = knowledgeDocumentRepository.findAll().stream().findFirst().map(d -> d.getId()).orElse(null);
        if (docId == null) {
            return ChatResponse.builder().taskType("SUMMARY").reply("没有可总结的资料，请先导入知识文档。").build();
        }
        String mode = message.contains("面试") ? "面试背诵" : message.contains("核心") ? "核心知识点" : "考试重点";
        SummaryResultDto dto = summaryService.summarize(docId, mode, session.getSessionKey());
        return ChatResponse.builder().taskType("SUMMARY").reply("总结完成").payload(dto).build();
    }
}
