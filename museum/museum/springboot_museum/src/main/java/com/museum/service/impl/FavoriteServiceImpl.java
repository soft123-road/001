package com.museum.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.museum.common.Result;
import com.museum.entity.*;
import com.museum.mapper.*;
import com.museum.service.FavoriteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class FavoriteServiceImpl implements FavoriteService {

    private final UserCollectionFavoriteMapper userCollectionFavoriteMapper;
    private final UserExhibitionFavoriteMapper userExhibitionFavoriteMapper;
    private final CollectionMapper collectionMapper;
    private final ExhibitionMapper exhibitionMapper;

    @Override
    @Transactional
    public Result<String> toggleCollectionFavorite(Long userId, Long collectionId) {
        try {
            // 检查文物是否存在
            Collection collection = collectionMapper.selectById(collectionId);
            if (collection == null) {
                return Result.error("文物不存在");
            }

            // 检查是否已收藏
            QueryWrapper<UserCollectionFavorite> wrapper = new QueryWrapper<>();
            wrapper.eq("user_id", userId).eq("collection_id", collectionId);
            UserCollectionFavorite existing = userCollectionFavoriteMapper.selectOne(wrapper);

            if (existing != null) {
                // 已收藏，则取消收藏
                userCollectionFavoriteMapper.deleteById(existing.getId());
                return Result.success("已取消收藏", "unfavorited");
            } else {
                // 未收藏，则添加收藏
                UserCollectionFavorite favorite = new UserCollectionFavorite();
                favorite.setUserId(userId);
                favorite.setCollectionId(collectionId);
                favorite.setCreatedAt(LocalDateTime.now());
                userCollectionFavoriteMapper.insert(favorite);
                return Result.success("收藏成功", "favorited");
            }
        } catch (Exception e) {
            log.error("切换文物收藏状态失败", e);
            return Result.error("操作失败");
        }
    }

    @Override
    @Transactional
    public Result<String> toggleExhibitionFavorite(Long userId, Long exhibitionId) {
        try {
            // 检查展览是否存在
            Exhibition exhibition = exhibitionMapper.selectById(exhibitionId);
            if (exhibition == null) {
                return Result.error("展览不存在");
            }

            // 检查是否已收藏
            QueryWrapper<UserExhibitionFavorite> wrapper = new QueryWrapper<>();
            wrapper.eq("user_id", userId).eq("exhibition_id", exhibitionId);
            UserExhibitionFavorite existing = userExhibitionFavoriteMapper.selectOne(wrapper);

            if (existing != null) {
                // 已收藏，则取消收藏
                userExhibitionFavoriteMapper.deleteById(existing.getId());
                return Result.success("已取消收藏", "unfavorited");
            } else {
                // 未收藏，则添加收藏
                UserExhibitionFavorite favorite = new UserExhibitionFavorite();
                favorite.setUserId(userId);
                favorite.setExhibitionId(exhibitionId);
                favorite.setCreatedAt(LocalDateTime.now());
                userExhibitionFavoriteMapper.insert(favorite);
                return Result.success("收藏成功", "favorited");
            }
        } catch (Exception e) {
            log.error("切换展览收藏状态失败", e);
            return Result.error("操作失败");
        }
    }

    @Override
    public Result<List<Collection>> getUserFavoriteCollections(Long userId) {
        try {
            List<Collection> collections = userCollectionFavoriteMapper.selectUserFavoriteCollections(userId);
            return Result.success("获取收藏文物成功", collections);
        } catch (Exception e) {
            log.error("获取用户收藏文物失败", e);
            return Result.error("获取收藏文物失败");
        }
    }

    @Override
    public Result<List<Exhibition>> getUserFavoriteExhibitions(Long userId) {
        try {
            List<Exhibition> exhibitions = userExhibitionFavoriteMapper.selectUserFavoriteExhibitions(userId);
            return Result.success("获取收藏展览成功", exhibitions);
        } catch (Exception e) {
            log.error("获取用户收藏展览失败", e);
            return Result.error("获取收藏展览失败");
        }
    }

    @Override
    public Result<Boolean> checkCollectionFavorite(Long userId, Long collectionId) {
        try {
            Integer count = userCollectionFavoriteMapper.checkUserFavorite(userId, collectionId);
            return Result.success("检查收藏状态成功", count > 0);
        } catch (Exception e) {
            log.error("检查文物收藏状态失败", e);
            return Result.error("检查收藏状态失败");
        }
    }

    @Override
    public Result<Boolean> checkExhibitionFavorite(Long userId, Long exhibitionId) {
        try {
            Integer count = userExhibitionFavoriteMapper.checkUserFavorite(userId, exhibitionId);
            return Result.success("检查收藏状态成功", count > 0);
        } catch (Exception e) {
            log.error("检查展览收藏状态失败", e);
            return Result.error("检查收藏状态失败");
        }
    }
} 