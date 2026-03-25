package com.nes.OpsFlow.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class TaskStatusUpdateRequest {

    @NotBlank(message = "변경할 상태는 필수입니다.")
    private String status;

    @NotNull(message = "변경자는 필수입니다.")
    private Long actorId;

    private String actionNote;
}
