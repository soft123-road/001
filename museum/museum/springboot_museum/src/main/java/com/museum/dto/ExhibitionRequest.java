package com.museum.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@Data
public class ExhibitionRequest {
    
    @NotBlank(message = "展览标题不能为空")
    private String title;
    
    private String subtitle;
    
    @NotBlank(message = "展览时期不能为空")
    private String period;
    
    @NotBlank(message = "展览位置不能为空")
    private String location;
    
    private String image;
    
    private String description;
    
    @NotNull(message = "展览开始日期不能为空")
    private LocalDate startDate;
    
    private String endDate;
    
    private Boolean isActive = true; // 状态：true-活跃，false-停用
} 