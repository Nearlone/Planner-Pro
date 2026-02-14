package com.nearlone.page_planner.user.controller;

import com.nearlone.page_planner.common.result.Result;
import com.nearlone.page_planner.user.pojo.dto.UserLoginDTO;
import com.nearlone.page_planner.user.pojo.dto.UserRegisterDTO;
import com.nearlone.page_planner.user.pojo.vo.UserVO;
import com.nearlone.page_planner.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@Tag(name = "用户管理")
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    @Operation(summary = "用户注册")
    public Result<UserVO> register(@Validated @RequestBody UserRegisterDTO dto) {
        return Result.success(userService.register(dto));
    }

    @PostMapping("/login")
    @Operation(summary = "用户登录")
    public Result<UserVO> login(@Validated @RequestBody UserLoginDTO dto) {
        return Result.success(userService.login(dto));
    }

    @GetMapping("/info")
    @Operation(summary = "获取用户信息")
    public Result<UserVO> getUserInfo(@RequestAttribute("userId") Long userId) {
        return Result.success(userService.getUserInfo(userId));
    }
}
