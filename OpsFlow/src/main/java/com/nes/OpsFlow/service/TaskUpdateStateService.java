package com.nes.OpsFlow.service;

import com.nes.OpsFlow.domain.Task;
import com.nes.OpsFlow.dto.TaskStatusUpdateRequest;
import com.nes.OpsFlow.mapper.TaskMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Set;

@Service
public class TaskUpdateStateService {

    private final TaskMapper taskMapper;
    private final TaskHistoryService taskHistoryService;

    public TaskUpdateStateService(TaskMapper taskMapper, TaskHistoryService taskHistoryService){
        this.taskMapper = taskMapper;
        this.taskHistoryService = taskHistoryService;
    }

    @Transactional
    public void updateStatus(Long taskId, TaskStatusUpdateRequest request){
        Task existingTask = taskMapper.findById(taskId);
        if(existingTask == null){
            throw new IllegalArgumentException("존재하지 않는 작업입니다. id= "+ taskId);
        }

        String currentStatus = existingTask.getStatus();;
        String newStatus = request.getStatus();

        validateStatus(newStatus);
        validateStatusTransition(currentStatus, newStatus);

        existingTask.setStatus(newStatus);

        LocalDateTime now = LocalDateTime.now();

        if ("IN_PROGRESS".equals(newStatus)) {
            if (existingTask.getStartedAt() == null) {
                existingTask.setStartedAt(now);
            }
            existingTask.setCompletedAt(null);
        } else if ("COMPLETED".equals(newStatus)) {
            if (existingTask.getStartedAt() == null) {
                existingTask.setStartedAt(now);
            }
            existingTask.setCompletedAt(now);
        } else if ("FAILED".equals(newStatus)) {
            if (existingTask.getStartedAt() == null) {
                existingTask.setStartedAt(now);
            }
            existingTask.setCompletedAt(null);
        } else if ("RETRYING".equals(newStatus)) {
            existingTask.setCompletedAt(null);
        } else if ("REQUESTED".equals(newStatus)
                || "ASSIGNED".equals(newStatus)
                || "HOLD".equals(newStatus)
                || "CANCELED".equals(newStatus)) {
            if ("CANCELED".equals(newStatus)) {
                existingTask.setCompletedAt(null);
            }
        }

        taskMapper.updateStatus(existingTask);

        taskHistoryService.create(
                existingTask.getId(),
                "STATUS_CHAGED",
                currentStatus,
                newStatus,
                request.getActionNote(),
                request.getActorId()
        );
    }

    private void validateStatus(String status) {
        Set<String> validStatuses = Set.of(
                "REQUESTED",
                "ASSIGNED",
                "IN_PROGRESS",
                "COMPLETED",
                "FAILED",
                "RETRYING",
                "HOLD",
                "CANCELED"
        );

        if (!validStatuses.contains(status)) {
            throw new IllegalArgumentException("유효하지 않은 상태값입니다. status=" + status);
        }
    }

    private void validateStatusTransition(String currentStatus, String newStatus) {
        if (currentStatus.equals(newStatus)) {
            return;
        }

        Map<String, Set<String>> allowedTransitions = Map.of(
                "REQUESTED", Set.of("ASSIGNED", "IN_PROGRESS", "CANCELED"),
                "ASSIGNED", Set.of("IN_PROGRESS", "HOLD", "CANCELED"),
                "IN_PROGRESS", Set.of("COMPLETED", "FAILED", "HOLD", "CANCELED"),
                "FAILED", Set.of("RETRYING", "HOLD"),
                "RETRYING", Set.of("IN_PROGRESS", "COMPLETED", "FAILED"),
                "HOLD", Set.of("ASSIGNED", "IN_PROGRESS", "CANCELED"),
                "COMPLETED", Set.of(),
                "CANCELED", Set.of()
        );

        Set<String> nextStatuses = allowedTransitions.get(currentStatus);
        if (nextStatuses == null || !nextStatuses.contains(newStatus)) {
            throw new IllegalArgumentException(
                    "허용되지 않은 상태 변경입니다. currentStatus=" + currentStatus + ", newStatus=" + newStatus
            );
        }
    }
}
