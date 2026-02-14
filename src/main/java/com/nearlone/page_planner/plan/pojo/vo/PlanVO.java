package com.nearlone.page_planner.plan.pojo.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Schema(description = "计划信息返回")
public class PlanVO {
    @Schema(description = "计划ID")
    private Long id;

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "计划标题")
    private String title;

    @Schema(description = "计划描述")
    private String description;

    @Schema(description = "计划分类")
    private String category;

    @Schema(description = "进度百分比")
    private Integer progress;

    @Schema(description = "状态")
    private String status;

    @Schema(description = "截止日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dueDate;

    @Schema(description = "完成日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate completedAt;

    @Schema(description = "创建时间")
    private LocalDateTime createdAt;

    @Schema(description = "更新时间")
    private LocalDateTime updatedAt;
}
