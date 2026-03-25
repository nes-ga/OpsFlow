package com.nes.OpsFlow.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class TaskCreateRequest {

    @NotBlank(message = "제목은 필수입니다.")
    @Size(max = 200, message = "제목은 200자 이하여야 합니다.")
    private String title;

    private String description;

    @NotBlank(message = "작업 유형은 필수입니다.")
    private String taskType;

    @NotBlank(message = "대상 시스템은 필수입니다.")
    private String targetSystem;

    private String priority;

    @NotNull(message = "요청자는 필수입니다.")
    private Long requesterId;

    private Long assigneeId;

    private LocalDateTime dueAt;
}
