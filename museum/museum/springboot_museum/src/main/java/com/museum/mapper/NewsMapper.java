package com.museum.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.museum.entity.News;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface NewsMapper extends BaseMapper<News> {

    /**
     * 分页查询新闻列表
     */
    IPage<News> selectNewsPage(Page<News> page, 
                             @Param("category") String category,
                             @Param("startDate") String startDate,
                             @Param("endDate") String endDate);

    /**
     * 获取最新新闻
     */
    @Select("SELECT * FROM news ORDER BY date DESC LIMIT #{limit}")
    List<News> selectLatestNews(@Param("limit") Integer limit);

    /**
     * 根据分类获取新闻
     */
    @Select("SELECT * FROM news WHERE category = #{category} ORDER BY date DESC")
    List<News> selectByCategory(@Param("category") String category);

    /**
     * 获取所有新闻分类
     */
    @Select("SELECT DISTINCT category FROM news ORDER BY category")
    List<String> selectAllCategories();

    /**
     * 搜索新闻
     */
    List<News> searchNews(@Param("keyword") String keyword);
} 