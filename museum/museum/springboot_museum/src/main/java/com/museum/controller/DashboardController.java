package com.museum.controller;

import com.museum.common.Result;
import com.museum.service.DashboardService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
@RequiredArgsConstructor
@Slf4j
public class DashboardController {

    private final DashboardService dashboardService;

    /**
     * 获取数据看板统计信息
     */
    @GetMapping("/stats")
    public Result<Map<String, Object>> getDashboardStats() {
        log.info("获取数据看板统计信息");
        
        try {
            return dashboardService.getDashboardStats();
        } catch (Exception e) {
            log.error("获取数据看板统计信息失败", e);
            return Result.error("获取统计信息失败");
        }
    }

    /**
     * 获取最新预约列表
     */
    @GetMapping("/recent-reservations")
    public Result getRecentReservations(@RequestParam(defaultValue = "5") Integer limit) {
        log.info("获取最新预约列表，限制条数: {}", limit);
        
        try {
            return dashboardService.getRecentReservations(limit);
        } catch (Exception e) {
            log.error("获取最新预约列表失败", e);
            return Result.error("获取最新预约列表失败");
        }
    }

    /**
     * 获取系统状态信息
     */
    @GetMapping("/system-status")
    public Result<Map<String, Object>> getSystemStatus() {
        log.info("获取系统状态信息");
        
        try {
            return dashboardService.getSystemStatus();
        } catch (Exception e) {
            log.error("获取系统状态信息失败", e);
            return Result.error("获取系统状态信息失败");
        }
    }
} 