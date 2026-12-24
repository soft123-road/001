package com.museum.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.museum.common.Result;
import com.museum.dto.CollectionRequest;
import com.museum.entity.Collection;

import java.util.List;

public interface CollectionService {

    /**
     * 分页查询文物列表
     */
    Result<IPage<Collection>> getCollections(Integer page, Integer size, String category, String search, String dynasty);

    /**
     * 根据ID获取文物详情
     */
    Result<Collection> getCollectionById(Long id);

    /**
     * 获取所有文物分类
     */
    Result<List<String>> getCategories();

    /**
     * 获取所有文物朝代
     */
    Result<List<String>> getDynasties();

    /**
     * 根据分类获取文物列表
     */
    Result<List<Collection>> getCollectionsByCategory(String category);

    /**
     * 搜索文物
     */
    Result<List<Collection>> searchCollections(String keyword);

    /**
     * 获取精选文物（首页展示）
     */
    Result<List<Collection>> getFeaturedCollections(Integer limit);

    /**
     * 新增文物
     */
    Result<Collection> addCollection(CollectionRequest request);

    /**
     * 更新文物
     */
    Result<Collection> updateCollection(Long id, CollectionRequest request);

    /**
     * 删除文物
     */
    Result<Void> deleteCollection(Long id);
} 