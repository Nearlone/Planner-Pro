package com.nearlone.page_planner.user.service;

import com.nearlone.page_planner.user.pojo.dto.UserLoginDTO;
import com.nearlone.page_planner.user.pojo.dto.UserRegisterDTO;
import com.nearlone.page_planner.user.pojo.vo.UserVO;

public interface UserService {
    UserVO register(UserRegisterDTO dto);
    UserVO login(UserLoginDTO dto);
    UserVO getUserInfo(Long userId);
}
