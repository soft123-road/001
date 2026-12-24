package com.museum.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.museum.entity.Collection;
import com.museum.entity.UserCollectionFavorite;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserCollectionFavoriteMapper extends BaseMapper<UserCollectionFavorite> {

    /**
     * 获取用户收藏的文物列表（包含文物详细信息）
     */
    @Select("SELECT c.* FROM collections c " +
            "INNER JOIN user_collection_favorites ucf ON c.id = ucf.collection_id " +
            "WHERE ucf.user_id = #{userId} " +
            "ORDER BY ucf.created_at DESC")
    List<Collection> selectUserFavoriteCollections(@Param("userId") Long userId);

    /**
     * 检查用户是否已收藏某文物
     */
    @Select("SELECT COUNT(*) FROM user_collection_favorites " +
            "WHERE user_id = #{userId} AND collection_id = #{collectionId}")
    Integer checkUserFavorite(@Param("userId") Long userId, @Param("collectionId") Long collectionId);
} 