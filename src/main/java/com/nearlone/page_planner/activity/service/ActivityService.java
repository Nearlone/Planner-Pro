package com.nearlone.page_planner.activity.service;

import com.nearlone.page_planner.activity.pojo.dto.FocusLogDTO;
import com.nearlone.page_planner.activity.pojo.vo.ActivityHeatmapVO;

import java.time.LocalDate;

public interface ActivityService {
    ActivityHeatmapVO getTaskHeatmap(Long userId, Integer year);
    ActivityHeatmapVO getFocusHeatmap(Long userId, Integer year);
    void logFocus(Long userId, FocusLogDTO dto);
    void recordTaskCompletion(Long userId, LocalDate date);
}
