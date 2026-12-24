package com.museum.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.museum.common.Result;
import com.museum.dto.ExhibitionRequest;
import com.museum.entity.Exhibition;

import java.util.List;

public interface ExhibitionService {

    /**
     * 分页查询展览列表
     */
    Result<IPage<Exhibition>> getExhibitions(Integer page, Integer size, Boolean isActive);

    /**
     * 根据ID获取展览详情
     */
    Result<Exhibition> getExhibitionById(Long id);

    /**
     * 获取活跃的展览
     */
    Result<List<Exhibition>> getActiveExhibitions();

    /**
     * 获取常设展览
     */
    Result<List<Exhibition>> getPermanentExhibitions();

    /**
     * 获取临时展览
     */
    Result<List<Exhibition>> getTemporaryExhibitions();

    /**
     * 搜索展览
     */
    Result<List<Exhibition>> searchExhibitions(String keyword);

    /**
     * 获取精选展览（首页展示）
     */
    Result<List<Exhibition>> getFeaturedExhibitions(Integer limit);

    /**
     * 新增展览
     */
    Result<Exhibition> addExhibition(ExhibitionRequest request);

    /**
     * 更新展览
     */
    Result<Exhibition> updateExhibition(Long id, ExhibitionRequest request);

    /**
     * 删除展览
     */
    Result<Void> deleteExhibition(Long id);
} 