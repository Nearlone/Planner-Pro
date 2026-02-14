package com.nearlone.page_planner.task.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.nearlone.page_planner.task.pojo.entity.DailyTask;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DailyTaskMapper extends BaseMapper<DailyTask> {
}
