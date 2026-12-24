package com.museum.controller;

import com.museum.common.Result;
import com.museum.service.FavoriteService;
import com.museum.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;

@Slf4j
@RestController
@RequestMapping("/api/favorites")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;

    /**
     * 获取当前用户ID
     */
    private Long getCurrentUserId(HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);
            String userIdStr = JwtUtil.getUserIdFromToken(token);
            return Long.parseLong(userIdStr);
        }
        throw new RuntimeException("未找到有效的用户token");
    }

    /**
     * 切换文物收藏状态
     */
    @PostMapping("/collections/{id}")
    public Result toggleCollectionFavorite(@PathVariable Long id, HttpServletRequest request) {
        try {
            Long userId = getCurrentUserId(request);
            return favoriteService.toggleCollectionFavorite(userId, id);
        } catch (Exception e) {
            log.error("切换文物收藏状态失败", e);
            return Result.error("操作失败");
        }
    }

    /**
     * 切换展览收藏状态
     */
    @PostMapping("/exhibitions/{id}")
    public Result toggleExhibitionFavorite(@PathVariable Long id, HttpServletRequest request) {
        try {
            Long userId = getCurrentUserId(request);
            return favoriteService.toggleExhibitionFavorite(userId, id);
        } catch (Exception e) {
            log.error("切换展览收藏状态失败", e);
            return Result.error("操作失败");
        }
    }

    /**
     * 获取用户收藏的文物列表
     */
    @GetMapping("/collections")
    public Result getUserFavoriteCollections(HttpServletRequest request) {
        try {
            Long userId = getCurrentUserId(request);
            return favoriteService.getUserFavoriteCollections(userId);
        } catch (Exception e) {
            log.error("获取收藏文物失败", e);
            return Result.error("获取收藏文物失败");
        }
    }

    /**
     * 获取用户收藏的展览列表
     */
    @GetMapping("/exhibitions")
    public Result getUserFavoriteExhibitions(HttpServletRequest request) {
        try {
            Long userId = getCurrentUserId(request);
            return favoriteService.getUserFavoriteExhibitions(userId);
        } catch (Exception e) {
            log.error("获取收藏展览失败", e);
            return Result.error("获取收藏展览失败");
        }
    }

    /**
     * 检查文物收藏状态
     */
    @GetMapping("/collections/{id}/check")
    public Result checkCollectionFavorite(@PathVariable Long id, HttpServletRequest request) {
        try {
            Long userId = getCurrentUserId(request);
            return favoriteService.checkCollectionFavorite(userId, id);
        } catch (Exception e) {
            log.error("检查文物收藏状态失败", e);
            return Result.error("检查收藏状态失败");
        }
    }

    /**
     * 检查展览收藏状态
     */
    @GetMapping("/exhibitions/{id}/check")
    public Result checkExhibitionFavorite(@PathVariable Long id, HttpServletRequest request) {
        try {
            Long userId = getCurrentUserId(request);
            return favoriteService.checkExhibitionFavorite(userId, id);
        } catch (Exception e) {
            log.error("检查展览收藏状态失败", e);
            return Result.error("检查收藏状态失败");
        }
    }
} 