package com.museum.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.museum.entity.ExhibitionReservation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface ExhibitionReservationMapper extends BaseMapper<ExhibitionReservation> {

    /**
     * 获取用户的预约记录（包含展览信息）
     */
    @Select("SELECT er.*, e.title as exhibitionTitle, e.image as exhibitionImage, " +
            "e.location as exhibitionLocation " +
            "FROM exhibition_reservations er " +
            "INNER JOIN exhibitions e ON er.exhibition_id = e.id " +
            "WHERE er.user_id = #{userId} " +
            "ORDER BY er.created_at DESC")
    List<ExhibitionReservation> selectUserReservations(@Param("userId") Long userId);

    /**
     * 检查用户是否已预约某展览的某日期
     */
    @Select("SELECT COUNT(*) FROM exhibition_reservations " +
            "WHERE user_id = #{userId} AND exhibition_id = #{exhibitionId} " +
            "AND reservation_date = #{reservationDate} AND status = 'confirmed'")
    Integer checkUserReservation(@Param("userId") Long userId, 
                                @Param("exhibitionId") Long exhibitionId,
                                @Param("reservationDate") String reservationDate);

    // ================== 管理员端方法 ==================

    /**
     * 分页获取所有预约记录（包含用户和展览信息）
     */
    IPage<ExhibitionReservation> selectAllReservations(Page<ExhibitionReservation> page,
                                                      @Param("status") String status,
                                                      @Param("startDate") String startDate,
                                                      @Param("endDate") String endDate);

    /**
     * 根据ID获取预约详情（包含用户和展览信息）
     */
    @Select("SELECT er.*, e.title as exhibitionTitle, e.image as exhibitionImage, " +
            "e.location as exhibitionLocation, u.username, u.email " +
            "FROM exhibition_reservations er " +
            "INNER JOIN exhibitions e ON er.exhibition_id = e.id " +
            "LEFT JOIN users u ON er.user_id = u.id " +
            "WHERE er.id = #{id}")
    ExhibitionReservation selectReservationById(@Param("id") Long id);

    /**
     * 获取预约统计信息
     */
    @Select("SELECT " +
            "COUNT(*) as totalReservations, " +
            "SUM(CASE WHEN status = 'confirmed' THEN 1 ELSE 0 END) as confirmedReservations, " +
            "SUM(CASE WHEN status = 'cancelled' THEN 1 ELSE 0 END) as cancelledReservations, " +
            "SUM(CASE WHEN DATE(created_at) = CURDATE() THEN 1 ELSE 0 END) as todayReservations " +
            "FROM exhibition_reservations")
    Map<String, Object> getReservationStats();

    /**
     * 获取最新预约记录（包含用户和展览详情）
     */
    @Select("SELECT " +
            "er.id, " +
            "er.user_id, " +
            "er.exhibition_id, " +
            "er.reservation_date, " +
            "er.created_at, " +
            "er.status, " +
            "u.username as userName, " +
            "u.avatar as avatar, " +
            "e.title as exhibitionTitle " +
            "FROM exhibition_reservations er " +
            "LEFT JOIN users u ON er.user_id = u.id " +
            "LEFT JOIN exhibitions e ON er.exhibition_id = e.id " +
            "ORDER BY er.created_at DESC " +
            "LIMIT #{limit}")
    List<Map<String, Object>> getRecentReservationsWithDetails(@Param("limit") Integer limit);
} 