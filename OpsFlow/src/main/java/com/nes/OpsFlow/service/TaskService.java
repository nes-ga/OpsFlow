package com.nes.OpsFlow.service;

import com.nes.OpsFlow.domain.Task;
import com.nes.OpsFlow.dto.*;
import com.nes.OpsFlow.mapper.TaskMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.lang.annotation.Target;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class TaskService {

    private final TaskMapper taskMapper;
    private final TaskHistoryService taskHistoryService;

    public TaskService(TaskMapper taskMapper, TaskHistoryService taskHistoryService){
        this.taskMapper = taskMapper;
        this.taskHistoryService = taskHistoryService;
    }

    @Transactional
    public Long create(TaskCreateRequest request){
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setTaskType(request.getTaskType());
        task.setTargetSystem(request.getTargetSystem());
        task.setStatus("REQUESTED");
        task.setPriority(request.getPriority() == null || request.getPriority().isBlank()
                ? "MEDIUM" : request.getPriority());
        task.setRequesterId(request.getRequesterId());
        task.setAssigneeId(request.getAssigneeId());
        task.setDueAt(request.getDueAt());
        task.setStartedAt(null);
        task.setCompletedAt(null);

        taskMapper.insert(task);

        taskHistoryService.create(
                task.getId(),
                "CREATED",
                null,
                "REQUESTED",
                "작업이 생성되었습니다",
                request.getRequesterId()
        );

        return task.getId();
    }

    public TaskPageResponse getTasks(TaskSearchCondition condition, TaskPageRequest request) {
//        return taskMapper.findAll();
        TaskSearchParam param = new TaskSearchParam(condition, request.getOffset(), request.getSize());
        long totalCount = taskMapper.count(param);

        return new TaskPageResponse(
                taskMapper.search(param),
                totalCount,
                request.getPage(),
                request.getSize()
        );
    }

    public TaskDetailResponse getTask(Long taskId) {
        TaskDetailResponse detail = taskMapper.findDetailById(taskId);
        if (detail == null) {
            throw new IllegalArgumentException("존재하지 않는 작업입니다. id=" + taskId);
        }
        return detail;
    }

    @Transactional
    public void update(Long taskId, TaskUpdateRequest request){
        Task existingTask = taskMapper.findById(taskId);
        if (existingTask == null) {
            throw new IllegalArgumentException("존재하지 않는 작업입니다. id=" + taskId);
        }

        existingTask.setTitle(request.getTitle());
        existingTask.setDescription(request.getDescription());
        existingTask.setTaskType(request.getTaskType());
        existingTask.setTargetSystem(request.getTargetSystem());
        existingTask.setPriority(request.getPriority() == null || request.getPriority().isBlank()
                ? "MEDIUM" : request.getPriority());
        existingTask.setAssigneeId(request.getAssigneeId());
        existingTask.setDueAt(request.getDueAt());

        taskMapper.update(existingTask);
    }

    @Transactional
    public void delete(Long taskId) {
        Task existingTask = taskMapper.findById(taskId);
        if (existingTask == null) {
            throw new IllegalArgumentException("존재하지 않는 작업입니다. id=" + taskId);
        }

        taskMapper.softDelete(taskId);
    }
}
