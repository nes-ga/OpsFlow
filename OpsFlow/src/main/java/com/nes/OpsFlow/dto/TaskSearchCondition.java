package com.nes.OpsFlow.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@NoArgsConstructor
public class TaskSearchCondition {

    private String keyword;
    private String status;
    private String taskType;
    private String targetSystem;
    private Long requesterId;
    private Long assigneeId;
    private String priority;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate startDate;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate endDate;
}
