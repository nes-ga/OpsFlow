package com.nes.OpsFlow.mapper;

import com.nes.OpsFlow.domain.TaskHistory;
import com.nes.OpsFlow.dto.TaskHistoryResponse;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface TaskHistoryMapper {
    void insert(TaskHistory taskHistory);

    List<TaskHistoryResponse> findByTaskId(Long taskId);
}
