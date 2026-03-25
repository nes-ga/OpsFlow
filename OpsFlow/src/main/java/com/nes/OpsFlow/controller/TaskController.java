package com.nes.OpsFlow.controller;

import com.nes.OpsFlow.dto.*;
import com.nes.OpsFlow.service.TaskService;
import com.nes.OpsFlow.service.TaskUpdateStateService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/task")
public class TaskController {

    private final TaskService taskService;
    private final TaskUpdateStateService taskUpdateStateService;

    public TaskController(TaskService taskService, TaskUpdateStateService taskUpdateStateService) {
        this.taskService = taskService;
        this.taskUpdateStateService = taskUpdateStateService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String,Long> create(@Valid @RequestBody TaskCreateRequest request){
        Long taskId = taskService.create(request);
        return Map.of("id",taskId);
    }

    @GetMapping
    public TaskPageResponse getTask(TaskSearchCondition condition, TaskPageRequest request){
//        return taskService.getTasks();
        return taskService.getTasks(condition,request);
    }

    @GetMapping("/{taskId}")
    public TaskDetailResponse getTask(@PathVariable Long taskId){
        return taskService.getTask(taskId);
    }

    @PatchMapping("/{taskId}")
    public Map<String, String> update(@PathVariable Long taskId, @Valid @RequestBody TaskUpdateRequest request){

        taskService.update(taskId, request);
        return Map.of("message", "작업이 수정되었습니다.");
    }

    @PatchMapping("/{taskId}/status")
    public Map<String, String> updateStatus (@PathVariable Long taskId, @Valid @RequestBody TaskStatusUpdateRequest request){
        taskUpdateStateService.updateStatus(taskId, request);

        return Map.of("message", "작업 상태가 변경되었습니다.");
    }

    @DeleteMapping("/{taskId}")
    public Map<String, String> delete(@PathVariable Long taskId) {
        taskService.delete(taskId);
        return Map.of("message", "작업이 삭제되었습니다.");
    }
}
