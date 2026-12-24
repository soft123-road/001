package com.museum.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.museum.entity.Exhibition;
import com.museum.entity.UserExhibitionFavorite;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserExhibitionFavoriteMapper extends BaseMapper<UserExhibitionFavorite> {

    /**
     * 获取用户收藏的展览列表（包含展览详细信息）
     */
    @Select("SELECT e.*, uef.created_at as addedAt FROM exhibitions e " +
            "INNER JOIN user_exhibition_favorites uef ON e.id = uef.exhibition_id " +
            "WHERE uef.user_id = #{userId} " +
            "ORDER BY uef.created_at DESC")
    List<Exhibition> selectUserFavoriteExhibitions(@Param("userId") Long userId);

    /**
     * 检查用户是否已收藏某展览
     */
    @Select("SELECT COUNT(*) FROM user_exhibition_favorites " +
            "WHERE user_id = #{userId} AND exhibition_id = #{exhibitionId}")
    Integer checkUserFavorite(@Param("userId") Long userId, @Param("exhibitionId") Long exhibitionId);
} 