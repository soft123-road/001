package com.museum.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.museum.common.Result;
import com.museum.entity.User;

import java.util.Map;

public interface UserManagementService {
    
    /**
     * 获取用户列表（分页、搜索、筛选）
     */
    Result<IPage<User>> getUserList(Integer page, Integer size, String search, 
                                   String status, String startDate, String endDate);
    
    /**
     * 获取用户统计信息
     */
    Result<Map<String, Object>> getUserStats();
    
    /**
     * 获取用户详情
     */
    Result<User> getUserDetail(Long userId);
    
    /**
     * 切换用户状态
     */
    Result<String> toggleUserStatus(Long userId);
    
    /**
     * 管理员重置用户密码
     */
    Result<String> adminResetPassword(Long userId);
    
    /**
     * 删除用户
     */
    Result<String> deleteUser(Long userId);
} 