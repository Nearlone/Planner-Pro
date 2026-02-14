package com.nearlone.page_planner.activity.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
@Schema(description = "记录番茄钟请求")
public class FocusLogDTO {
    @NotNull(message = "记录日期不能为空")
    @Schema(description = "记录日期")
    private LocalDate recordDate;

    @NotNull(message = "专注时长不能为空")
    @Min(value = 1, message = "专注时长必须大于0")
    @Schema(description = "专注时长（分钟）")
    private Integer durationMinutes;
}
