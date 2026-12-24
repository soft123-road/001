package com.museum.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.museum.common.Result;
import com.museum.dto.NewsRequest;
import com.museum.entity.News;
import com.museum.mapper.NewsMapper;
import com.museum.service.NewsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class NewsServiceImpl implements NewsService {

    private final NewsMapper newsMapper;

    @Override
    public Result<IPage<News>> getNews(Integer page, Integer size, String category, String startDate, String endDate) {
        try {
            Page<News> pageParam = new Page<>(page, size);
            IPage<News> result = newsMapper.selectNewsPage(pageParam, category, startDate, endDate);
            return Result.success("获取新闻列表成功", result);
        } catch (Exception e) {
            log.error("获取新闻列表失败", e);
            return Result.error("获取新闻列表失败");
        }
    }

    @Override
    public Result<News> getNewsById(Long id) {
        try {
            News news = newsMapper.selectById(id);
            if (news == null) {
                return Result.error("新闻不存在");
            }
            return Result.success("获取新闻详情成功", news);
        } catch (Exception e) {
            log.error("获取新闻详情失败", e);
            return Result.error("获取新闻详情失败");
        }
    }

    @Override
    public Result<List<News>> getLatestNews(Integer limit) {
        try {
            List<News> newsList = newsMapper.selectLatestNews(limit != null ? limit : 3);
            return Result.success("获取最新新闻成功", newsList);
        } catch (Exception e) {
            log.error("获取最新新闻失败", e);
            return Result.error("获取最新新闻失败");
        }
    }

    @Override
    public Result<List<News>> getNewsByCategory(String category) {
        try {
            List<News> newsList = newsMapper.selectByCategory(category);
            return Result.success("获取分类新闻成功", newsList);
        } catch (Exception e) {
            log.error("获取分类新闻失败", e);
            return Result.error("获取分类新闻失败");
        }
    }

    @Override
    public Result<List<String>> getNewsCategories() {
        try {
            List<String> categories = newsMapper.selectAllCategories();
            return Result.success("获取新闻分类成功", categories);
        } catch (Exception e) {
            log.error("获取新闻分类失败", e);
            return Result.error("获取新闻分类失败");
        }
    }

    @Override
    public Result<List<News>> searchNews(String keyword) {
        try {
            List<News> newsList = newsMapper.searchNews(keyword);
            return Result.success("搜索新闻成功", newsList);
        } catch (Exception e) {
            log.error("搜索新闻失败", e);
            return Result.error("搜索新闻失败");
        }
    }

    @Override
    public Result<News> addNews(NewsRequest request) {
        try {
            News news = new News();
            BeanUtils.copyProperties(request, news);
            news.setCreatedAt(LocalDateTime.now());
            news.setUpdatedAt(LocalDateTime.now());
            
            int result = newsMapper.insert(news);
            if (result > 0) {
                return Result.success("新增新闻成功", news);
            } else {
                return Result.error("新增新闻失败");
            }
        } catch (Exception e) {
            log.error("新增新闻失败", e);
            return Result.error("新增新闻失败: " + e.getMessage());
        }
    }

    @Override
    public Result<News> updateNews(Long id, NewsRequest request) {
        try {
            News existingNews = newsMapper.selectById(id);
            if (existingNews == null) {
                return Result.error("新闻不存在");
            }
            
            BeanUtils.copyProperties(request, existingNews);
            existingNews.setUpdatedAt(LocalDateTime.now());
            
            int result = newsMapper.updateById(existingNews);
            if (result > 0) {
                return Result.success("更新新闻成功", existingNews);
            } else {
                return Result.error("更新新闻失败");
            }
        } catch (Exception e) {
            log.error("更新新闻失败", e);
            return Result.error("更新新闻失败: " + e.getMessage());
        }
    }

    @Override
    public Result<Void> deleteNews(Long id) {
        try {
            News existingNews = newsMapper.selectById(id);
            if (existingNews == null) {
                return Result.error("新闻不存在");
            }
            
            int result = newsMapper.deleteById(id);
            if (result > 0) {
                return Result.success("删除新闻成功", null);
            } else {
                return Result.error("删除新闻失败");
            }
        } catch (Exception e) {
            log.error("删除新闻失败", e);
            return Result.error("删除新闻失败: " + e.getMessage());
        }
    }
} 