package com.nes.OpsFlow.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskListResponse {
    private Long id;
    private String title;
    private String taskType;
    private String targetSystem;
    private String status;
    private String priority;
    private Long requesterId;
    private Long assigneeId;
    private LocalDateTime dueAt;
    private LocalDateTime createdAt;
}
