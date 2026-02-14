package com.nearlone.page_planner.task.service;

import com.nearlone.page_planner.task.pojo.dto.TaskAddDTO;
import com.nearlone.page_planner.task.pojo.vo.TaskVO;

import java.time.LocalDate;
import java.util.List;

public interface TaskService {
    List<TaskVO> getTasksByDate(Long userId, LocalDate date);
    TaskVO addTask(Long userId, TaskAddDTO dto);
    void toggleTask(Long userId, Long taskId);
    void deleteTask(Long userId, Long taskId);
}
