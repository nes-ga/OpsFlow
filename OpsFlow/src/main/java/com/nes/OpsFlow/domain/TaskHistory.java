package com.nes.OpsFlow.domain;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class TaskHistory {

    private Long id;
    private Long taskId;
    private String actionType;
    private String beforeValue;
    private String afterValue;
    private String actionNote;
    private Long actorId;
    private LocalDateTime createdAt;
}
