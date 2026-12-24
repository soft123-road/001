package com.museum.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.museum.common.Result;
import com.museum.entity.User;
import com.museum.mapper.CollectionMapper;
import com.museum.mapper.ExhibitionMapper;
import com.museum.mapper.ExhibitionReservationMapper;
import com.museum.mapper.UserMapper;
import com.museum.service.DashboardService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class DashboardServiceImpl implements DashboardService {

    private final CollectionMapper collectionMapper;
    private final ExhibitionMapper exhibitionMapper;
    private final ExhibitionReservationMapper exhibitionReservationMapper;
    private final UserMapper userMapper;

    @Override
    public Result<Map<String, Object>> getDashboardStats() {
        try {
            Map<String, Object> stats = new HashMap<>();

            // 馆藏文物总数
            Long totalCollections = collectionMapper.selectCount(null);
            stats.put("totalCollections", totalCollections);

            // 展览活动总数
            Long totalExhibitions = exhibitionMapper.selectCount(null);
            stats.put("totalExhibitions", totalExhibitions);

            // 注册用户总数
            Long totalUsers = userMapper.selectCount(null);
            stats.put("totalUsers", totalUsers);

            // 今日预约数
            String today = LocalDate.now().toString();
            QueryWrapper<com.museum.entity.ExhibitionReservation> todayWrapper = new QueryWrapper<>();
            todayWrapper.ge("created_at", today + " 00:00:00")
                       .le("created_at", today + " 23:59:59");
            Long todayReservations = exhibitionReservationMapper.selectCount(todayWrapper);
            stats.put("todayReservations", todayReservations);

            // 总预约数
            Long totalReservations = exhibitionReservationMapper.selectCount(null);
            stats.put("totalReservations", totalReservations);

            // 活跃展览数（正在进行的展览）
            QueryWrapper<com.museum.entity.Exhibition> activeWrapper = new QueryWrapper<>();
            String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            activeWrapper.le("start_date", now)
                        .ge("end_date", now);
            Long activeExhibitions = exhibitionMapper.selectCount(activeWrapper);
            stats.put("activeExhibitions", activeExhibitions);

            return Result.success("获取统计信息成功", stats);

        } catch (Exception e) {
            log.error("获取统计信息失败", e);
            return Result.error("获取统计信息失败");
        }
    }

    @Override
    public Result getRecentReservations(Integer limit) {
        try {
            List<Map<String, Object>> recentReservations = exhibitionReservationMapper.getRecentReservationsWithDetails(limit);
            return Result.success("获取最新预约列表成功", recentReservations);
        } catch (Exception e) {
            log.error("获取最新预约列表失败", e);
            return Result.error("获取最新预约列表失败");
        }
    }

    @Override
    public Result<Map<String, Object>> getSystemStatus() {
        try {
            Map<String, Object> status = new HashMap<>();
            
            // 数据库连接状态（通过执行简单查询来检测）
            try {
                userMapper.selectCount(null);
                status.put("database", "normal");
            } catch (Exception e) {
                status.put("database", "error");
            }
            
            // 服务状态
            status.put("service", "running");
            
            // 系统负载（简化版本）
            status.put("systemLoad", "normal");
            
            // 存储空间（简化版本）
            status.put("storage", "sufficient");
            
            // 上次备份时间（模拟）
            status.put("lastBackup", "2小时前");
            
            // 系统版本
            status.put("version", "v1.0.0");
            
            return Result.success("获取系统状态成功", status);
            
        } catch (Exception e) {
            log.error("获取系统状态失败", e);
            return Result.error("获取系统状态失败");
        }
    }
} 