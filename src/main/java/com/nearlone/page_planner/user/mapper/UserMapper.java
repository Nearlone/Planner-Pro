package com.nearlone.page_planner.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.nearlone.page_planner.user.pojo.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
