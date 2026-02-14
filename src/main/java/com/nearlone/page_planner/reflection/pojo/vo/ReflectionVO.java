package com.nearlone.page_planner.reflection.pojo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Schema(description = "复盘信息返回")
public class ReflectionVO {
    @Schema(description = "复盘ID")
    private Long id;

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "复盘日期")
    private LocalDate recordDate;

    @Schema(description = "复盘内容")
    private String reflectionText;

    @Schema(description = "创建时间")
    private LocalDateTime createdAt;

    @Schema(description = "更新时间")
    private LocalDateTime updatedAt;
}
