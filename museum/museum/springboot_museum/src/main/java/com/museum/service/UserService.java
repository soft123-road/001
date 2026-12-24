package com.museum.service;

import com.museum.dto.LoginRequest;
import com.museum.dto.RegisterRequest;
import com.museum.dto.UpdateUserRequest;
import com.museum.dto.ChangePasswordRequest;
import com.museum.dto.ResetPasswordRequest;
import com.museum.entity.User;
import com.museum.common.Result;

public interface UserService {
    
    /**
     * 用户登录
     */
    Result<User> login(LoginRequest request);
    
    /**
     * 用户注册
     */
    Result<User> register(RegisterRequest request);
    
    /**
     * 根据用户名查找用户
     */
    User findByUsername(String username);
    
    /**
     * 更新用户信息
     */
    Result<User> updateProfile(Long userId, UpdateUserRequest request);
    
    /**
     * 修改密码
     */
    Result<String> changePassword(Long userId, ChangePasswordRequest request);
    
    /**
     * 注销账号
     */
    Result<String> deleteAccount(Long userId);
    
    /**
     * 重置密码
     */
    Result<String> resetPassword(ResetPasswordRequest request);
    
} 