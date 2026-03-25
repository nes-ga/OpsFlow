package com.nes.OpsFlow.mapper;

import com.nes.OpsFlow.domain.Task;
import com.nes.OpsFlow.dto.TaskDetailResponse;
import com.nes.OpsFlow.dto.TaskListResponse;
import com.nes.OpsFlow.dto.TaskSearchParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface TaskMapper {
    void insert(Task task);

    List<TaskListResponse> findAll();

    List<TaskListResponse> search(TaskSearchParam param);

    long count(TaskSearchParam param);

    TaskDetailResponse findDetailById(Long taskId);

    Task findById(Long taskId);

    int update(Task task);

    int updateStatus(Task task);

    int softDelete(Long taskId);
}
