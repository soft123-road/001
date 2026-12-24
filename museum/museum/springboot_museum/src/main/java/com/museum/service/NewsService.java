package com.museum.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.museum.common.Result;
import com.museum.dto.NewsRequest;
import com.museum.entity.News;

import java.util.List;

public interface NewsService {

    /**
     * 分页查询新闻列表
     */
    Result<IPage<News>> getNews(Integer page, Integer size, String category, String startDate, String endDate);

    /**
     * 根据ID获取新闻详情
     */
    Result<News> getNewsById(Long id);

    /**
     * 获取最新新闻
     */
    Result<List<News>> getLatestNews(Integer limit);

    /**
     * 根据分类获取新闻
     */
    Result<List<News>> getNewsByCategory(String category);

    /**
     * 获取所有新闻分类
     */
    Result<List<String>> getNewsCategories();

    /**
     * 搜索新闻
     */
    Result<List<News>> searchNews(String keyword);

    /**
     * 新增新闻
     */
    Result<News> addNews(NewsRequest request);

    /**
     * 更新新闻
     */
    Result<News> updateNews(Long id, NewsRequest request);

    /**
     * 删除新闻
     */
    Result<Void> deleteNews(Long id);
} 