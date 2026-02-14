package com.nearlone.page_planner.plan.pojo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("long_term_plans")
public class LongTermPlan {

    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("user_id")
    private Long userId;

    @TableField("title")
    private String title;

    @TableField("description")
    private String description;

    @TableField("category")
    private String category;

    @TableField("progress")
    private Integer progress;

    @TableField("status")
    private String status;

    // ✅ 新增：截止日期 (对应数据库 DATE 类型)
    @Schema(description = "截止日期")
    @TableField("due_date")
    private LocalDate dueDate;

    // ✅ 新增：实际完成日期 (对应数据库 DATE 类型)
    @TableField("completed_at")
    private LocalDate completedAt;

    // 创建时间和更新时间通常需要精确到秒，所以用 LocalDateTime
    @TableField("created_at")
    private LocalDateTime createdAt;

    @TableField("updated_at")
    private LocalDateTime updatedAt;
}