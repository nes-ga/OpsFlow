package com.nes.OpsFlow.service;

import com.nes.OpsFlow.domain.TaskHistory;
import com.nes.OpsFlow.dto.TaskHistoryResponse;
import com.nes.OpsFlow.mapper.TaskHistoryMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class TaskHistoryService {

    private final TaskHistoryMapper taskHistoryMapper;

    public TaskHistoryService(TaskHistoryMapper taskHistoryMapper){
        this.taskHistoryMapper = taskHistoryMapper;
    }

    @Transactional
    public void create(Long taskId, String actionType, String beforeValue,
                       String afterValue, String actionNote, Long actorId) {
        TaskHistory history = new TaskHistory();
        history.setTaskId(taskId);
        history.setActionType(actionType);
        history.setBeforeValue(beforeValue);
        history.setAfterValue(afterValue);
        history.setActionNote(actionNote);
        history.setActorId(actorId);

        taskHistoryMapper.insert(history);
    }

    public List<TaskHistoryResponse> getHistories(Long taskId) {
        return taskHistoryMapper.findByTaskId(taskId);
    }
}
