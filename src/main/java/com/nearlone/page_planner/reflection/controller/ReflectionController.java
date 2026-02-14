package com.nearlone.page_planner.reflection.controller;

import com.nearlone.page_planner.common.result.Result;
import com.nearlone.page_planner.reflection.pojo.dto.ReflectionSaveDTO;
import com.nearlone.page_planner.reflection.pojo.vo.ReflectionVO;
import com.nearlone.page_planner.reflection.service.ReflectionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/reflection")
@RequiredArgsConstructor
@Tag(name = "每日复盘管理")
public class ReflectionController {

    private final ReflectionService reflectionService;

    @GetMapping("/{date}")
    @Operation(summary = "获取某日复盘数据")
    public Result<ReflectionVO> getReflectionByDate(
            @RequestAttribute("userId") Long userId,
            @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date) {
        return Result.success(reflectionService.getReflectionByDate(userId, date));
    }

    @PostMapping
    @Operation(summary = "保存/更新复盘")
    public Result<ReflectionVO> saveReflection(
            @RequestAttribute("userId") Long userId,
            @Validated @RequestBody ReflectionSaveDTO dto) {
        return Result.success(reflectionService.saveReflection(userId, dto));
    }
}
