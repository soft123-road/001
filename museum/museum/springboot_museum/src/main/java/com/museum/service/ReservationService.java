package com.museum.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.museum.common.Result;
import com.museum.dto.ReservationRequest;
import com.museum.entity.ExhibitionReservation;

import java.util.List;

public interface ReservationService {

    /**
     * 创建展览预约
     */
    Result<ExhibitionReservation> createReservation(Long userId, ReservationRequest request);

    /**
     * 获取用户预约记录
     */
    Result<List<ExhibitionReservation>> getUserReservations(Long userId);

    /**
     * 取消预约
     */
    Result<String> cancelReservation(Long userId, Long reservationId);

    /**
     * 检查用户是否已预约某展览的某日期
     */
    Result<Boolean> checkReservation(Long userId, Long exhibitionId, String date);

    // ================== 管理员端方法 ==================

    /**
     * 分页获取所有预约记录（管理员端）
     */
    Result<IPage<ExhibitionReservation>> getAllReservations(Integer page, Integer size, String status, String startDate, String endDate);

    /**
     * 根据ID获取预约详情（管理员端）
     */
    Result<ExhibitionReservation> getReservationById(Long id);

    /**
     * 更新预约状态（管理员端）
     */
    Result<ExhibitionReservation> updateReservationStatus(Long id, String status);

    /**
     * 删除预约记录（管理员端）
     */
    Result<Void> deleteReservation(Long id);

    /**
     * 获取预约统计信息（管理员端）
     */
    Result<Object> getReservationStats();
} 