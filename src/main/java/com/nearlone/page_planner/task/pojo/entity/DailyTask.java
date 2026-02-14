package com.nearlone.page_planner.task.pojo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("daily_tasks") // 严格绑定表名
public class DailyTask {

    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("user_id")
    private Long userId;

    @TableField("plan_id")
    private Long planId; // 注意这里是 Long 类型，允许为 null

    // 重点 1：改成 content
    @TableField("content")
    private String content;

    @TableField("priority")
    private String priority;

    @TableField("is_completed")
    private Integer isCompleted;

    // 重点 2：改成 recordDate (映射到数据库的 record_date)
    @TableField("record_date")
    private LocalDate recordDate;

    @TableField("created_at")
    private LocalDateTime createdAt;

    @TableField("updated_at")
    private LocalDateTime updatedAt;
}