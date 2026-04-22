package com.studypilot.tool.impl;

import com.studypilot.dto.PlanItem;
import com.studypilot.dto.PlanResult;
import com.studypilot.dto.ReminderCreateRequest;
import com.studypilot.entity.ReminderTask;
import com.studypilot.repository.ReminderTaskRepository;
import com.studypilot.tool.ReminderToolService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
/**
 * ReminderToolServiceImpl: 业务服务层，承载可复用的领域逻辑与工具调用。
 */
public class ReminderToolServiceImpl implements ReminderToolService {

    private final ReminderTaskRepository reminderTaskRepository;

    @Override
    public Long createOne(ReminderCreateRequest request) {
        ReminderTask task = new ReminderTask();
        task.setSessionKey(request.getSessionKey());
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setRemindAt(request.getRemindAt());
        task.setStatus("CREATED");
        return reminderTaskRepository.save(task).getId();
    }

    @Override
    public List<Long> createByPlan(String sessionKey, PlanResult planResult, LocalTime time) {
        List<Long> ids = new ArrayList<>();
        LocalDate start = LocalDate.now();
        for (PlanItem item : planResult.getItems()) {
            ReminderTask task = new ReminderTask();
            task.setSessionKey(sessionKey);
            task.setTitle(planResult.getSubject() + " Day " + item.getDay());
            task.setDescription(item.getTasks());
            task.setRemindAt(start.plusDays(item.getDay() - 1L).atTime(time));
            task.setStatus("CREATED");
            ids.add(reminderTaskRepository.save(task).getId());
        }
        return ids;
    }
}
