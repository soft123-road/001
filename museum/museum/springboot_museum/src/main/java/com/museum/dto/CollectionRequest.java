package com.museum.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class CollectionRequest {
    
    @NotBlank(message = "文物名称不能为空")
    private String name;
    
    private String description;
    
    @NotBlank(message = "文物分类不能为空")
    private String category;
    
    @NotBlank(message = "朝代不能为空")
    private String dynasty;
    
    private String year;
    
    private String material;
    
    private String size;
    
    private String location;
    
    private String image;
    
    private Integer status = 1; // 状态：1-正常，0-禁用
} 