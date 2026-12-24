package com.museum.controller;

import com.museum.common.Result;
import com.museum.dto.NewsRequest;
import com.museum.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/news")
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
@RequiredArgsConstructor
public class NewsController {

    private final NewsService newsService;

    /**
     * 分页查询新闻列表
     */
    @GetMapping
    public Result getNews(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate
    ) {
        return newsService.getNews(page, size, category, startDate, endDate);
    }

    /**
     * 根据ID获取新闻详情
     */
    @GetMapping("/{id}")
    public Result getNewsById(@PathVariable Long id) {
        return newsService.getNewsById(id);
    }

    /**
     * 获取最新新闻
     */
    @GetMapping("/latest")
    public Result getLatestNews(@RequestParam(defaultValue = "3") Integer limit) {
        return newsService.getLatestNews(limit);
    }

    /**
     * 根据分类获取新闻
     */
    @GetMapping("/category")
    public Result getNewsByCategory(@RequestParam String category) {
        return newsService.getNewsByCategory(category);
    }

    /**
     * 获取所有新闻分类
     */
    @GetMapping("/categories")
    public Result getNewsCategories() {
        return newsService.getNewsCategories();
    }

    /**
     * 搜索新闻
     */
    @GetMapping("/search")
    public Result searchNews(@RequestParam String keyword) {
        return newsService.searchNews(keyword);
    }

    /**
     * 新增新闻
     */
    @PostMapping
    public Result addNews(@Valid @RequestBody NewsRequest request) {
        return newsService.addNews(request);
    }

    /**
     * 更新新闻
     */
    @PutMapping("/{id}")
    public Result updateNews(@PathVariable Long id, @Valid @RequestBody NewsRequest request) {
        return newsService.updateNews(id, request);
    }

    /**
     * 删除新闻
     */
    @DeleteMapping("/{id}")
    public Result deleteNews(@PathVariable Long id) {
        return newsService.deleteNews(id);
    }
} 