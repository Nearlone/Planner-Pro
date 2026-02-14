package com.nearlone.page_planner.task.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
@Schema(description = "新增任务请求")
public class TaskAddDTO {
    @Schema(description = "关联的长期计划ID")
    private Long planId;

    @NotNull(message = "任务日期不能为空")
    @Schema(description = "任务日期")
    private LocalDate recordDate;

    @NotNull(message = "任务优先级不能为空")
    @Schema(description = "任务优先级")
    private String priority;

    @NotBlank(message = "任务标题不能为空")
    @Size(max = 200, message = "任务标题长度不能超过200")
    @Schema(description = "任务标题")
    private String content;
}
