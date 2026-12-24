package com.museum.controller;

import com.museum.common.Result;
import com.museum.dto.ExhibitionRequest;
import com.museum.service.ExhibitionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/exhibitions")
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
@RequiredArgsConstructor
public class ExhibitionController {

    private final ExhibitionService exhibitionService;

    /**
     * 分页查询展览列表
     */
    @GetMapping
    public Result getExhibitions(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) Boolean isActive
    ) {
        return exhibitionService.getExhibitions(page, size, isActive);
    }

    /**
     * 根据ID获取展览详情
     */
    @GetMapping("/{id}")
    public Result getExhibitionById(@PathVariable Long id) {
        return exhibitionService.getExhibitionById(id);
    }

    /**
     * 获取活跃的展览
     */
    @GetMapping("/active")
    public Result getActiveExhibitions() {
        return exhibitionService.getActiveExhibitions();
    }

    /**
     * 获取常设展览
     */
    @GetMapping("/permanent")
    public Result getPermanentExhibitions() {
        return exhibitionService.getPermanentExhibitions();
    }

    /**
     * 获取临时展览
     */
    @GetMapping("/temporary")
    public Result getTemporaryExhibitions() {
        return exhibitionService.getTemporaryExhibitions();
    }

    /**
     * 搜索展览
     */
    @GetMapping("/search")
    public Result searchExhibitions(@RequestParam String keyword) {
        return exhibitionService.searchExhibitions(keyword);
    }

    /**
     * 获取精选展览（首页展示）
     */
    @GetMapping("/featured")
    public Result getFeaturedExhibitions(@RequestParam(defaultValue = "6") Integer limit) {
        return exhibitionService.getFeaturedExhibitions(limit);
    }

    /**
     * 新增展览
     */
    @PostMapping
    public Result addExhibition(@Valid @RequestBody ExhibitionRequest request) {
        return exhibitionService.addExhibition(request);
    }

    /**
     * 更新展览
     */
    @PutMapping("/{id}")
    public Result updateExhibition(@PathVariable Long id, @Valid @RequestBody ExhibitionRequest request) {
        return exhibitionService.updateExhibition(id, request);
    }

    /**
     * 删除展览
     */
    @DeleteMapping("/{id}")
    public Result deleteExhibition(@PathVariable Long id) {
        return exhibitionService.deleteExhibition(id);
    }
} 