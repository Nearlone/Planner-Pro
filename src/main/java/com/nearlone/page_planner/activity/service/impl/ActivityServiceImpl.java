package com.nearlone.page_planner.activity.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nearlone.page_planner.activity.mapper.FocusRecordMapper;
import com.nearlone.page_planner.activity.pojo.dto.FocusLogDTO;
import com.nearlone.page_planner.activity.pojo.entity.FocusRecord;
import com.nearlone.page_planner.activity.pojo.vo.ActivityHeatmapVO;
import com.nearlone.page_planner.activity.service.ActivityService;
import com.nearlone.page_planner.task.mapper.DailyTaskMapper;
import com.nearlone.page_planner.task.pojo.entity.DailyTask;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ActivityServiceImpl extends ServiceImpl<FocusRecordMapper, FocusRecord> implements ActivityService {

    // 💡 注入任务表的 Mapper，我们直接去任务表里抓取真实数据！
    private final DailyTaskMapper dailyTaskMapper;
    @Override
    public ActivityHeatmapVO getTaskHeatmap(Long userId, Integer year) {

        // 1. 核心查询：去任务表里查出该用户当年【已完成】的所有任务
        LambdaQueryWrapper<DailyTask> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DailyTask::getUserId, userId)
                .eq(DailyTask::getIsCompleted, 1) // 🚨 致命修复：必须严格过滤 is_completed = 1
                .apply("YEAR(record_date) = {0}", year); // 按年份过滤

        List<DailyTask> completedTasks = dailyTaskMapper.selectList(wrapper);

        // 2. 内存分组：按日期把任务数量统计出来
        Map<String, Integer> heatmapMap = new HashMap<>();
        for (DailyTask task : completedTasks) {
            if (task.getRecordDate() != null) {
                String dateStr = task.getRecordDate().toString();
                // 遇到相同的日期，数量 +1
                heatmapMap.put(dateStr, heatmapMap.getOrDefault(dateStr, 0) + 1);
            }
        }

        // 3. 封装并返回给前端
        ActivityHeatmapVO vo = new ActivityHeatmapVO();
        vo.setHeatmapData(heatmapMap);
        return vo;
    }

    @Override
    public ActivityHeatmapVO getFocusHeatmap(Long userId, Integer year) {
        LocalDate startDate = LocalDate.of(year, 1, 1);
        LocalDate endDate = LocalDate.of(year, 12, 31);

        LambdaQueryWrapper<FocusRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FocusRecord::getUserId, userId)
               .gt(FocusRecord::getDurationMinutes, 0)
               .between(FocusRecord::getRecordDate, startDate, endDate);

        List<FocusRecord> records = baseMapper.selectList(wrapper);

        Map<String, Integer> heatmapData = new HashMap<>();
        for (FocusRecord record : records) {
            String dateKey = record.getRecordDate().toString();
            heatmapData.put(dateKey, heatmapData.getOrDefault(dateKey, 0) + record.getDurationMinutes());
        }

        ActivityHeatmapVO vo = new ActivityHeatmapVO();
        vo.setHeatmapData(heatmapData);
        return vo;
    }

    @Override
    public void logFocus(Long userId, FocusLogDTO dto) {
        FocusRecord record = new FocusRecord();
        record.setUserId(userId);
        record.setRecordDate(dto.getRecordDate());
        record.setDurationMinutes(dto.getDurationMinutes());
        record.setCreatedAt(LocalDateTime.now());
        baseMapper.insert(record);
    }

    @Override
    public void recordTaskCompletion(Long userId, LocalDate date) {
        FocusRecord record = new FocusRecord();
        record.setUserId(userId);
        record.setRecordDate(date);
        record.setDurationMinutes(0);
        record.setCreatedAt(LocalDateTime.now());
        baseMapper.insert(record);
    }
}
