package com.nearlone.page_planner.plan.controller;

import com.nearlone.page_planner.common.result.Result;
import com.nearlone.page_planner.plan.pojo.dto.PlanAddDTO;
import com.nearlone.page_planner.plan.pojo.dto.PlanUpdateDTO;
import com.nearlone.page_planner.plan.pojo.vo.PlanVO;
import com.nearlone.page_planner.plan.service.PlanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/plan")
@RequiredArgsConstructor
@Tag(name = "长期计划管理")
public class PlanController {

    private final PlanService planService;

    @GetMapping
    @Operation(summary = "获取计划列表")
    public Result<List<PlanVO>> getPlanList(
            @RequestAttribute("userId") Long userId,
            @RequestParam(required = false) String category) {
        return Result.success(planService.getPlanList(userId, category));
    }

    @PostMapping
    @Operation(summary = "创建新计划")
    public Result<PlanVO> createPlan(
            @RequestAttribute("userId") Long userId,
            @Validated @RequestBody PlanAddDTO dto) {
        return Result.success(planService.createPlan(userId, dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新计划基础信息")
    public Result<PlanVO> updatePlan(
            @RequestAttribute("userId") Long userId,
            @PathVariable Long id,
            @Validated @RequestBody PlanUpdateDTO dto) {
        return Result.success(planService.updatePlan(userId, id, dto));
    }

    @PutMapping("/{id}/progress")
    @Operation(summary = "调整计划进度")
    public Result<Void> updateProgress(
            @RequestAttribute("userId") Long userId,
            @PathVariable Long id,
            @RequestParam Integer progress) {
        planService.updateProgress(userId, id, progress);
        return Result.success();
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "修改计划状态")
    public Result<Void> updateStatus(
            @RequestAttribute("userId") Long userId,
            @PathVariable Long id,
            @RequestParam String status) {
        planService.updateStatus(userId, id, status);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除计划")
    public Result<Void> deletePlan(
            @RequestAttribute("userId") Long userId,
            @PathVariable Long id) {
        planService.deletePlan(userId, id);
        return Result.success();
    }
}
