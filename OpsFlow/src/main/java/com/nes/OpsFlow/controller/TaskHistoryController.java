package com.nes.OpsFlow.controller;

import com.nes.OpsFlow.dto.TaskHistoryResponse;
import com.nes.OpsFlow.service.TaskHistoryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/tasks/{taskId}/histories")
public class TaskHistoryController {

    private final TaskHistoryService taskHistoryService;

    public TaskHistoryController(TaskHistoryService taskHistoryService){
        this.taskHistoryService = taskHistoryService;
    }

    @GetMapping
    public List<TaskHistoryResponse> getHistories(@PathVariable Long taskId){
        return taskHistoryService.getHistories(taskId);
    }
}
