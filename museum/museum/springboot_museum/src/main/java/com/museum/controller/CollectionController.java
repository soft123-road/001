package com.museum.controller;

import com.museum.common.Result;
import com.museum.dto.CollectionRequest;
import com.museum.service.CollectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMethod;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/collections")
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
@RequiredArgsConstructor
public class CollectionController {

    private final CollectionService collectionService;

    /**
     * 分页查询文物列表
     */
    @GetMapping
    public Result getCollections(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String dynasty
    ) {
        return collectionService.getCollections(page, size, category, search, dynasty);
    }

    /**
     * 根据ID获取文物详情
     */
    @GetMapping("/{id}")
    public Result getCollectionById(@PathVariable Long id) {
        return collectionService.getCollectionById(id);
    }

    /**
     * 获取所有文物分类
     */
    @GetMapping("/categories")
    public Result getCategories() {
        return collectionService.getCategories();
    }

    /**
     * 获取所有文物朝代
     */
    @GetMapping("/dynasties")
    public Result getDynasties() {
        return collectionService.getDynasties();
    }

    /**
     * 根据分类获取文物列表
     */
    @GetMapping("/category/{category}")
    public Result getCollectionsByCategory(@PathVariable String category) {
        return collectionService.getCollectionsByCategory(category);
    }

    /**
     * 搜索文物
     */
    @GetMapping("/search")
    public Result searchCollections(@RequestParam String keyword) {
        return collectionService.searchCollections(keyword);
    }

    /**
     * 获取精选文物（首页展示）
     */
    @GetMapping("/featured")
    public Result getFeaturedCollections(@RequestParam(defaultValue = "8") Integer limit) {
        return collectionService.getFeaturedCollections(limit);
    }

    /**
     * 新增文物
     */
    @PostMapping
    public Result addCollection(@Valid @RequestBody CollectionRequest request) {
        return collectionService.addCollection(request);
    }

    /**
     * 更新文物
     */
    @PutMapping("/{id}")
    public Result updateCollection(@PathVariable Long id, @Valid @RequestBody CollectionRequest request) {
        return collectionService.updateCollection(id, request);
    }

    /**
     * 删除文物
     */
    @DeleteMapping("/{id}")
    public Result deleteCollection(@PathVariable Long id) {
        return collectionService.deleteCollection(id);
    }
} 