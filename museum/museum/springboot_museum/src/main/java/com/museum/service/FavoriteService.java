package com.museum.service;

import com.museum.common.Result;
import com.museum.entity.Collection;
import com.museum.entity.Exhibition;

import java.util.List;

public interface FavoriteService {

    /**
     * 切换文物收藏状态
     */
    Result<String> toggleCollectionFavorite(Long userId, Long collectionId);

    /**
     * 切换展览收藏状态
     */
    Result<String> toggleExhibitionFavorite(Long userId, Long exhibitionId);

    /**
     * 获取用户收藏的文物列表
     */
    Result<List<Collection>> getUserFavoriteCollections(Long userId);

    /**
     * 获取用户收藏的展览列表
     */
    Result<List<Exhibition>> getUserFavoriteExhibitions(Long userId);

    /**
     * 检查用户是否收藏了某文物
     */
    Result<Boolean> checkCollectionFavorite(Long userId, Long collectionId);

    /**
     * 检查用户是否收藏了某展览
     */
    Result<Boolean> checkExhibitionFavorite(Long userId, Long exhibitionId);
} 