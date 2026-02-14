package com.nearlone.page_planner.task.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nearlone.page_planner.activity.service.ActivityService;
import com.nearlone.page_planner.common.exception.BusinessException;
import com.nearlone.page_planner.task.mapper.DailyTaskMapper;
import com.nearlone.page_planner.task.pojo.dto.TaskAddDTO;
import com.nearlone.page_planner.task.pojo.entity.DailyTask;
import com.nearlone.page_planner.task.pojo.vo.TaskVO;
import com.nearlone.page_planner.task.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl extends ServiceImpl<DailyTaskMapper, DailyTask> implements TaskService {

    private final ActivityService activityService;

    @Override
    public List<TaskVO> getTasksByDate(Long userId, LocalDate date) {
        LambdaQueryWrapper<DailyTask> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DailyTask::getUserId, userId)
               .eq(DailyTask::getRecordDate, date)
               .orderByAsc(DailyTask::getCreatedAt);

        return baseMapper.selectList(wrapper).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public TaskVO addTask(Long userId, TaskAddDTO dto) {
        DailyTask task = new DailyTask();
        task.setUserId(userId);
        task.setPlanId(dto.getPlanId());
        task.setRecordDate(dto.getRecordDate());
        task.setContent(dto.getContent());
        task.setIsCompleted(0);
        task.setCreatedAt(LocalDateTime.now());
        task.setUpdatedAt(LocalDateTime.now());

        baseMapper.insert(task);
        return convertToVO(task);
    }

    @Override
    public void toggleTask(Long userId, Long taskId) {
        DailyTask task = getTaskByIdAndUserId(taskId, userId);

        task.setIsCompleted(task.getIsCompleted() == 1 ? 0 : 1);
        task.setUpdatedAt(LocalDateTime.now());
        baseMapper.updateById(task);

        if (task.getIsCompleted() == 1) {
            activityService.recordTaskCompletion(userId, task.getRecordDate());
        }
    }

    @Override
    public void deleteTask(Long userId, Long taskId) {
        DailyTask task = getTaskByIdAndUserId(taskId, userId);
        baseMapper.deleteById(task.getId());
    }

    private DailyTask getTaskByIdAndUserId(Long taskId, Long userId) {
        LambdaQueryWrapper<DailyTask> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DailyTask::getId, taskId)
               .eq(DailyTask::getUserId, userId);
        DailyTask task = baseMapper.selectOne(wrapper);

        if (task == null) {
            throw new BusinessException("任务不存在或无权访问");
        }
        return task;
    }

    private TaskVO convertToVO(DailyTask task) {
        TaskVO vo = new TaskVO();
        vo.setId(task.getId());
        vo.setUserId(task.getUserId());
        vo.setPlanId(task.getPlanId());
        vo.setRecordDate(task.getRecordDate());
        vo.setContent(task.getContent());
        vo.setIsCompleted(task.getIsCompleted());
        vo.setCreatedAt(task.getCreatedAt());
        vo.setUpdatedAt(task.getUpdatedAt());
        return vo;
    }
}
