package com.nes.OpsFlow.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class TaskSearchParam {

    private TaskSearchCondition condition;
    private int offset;
    private int size;

    public TaskSearchParam(TaskSearchCondition condition, int offset, int size) {
        this.condition = condition;
        this.offset = offset;
        this.size = size;
    }
}
