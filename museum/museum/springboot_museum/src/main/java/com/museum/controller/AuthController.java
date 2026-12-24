package com.museum.controller;

import com.museum.common.Result;
import com.museum.dto.LoginRequest;
import com.museum.dto.RegisterRequest;
import com.museum.dto.UpdateUserRequest;
import com.museum.dto.ChangePasswordRequest;
import com.museum.dto.ResetPasswordRequest;
import com.museum.entity.User;
import com.museum.service.UserService;
import com.museum.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthController {
    
    private final UserService userService;
    
    /**
     * 用户登录
     */
    @PostMapping("/login")
    public Result<Map<String, Object>> login(@Validated @RequestBody LoginRequest request) {
        log.info("用户登录请求: {}", request.getUsername());
        
        Result<User> result = userService.login(request);
        
        if (result.getSuccess()) {
            // 生成token
            User user = result.getData();
            String token = JwtUtil.createToken(user.getId().toString(), user.getUsername());
            
            // 构造返回数据
            Map<String, Object> data = new HashMap<>();
            data.put("user", user);
            data.put("token", token);
            
            return Result.success("登录成功", data);
        } else {
            return Result.error(result.getMessage());
        }
    }
    
    /**
     * 用户注册
     */
    @PostMapping("/register")
    public Result<Map<String, Object>> register(@Validated @RequestBody RegisterRequest request) {
        log.info("用户注册请求: {}", request.getUsername());
        
        Result<User> result = userService.register(request);
        
        if (result.getSuccess()) {
            // 注册成功后自动登录
            User user = result.getData();
            String token = JwtUtil.createToken(user.getId().toString(), user.getUsername());
            
            // 构造返回数据
            Map<String, Object> data = new HashMap<>();
            data.put("user", user);
            data.put("token", token);
            
            return Result.success("注册成功", data);
        } else {
            return Result.error(result.getMessage());
        }
    }
    
    /**
     * 用户登出（前端清除token即可）
     */
    @PostMapping("/logout")
    public Result<String> logout() {
        return Result.success("登出成功", null);
    }
    
    /**
     * 获取当前用户ID
     */
    private Long getCurrentUserId(HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);
            String userIdStr = JwtUtil.getUserIdFromToken(token);
            return Long.parseLong(userIdStr);
        }
        throw new RuntimeException("未找到有效的用户token");
    }
    
    /**
     * 更新用户信息
     */
    @PutMapping("/profile")
    public Result<User> updateProfile(@Validated @RequestBody UpdateUserRequest request, HttpServletRequest httpRequest) {
        log.info("用户信息更新请求");
        
        try {
            Long userId = getCurrentUserId(httpRequest);
            Result<User> result = userService.updateProfile(userId, request);
            
            if (result.getSuccess()) {
                return Result.success("用户信息更新成功", result.getData());
            } else {
                return Result.error(result.getMessage());
            }
        } catch (Exception e) {
            log.error("更新用户信息失败", e);
            return Result.error("更新失败");
        }
    }
    
    /**
     * 修改密码
     */
    @PutMapping("/change-password")
    public Result<String> changePassword(@Validated @RequestBody ChangePasswordRequest request, HttpServletRequest httpRequest) {
        log.info("用户修改密码请求");
        
        try {
            Long userId = getCurrentUserId(httpRequest);
            Result<String> result = userService.changePassword(userId, request);
            
            if (result.getSuccess()) {
                return Result.success("密码修改成功", null);
            } else {
                return Result.error(result.getMessage());
            }
        } catch (Exception e) {
            log.error("修改密码失败", e);
            return Result.error("修改密码失败");
        }
    }
    
    /**
     * 注销账号
     */
    @DeleteMapping("/delete-account")
    public Result<String> deleteAccount(HttpServletRequest httpRequest) {
        log.info("用户注销账号请求");
        
        try {
            Long userId = getCurrentUserId(httpRequest);
            Result<String> result = userService.deleteAccount(userId);
            
            if (result.getSuccess()) {
                return Result.success("账号已注销", null);
            } else {
                return Result.error(result.getMessage());
            }
        } catch (Exception e) {
            log.error("注销账号失败", e);
            return Result.error("注销账号失败");
        }
    }
    
    /**
     * 重置密码
     */
    @PostMapping("/reset-password")
    public Result<String> resetPassword(@Validated @RequestBody ResetPasswordRequest request) {
        log.info("用户重置密码请求: {}", request.getUsername());
        
        try {
            Result<String> result = userService.resetPassword(request);
            
            if (result.getSuccess()) {
                return Result.success("密码已重置为：123456", null);
            } else {
                return Result.error(result.getMessage());
            }
        } catch (Exception e) {
            log.error("重置密码失败", e);
            return Result.error("重置密码失败");
        }
    }
    @PostMapping("/refresh-token")
    public String refreshToken(@RequestHeader("Authorization") String token) {
        try {
            // 验证旧令牌（此时令牌可能已过期，但通过设置可允许“过期但未失效太久”的令牌刷新）
            // 注意：需调整JWT验证逻辑，允许一定时间的“过期但可刷新”状态
            String userId = JwtUtil.getUserIdFromToken(token);
            String username = JwtUtil.getUsernameFromToken(token);
            // 生成新令牌
            return JwtUtil.createToken(userId, username);
        } catch (RuntimeException e) {
            return "刷新失败，请重新登录";
        }
    }
    
} 