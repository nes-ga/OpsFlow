package com.nes.OpsFlow.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class TaskPageResponse {

    private List<TaskListResponse> content;
    private long totalCount;
    private int page;
    private int size;
    private int totalPages;

    public TaskPageResponse(List<TaskListResponse> content, long totalCount, int page, int size) {
        this.content = content;
        this.totalCount = totalCount;
        this.page = page;
        this.size = size;
        this.totalPages = (int) Math.ceil((double) totalCount / size);
    }
}
