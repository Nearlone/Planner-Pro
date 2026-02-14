package com.nearlone.page_planner.plan.pojo.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
@Schema(description = "更新计划基础信息请求")
public class PlanUpdateDTO {
    @NotBlank(message = "标题不能为空")
    @Size(max = 100, message = "标题长度不能超过100")
    @Schema(description = "计划标题")
    private String title;

    @Schema(description = "计划描述")
    private String description;

    // ✅ 新增：截止日期 (对应数据库 DATE 类型)
    @Schema(description = "截止日期")
    @TableField("due_date")
    private LocalDate dueDate;

    @Schema(description = "计划分类")
    private String category;
}
