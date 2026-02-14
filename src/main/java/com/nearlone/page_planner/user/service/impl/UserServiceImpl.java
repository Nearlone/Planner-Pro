package com.nearlone.page_planner.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nearlone.page_planner.common.exception.BusinessException;
import com.nearlone.page_planner.common.utils.JwtUtils;
import com.nearlone.page_planner.user.mapper.UserMapper;
import com.nearlone.page_planner.user.pojo.dto.UserLoginDTO;
import com.nearlone.page_planner.user.pojo.dto.UserRegisterDTO;
import com.nearlone.page_planner.user.pojo.entity.User;
import com.nearlone.page_planner.user.pojo.vo.UserVO;
import com.nearlone.page_planner.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    private final JwtUtils jwtUtils;
    @Override
    public UserVO register(UserRegisterDTO dto) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, dto.getUsername());
        if (baseMapper.selectCount(wrapper) > 0) {
            throw new BusinessException("用户名已存在");
        }

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword());
        user.setNickname(dto.getNickname());
        user.setEmail(dto.getEmail());
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        baseMapper.insert(user);

        return convertToVO(user);
    }

    @Override
    public UserVO login(UserLoginDTO dto) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, dto.getUsername())
               .eq(User::getPassword, dto.getPassword());
        User user = baseMapper.selectOne(wrapper);

        if (user == null) {
            throw new BusinessException("用户名或密码错误");
        }

        return convertToVO(user);
    }

    @Override
    public UserVO getUserInfo(Long userId) {
        User user = baseMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        return convertToVO(user);
    }

    private UserVO convertToVO(User user) {
        UserVO vo = new UserVO();
        vo.setId(user.getId());
        vo.setUsername(user.getUsername());
        vo.setEmail(user.getEmail());
        vo.setCreatedAt(user.getCreatedAt());
        vo.setToken(jwtUtils.generateToken(user.getId()));
        return vo;
    }
}
