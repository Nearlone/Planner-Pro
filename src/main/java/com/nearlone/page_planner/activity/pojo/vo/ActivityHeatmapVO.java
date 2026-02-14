package com.nearlone.page_planner.activity.pojo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Map;

@Data
@Schema(description = "热力图数据返回")
public class ActivityHeatmapVO {
    @Schema(description = "日期-数值映射（格式：YYYY-MM-DD）")
    private Map<String, Integer> heatmapData;
}
