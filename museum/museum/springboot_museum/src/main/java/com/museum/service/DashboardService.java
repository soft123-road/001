package com.museum.service;

import com.museum.common.Result;

import java.util.Map;

public interface DashboardService {
    
    /**
     * 获取数据看板统计信息
     */
    Result<Map<String, Object>> getDashboardStats();
    
    /**
     * 获取最新预约列表
     */
    Result getRecentReservations(Integer limit);
    
    /**
     * 获取系统状态信息
     */
    Result<Map<String, Object>> getSystemStatus();
} 