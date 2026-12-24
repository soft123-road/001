package com.museum.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.museum.common.Result;
import com.museum.dto.ReservationRequest;
import com.museum.entity.Exhibition;
import com.museum.entity.ExhibitionReservation;
import com.museum.mapper.ExhibitionMapper;
import com.museum.mapper.ExhibitionReservationMapper;
import com.museum.service.ReservationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements ReservationService {

    private final ExhibitionReservationMapper reservationMapper;
    private final ExhibitionMapper exhibitionMapper;

    @Override
    @Transactional
    public Result<ExhibitionReservation> createReservation(Long userId, ReservationRequest request) {
        try {
            // 检查展览是否存在
            Exhibition exhibition = exhibitionMapper.selectById(request.getExhibitionId());
            if (exhibition == null) {
                return Result.error("展览不存在");
            }

            // 检查是否已预约同一展览的同一日期
            Integer existingCount = reservationMapper.checkUserReservation(
                userId, request.getExhibitionId(), request.getReservationDate().toString()
            );
            if (existingCount > 0) {
                return Result.error("您已预约该展览的该日期");
            }

            // 创建预约记录
            ExhibitionReservation reservation = new ExhibitionReservation();
            reservation.setUserId(userId);
            reservation.setExhibitionId(request.getExhibitionId());
            reservation.setReservationDate(request.getReservationDate());
            reservation.setVisitors(request.getVisitors());
            reservation.setStatus("confirmed");
            reservation.setCreatedAt(LocalDateTime.now());
            reservation.setUpdatedAt(LocalDateTime.now());

            reservationMapper.insert(reservation);
            return Result.success("预约成功", reservation);
        } catch (Exception e) {
            log.error("创建预约失败", e);
            return Result.error("预约失败");
        }
    }

    @Override
    public Result<List<ExhibitionReservation>> getUserReservations(Long userId) {
        try {
            List<ExhibitionReservation> reservations = reservationMapper.selectUserReservations(userId);
            
            // 为前端兼容性，将reservationDate映射到date字段
            for (ExhibitionReservation reservation : reservations) {
                reservation.setDate(reservation.getReservationDate());
            }
            
            return Result.success("获取预约记录成功", reservations);
        } catch (Exception e) {
            log.error("获取用户预约记录失败", e);
            return Result.error("获取预约记录失败");
        }
    }

    @Override
    @Transactional
    public Result<String> cancelReservation(Long userId, Long reservationId) {
        try {
            // 检查预约是否存在且属于该用户
            QueryWrapper<ExhibitionReservation> wrapper = new QueryWrapper<>();
            wrapper.eq("id", reservationId).eq("user_id", userId);
            ExhibitionReservation reservation = reservationMapper.selectOne(wrapper);

            if (reservation == null) {
                return Result.error("预约记录不存在");
            }

            if ("cancelled".equals(reservation.getStatus())) {
                return Result.error("预约已取消");
            }

            // 更新预约状态为已取消
            reservation.setStatus("cancelled");
            reservation.setUpdatedAt(LocalDateTime.now());
            reservationMapper.updateById(reservation);

            return Result.success("预约已取消", "cancelled");
        } catch (Exception e) {
            log.error("取消预约失败", e);
            return Result.error("取消预约失败");
        }
    }

    @Override
    public Result<Boolean> checkReservation(Long userId, Long exhibitionId, String date) {
        try {
            Integer count = reservationMapper.checkUserReservation(userId, exhibitionId, date);
            return Result.success("检查预约状态成功", count > 0);
        } catch (Exception e) {
            log.error("检查预约状态失败", e);
            return Result.error("检查预约状态失败");
        }
    }

    // ================== 管理员端方法实现 ==================

    @Override
    public Result<IPage<ExhibitionReservation>> getAllReservations(Integer page, Integer size, String status, String startDate, String endDate) {
        try {
            Page<ExhibitionReservation> pageParam = new Page<>(page, size);
            IPage<ExhibitionReservation> result = reservationMapper.selectAllReservations(pageParam, status, startDate, endDate);
            
            // 为前端兼容性，将reservationDate映射到date字段
            for (ExhibitionReservation reservation : result.getRecords()) {
                reservation.setDate(reservation.getReservationDate());
            }
            
            return Result.success("获取预约列表成功", result);
        } catch (Exception e) {
            log.error("获取预约列表失败", e);
            return Result.error("获取预约列表失败");
        }
    }

    @Override
    public Result<ExhibitionReservation> getReservationById(Long id) {
        try {
            ExhibitionReservation reservation = reservationMapper.selectReservationById(id);
            if (reservation == null) {
                return Result.error("预约记录不存在");
            }
            
            // 为前端兼容性，将reservationDate映射到date字段
            reservation.setDate(reservation.getReservationDate());
            
            return Result.success("获取预约详情成功", reservation);
        } catch (Exception e) {
            log.error("获取预约详情失败", e);
            return Result.error("获取预约详情失败");
        }
    }

    @Override
    @Transactional
    public Result<ExhibitionReservation> updateReservationStatus(Long id, String status) {
        try {
            ExhibitionReservation reservation = reservationMapper.selectById(id);
            if (reservation == null) {
                return Result.error("预约记录不存在");
            }
            
            reservation.setStatus(status);
            reservation.setUpdatedAt(LocalDateTime.now());
            reservationMapper.updateById(reservation);
            
            return Result.success("更新预约状态成功", reservation);
        } catch (Exception e) {
            log.error("更新预约状态失败", e);
            return Result.error("更新预约状态失败");
        }
    }

    @Override
    @Transactional
    public Result<Void> deleteReservation(Long id) {
        try {
            ExhibitionReservation reservation = reservationMapper.selectById(id);
            if (reservation == null) {
                return Result.error("预约记录不存在");
            }
            
            reservationMapper.deleteById(id);
            return Result.success("删除预约记录成功", null);
        } catch (Exception e) {
            log.error("删除预约记录失败", e);
            return Result.error("删除预约记录失败");
        }
    }

    @Override
    public Result<Object> getReservationStats() {
        try {
            Map<String, Object> stats = reservationMapper.getReservationStats();
            return Result.success("获取预约统计成功", stats);
        } catch (Exception e) {
            log.error("获取预约统计失败", e);
            return Result.error("获取预约统计失败");
        }
    }
} 