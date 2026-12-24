package com.museum.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("collections")
public class Collection {

    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String category;
    
    private String name;
    
    private String dynasty;
    
    private String year;
    
    private String image;
    
    private String description;
    
    private String material;
    
    private String size;
    
    private String location;
    
    @TableField(exist = false)
    private Integer status = 1; // 状态：1-正常，0-禁用（仅用于前端显示，不映射到数据库）
    
    @TableField("created_at")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
    
    @TableField("updated_at")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;
} 