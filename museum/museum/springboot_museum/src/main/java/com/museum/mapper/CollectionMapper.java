package com.museum.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.museum.entity.Collection;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CollectionMapper extends BaseMapper<Collection> {

    /**
     * 分页查询文物列表（支持分类、搜索和朝代筛选）
     */
    IPage<Collection> selectCollectionPage(Page<Collection> page, 
                                         @Param("category") String category, 
                                         @Param("search") String search,
                                         @Param("dynasty") String dynasty);

    /**
     * 获取所有文物分类
     */
    @Select("SELECT DISTINCT category FROM collections ORDER BY category")
    List<String> selectAllCategories();

    /**
     * 获取所有文物朝代
     */
    @Select("SELECT DISTINCT dynasty FROM collections WHERE dynasty IS NOT NULL AND dynasty != '' ORDER BY dynasty")
    List<String> selectAllDynasties();

    /**
     * 根据分类获取文物列表
     */
    @Select("SELECT * FROM collections WHERE category = #{category} ORDER BY created_at DESC")
    List<Collection> selectByCategory(@Param("category") String category);

    /**
     * 搜索文物（按名称和描述）
     */
    List<Collection> searchCollections(@Param("keyword") String keyword);
} 