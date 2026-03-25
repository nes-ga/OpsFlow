package com.nes.OpsFlow.domain;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Task {
    private Long id;
    private String title;
    private String description;
    private String taskType;
    private String targetSystem;
    private String status;
    private String priority;
    private Long requesterId;
    private Long assigneeId;
    private LocalDateTime dueAt;
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
    private String deletedYn;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
