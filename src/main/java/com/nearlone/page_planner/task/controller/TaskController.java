package com.nearlone.page_planner.task.controller;

import com.nearlone.page_planner.common.result.Result;
import com.nearlone.page_planner.task.pojo.dto.TaskAddDTO;
import com.nearlone.page_planner.task.pojo.vo.TaskVO;
import com.nearlone.page_planner.task.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/task")
@RequiredArgsConstructor
@Tag(name = "每日任务管理")
public class TaskController {

    private final TaskService taskService;

    @GetMapping
    @Operation(summary = "获取某日任务列表")
    public Result<List<TaskVO>> getTasksByDate(
            @RequestAttribute("userId") Long userId,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date) {
        return Result.success(taskService.getTasksByDate(userId, date));
    }

    @PostMapping
    @Operation(summary = "新增每日任务")
    public Result<TaskVO> addTask(
            @RequestAttribute("userId") Long userId,
            @Validated @RequestBody TaskAddDTO dto) {
        return Result.success(taskService.addTask(userId, dto));
    }

    @PutMapping("/{id}/toggle")
    @Operation(summary = "切换任务完成状态")
    public Result<Void> toggleTask(
            @RequestAttribute("userId") Long userId,
            @PathVariable Long id) {
        taskService.toggleTask(userId, id);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除任务")
    public Result<Void> deleteTask(
            @RequestAttribute("userId") Long userId,
            @PathVariable Long id) {
        taskService.deleteTask(userId, id);
        return Result.success();
    }
}
