package com.nearlone.page_planner.common.interceptor;

import com.nearlone.page_planner.common.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;

@Component
@RequiredArgsConstructor // 使用 Lombok 自动构造注入 JwtUtils
public class JwtInterceptor implements HandlerInterceptor {

    private final JwtUtils jwtUtils;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws IOException {

        // 1. 放行 OPTIONS 跨域预检请求
        if (HttpMethod.OPTIONS.matches(request.getMethod())) {
            return true;
        }

        // 2. 获取 Authorization 请求头
        String token = request.getHeader("Authorization");
        if (token != null && token.startsWith("Bearer ")) {
            // 剥离 "Bearer " 前缀，拿到真实的 token 字符串
            token = token.substring(7);

            // 3. 召唤工具类进行真正的硬核 JWT 解析！
            Long userId = jwtUtils.getUserIdFromToken(token);
            if (userId != null) {
                // 解析成功，将真实的用户 ID 塞入请求上下文
                request.setAttribute("userId", userId);
                return true;
            }
        }

        // 4. 解析失败或无 Token，无情打回
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write("{\"code\":401, \"message\":\"未授权或 Token 已失效，请重新登录\", \"data\":null}");

        return false;
    }
}