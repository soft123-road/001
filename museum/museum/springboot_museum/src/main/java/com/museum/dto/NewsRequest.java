package com.museum.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@Data
public class NewsRequest {
    
    @NotBlank(message = "新闻标题不能为空")
    private String title;
    
    @NotNull(message = "新闻日期不能为空")
    private LocalDate date;
    
    private String image;
    
    private String summary;
    
    private String content;
    
    @NotBlank(message = "新闻分类不能为空")
    private String category;
} 