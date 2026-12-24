package com.museum.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.museum.common.Result;
import com.museum.entity.User;
import com.museum.service.UserManagementService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UserManagementController {
    
    private final UserManagementService userManagementService;
    
    /**
     * 获取用户列表（分页）
     */
    @GetMapping
    public Result<Map<String, Object>> getUserList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {
        
        log.info("获取用户列表 - 页码: {}, 大小: {}, 搜索: {}, 状态: {}", page, size, search, status);
        
        try {
            Result<IPage<User>> result = userManagementService.getUserList(
                page, size, search, status, startDate, endDate);
            
            if (result.getSuccess()) {
                IPage<User> userPage = result.getData();
                Map<String, Object> data = new HashMap<>();
                data.put("records", userPage.getRecords());
                data.put("total", userPage.getTotal());
                data.put("current", userPage.getCurrent());
                data.put("size", userPage.getSize());
                
                return Result.success("获取用户列表成功", data);
            } else {
                return Result.error(result.getMessage());
            }
        } catch (Exception e) {
            log.error("获取用户列表失败", e);
            return Result.error("获取用户列表失败");
        }
    }
    
    /**
     * 获取用户统计信息
     */
    @GetMapping("/stats")
    public Result<Map<String, Object>> getUserStats() {
        log.info("获取用户统计信息");
        
        try {
            Result<Map<String, Object>> result = userManagementService.getUserStats();
            
            if (result.getSuccess()) {
                return Result.success("获取统计信息成功", result.getData());
            } else {
                return Result.error(result.getMessage());
            }
        } catch (Exception e) {
            log.error("获取用户统计信息失败", e);
            return Result.error("获取统计信息失败");
        }
    }
    
    /**
     * 获取用户详情
     */
    @GetMapping("/{id}")
    public Result<User> getUserDetail(@PathVariable Long id) {
        log.info("获取用户详情 - ID: {}", id);
        
        try {
            Result<User> result = userManagementService.getUserDetail(id);
            
            if (result.getSuccess()) {
                return Result.success("获取用户详情成功", result.getData());
            } else {
                return Result.error(result.getMessage());
            }
        } catch (Exception e) {
            log.error("获取用户详情失败", e);
            return Result.error("获取用户详情失败");
        }
    }
    
    /**
     * 切换用户状态（启用/禁用）
     */
    @PutMapping("/{id}/toggle-status")
    public Result<String> toggleUserStatus(@PathVariable Long id) {
        log.info("切换用户状态 - ID: {}", id);
        
        try {
            Result<String> result = userManagementService.toggleUserStatus(id);
            
            if (result.getSuccess()) {
                return Result.success(result.getMessage(), null);
            } else {
                return Result.error(result.getMessage());
            }
        } catch (Exception e) {
            log.error("切换用户状态失败", e);
            return Result.error("操作失败");
        }
    }
    
    /**
     * 管理员重置用户密码
     */
    @PutMapping("/{id}/reset-password")
    public Result<String> resetUserPassword(@PathVariable Long id) {
        log.info("管理员重置用户密码 - ID: {}", id);
        
        try {
            Result<String> result = userManagementService.adminResetPassword(id);
            
            if (result.getSuccess()) {
                return Result.success("密码重置成功，新密码为：123456", null);
            } else {
                return Result.error(result.getMessage());
            }
        } catch (Exception e) {
            log.error("重置用户密码失败", e);
            return Result.error("重置密码失败");
        }
    }
    
    /**
     * 删除用户
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteUser(@PathVariable Long id) {
        log.info("删除用户 - ID: {}", id);
        
        try {
            Result<String> result = userManagementService.deleteUser(id);
            
            if (result.getSuccess()) {
                return Result.success("用户删除成功", null);
            } else {
                return Result.error(result.getMessage());
            }
        } catch (Exception e) {
            log.error("删除用户失败", e);
            return Result.error("删除用户失败");
        }
    }
} 