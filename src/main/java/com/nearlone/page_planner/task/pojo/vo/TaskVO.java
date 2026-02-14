package com.nearlone.page_planner.task.pojo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Schema(description = "任务信息返回")
public class TaskVO {
    @Schema(description = "任务ID")
    private Long id;

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "关联的长期计划ID")
    private Long planId;

    @Schema(description = "任务日期")
    private LocalDate recordDate;

    @Schema(description = "任务优先级")
    private String priority;

    @Schema(description = "任务标题")
    private String content;

    @Schema(description = "是否完成")
    private Integer isCompleted;

    @Schema(description = "创建时间")
    private LocalDateTime createdAt;

    @Schema(description = "更新时间")
    private LocalDateTime updatedAt;
}
