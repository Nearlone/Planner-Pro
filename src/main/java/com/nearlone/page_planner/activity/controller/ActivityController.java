package com.nearlone.page_planner.activity.controller;

import com.nearlone.page_planner.activity.pojo.dto.FocusLogDTO;
import com.nearlone.page_planner.activity.pojo.vo.ActivityHeatmapVO;
import com.nearlone.page_planner.activity.service.ActivityService;
import com.nearlone.page_planner.common.result.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/activity")
@RequiredArgsConstructor
@Tag(name = "活动热力图管理")
public class ActivityController {

    private final ActivityService activityService;

    @GetMapping("/heatmap")
    @Operation(summary = "获取任务打卡热力图")
    public Result<ActivityHeatmapVO> getTaskHeatmap(
            @RequestAttribute("userId") Long userId,
            @RequestParam(required = false, defaultValue = "2026") Integer year) {
        return Result.success(activityService.getTaskHeatmap(userId, year));
    }

    @GetMapping("/focus-heatmap")
    @Operation(summary = "获取专注时长热力图")
    public Result<ActivityHeatmapVO> getFocusHeatmap(
            @RequestAttribute("userId") Long userId,
            @RequestParam(required = false, defaultValue = "2026") Integer year) {
        return Result.success(activityService.getFocusHeatmap(userId, year));
    }

    @PostMapping("/focus")
    @Operation(summary = "记录番茄钟专注时长")
    public Result<Void> logFocus(
            @RequestAttribute("userId") Long userId,
            @Validated @RequestBody FocusLogDTO dto) {
        activityService.logFocus(userId, dto);
        return Result.success();
    }
}
