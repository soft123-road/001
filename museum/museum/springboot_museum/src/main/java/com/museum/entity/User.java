package com.museum.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("users")
public class User {

    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String username;
    
    private String password;
    
    private String name;
    
    private String email;
    
    private String avatar;
    
    private String status; // active, disabled
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;
    
    // 统计字段（不存在于数据库表中）
    @com.baomidou.mybatisplus.annotation.TableField(exist = false)
    private Integer favoriteCollections; // 收藏文物数量
    
    @com.baomidou.mybatisplus.annotation.TableField(exist = false)
    private Integer favoriteExhibitions; // 收藏展览数量
    
    @com.baomidou.mybatisplus.annotation.TableField(exist = false)
    private Integer reservationCount; // 预约次数
    
} 