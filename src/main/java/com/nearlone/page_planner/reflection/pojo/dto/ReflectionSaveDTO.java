package com.nearlone.page_planner.reflection.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
@Schema(description = "保存/更新复盘请求")
public class ReflectionSaveDTO {
    @NotNull(message = "复盘日期不能为空")
    @Schema(description = "复盘日期")
    private LocalDate recordDate;

    @NotBlank(message = "复盘内容不能为空")
    @Schema(description = "复盘内容")
    private String reflectionText;
}
