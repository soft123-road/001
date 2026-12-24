package com.museum.controller;

import com.museum.common.Result;
import com.museum.dto.ReservationRequest;
import com.museum.service.ReservationService;
import com.museum.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;

@Slf4j
@RestController
@RequestMapping("/api/reservations")
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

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
     * 创建展览预约
     */
    @PostMapping
    public Result createReservation(@Validated @RequestBody ReservationRequest request, HttpServletRequest httpRequest) {
        try {
            Long userId = getCurrentUserId(httpRequest);
            return reservationService.createReservation(userId, request);
        } catch (Exception e) {
            log.error("创建预约失败", e);
            return Result.error("预约失败");
        }
    }

    /**
     * 获取用户预约记录
     */
    @GetMapping
    public Result getUserReservations(HttpServletRequest request) {
        try {
            Long userId = getCurrentUserId(request);
            return reservationService.getUserReservations(userId);
        } catch (Exception e) {
            log.error("获取预约记录失败", e);
            return Result.error("获取预约记录失败");
        }
    }

    /**
     * 取消预约
     */
    @DeleteMapping("/{id}")
    public Result cancelReservation(@PathVariable Long id, HttpServletRequest request) {
        try {
            Long userId = getCurrentUserId(request);
            return reservationService.cancelReservation(userId, id);
        } catch (Exception e) {
            log.error("取消预约失败", e);
            return Result.error("取消预约失败");
        }
    }

    /**
     * 检查预约状态
     */
    @GetMapping("/check")
    public Result checkReservation(@RequestParam Long exhibitionId, 
                                 @RequestParam String date, 
                                 HttpServletRequest request) {
        try {
            Long userId = getCurrentUserId(request);
            return reservationService.checkReservation(userId, exhibitionId, date);
        } catch (Exception e) {
            log.error("检查预约状态失败", e);
            return Result.error("检查预约状态失败");
        }
    }

    // ================== 管理员端API ==================

    /**
     * 获取所有预约记录（管理员端）
     */
    @GetMapping("/admin")
    public Result getAllReservations(@RequestParam(defaultValue = "1") Integer page,
                                   @RequestParam(defaultValue = "10") Integer size,
                                   @RequestParam(required = false) String status,
                                   @RequestParam(required = false) String startDate,
                                   @RequestParam(required = false) String endDate) {
        return reservationService.getAllReservations(page, size, status, startDate, endDate);
    }

    /**
     * 获取预约详情（管理员端）
     */
    @GetMapping("/admin/{id}")
    public Result getReservationById(@PathVariable Long id) {
        return reservationService.getReservationById(id);
    }

    /**
     * 更新预约状态（管理员端）
     */
    @PutMapping("/admin/{id}/status")
    public Result updateReservationStatus(@PathVariable Long id, @RequestParam String status) {
        return reservationService.updateReservationStatus(id, status);
    }

    /**
     * 删除预约记录（管理员端）
     */
    @DeleteMapping("/admin/{id}")
    public Result deleteReservation(@PathVariable Long id) {
        return reservationService.deleteReservation(id);
    }

    /**
     * 获取预约统计信息（管理员端）
     */
    @GetMapping("/admin/stats")
    public Result getReservationStats() {
        return reservationService.getReservationStats();
    }
} 