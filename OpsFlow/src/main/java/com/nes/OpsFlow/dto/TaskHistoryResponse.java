package com.nes.OpsFlow.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskHistoryResponse {

    private Long id;
    private Long taskId;
    private String actionType;
    private String beforeValue;
    private String afterValue;
    private String actionNote;
    private Long actorId;
    private LocalDateTime createdAt;
}
