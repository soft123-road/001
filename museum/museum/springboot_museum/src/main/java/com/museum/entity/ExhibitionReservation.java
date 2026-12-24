package com.museum.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("exhibition_reservations")
public class ExhibitionReservation {
    
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    @TableField("user_id")
    private Long userId;
    
    @TableField("exhibition_id")
    private Long exhibitionId;
    
    @TableField("reservation_date")
    private LocalDate reservationDate;
    
    @TableField("visitors")
    private Integer visitors;
    
    @TableField("status")
    private String status; // confirmed, cancelled
    
    @TableField(value = "created_at", fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
    
    @TableField(value = "updated_at", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
    
    // 展览相关信息（通过JOIN查询获得，不存在于数据库表中）
    @TableField(exist = false)
    private String exhibitionTitle;
    
    @TableField(exist = false)
    private String exhibitionImage;
    
    @TableField(exist = false)
    private String exhibitionLocation;
    
    // 用户相关信息（通过JOIN查询获得，不存在于数据库表中）
    @TableField(exist = false)
    private String username;
    
    @TableField(exist = false)
    private String email;
    
    // 为前端兼容性添加的字段
    @TableField(exist = false)
    private LocalDate date; // 映射到 reservationDate
} 