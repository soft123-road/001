package com.museum.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.museum.common.Result;
import com.museum.dto.ExhibitionRequest;
import com.museum.entity.Exhibition;
import com.museum.mapper.ExhibitionMapper;
import com.museum.service.ExhibitionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ExhibitionServiceImpl implements ExhibitionService {

    private final ExhibitionMapper exhibitionMapper;

    @Override
    public Result<IPage<Exhibition>> getExhibitions(Integer page, Integer size, Boolean isActive) {
        try {
            Page<Exhibition> pageParam = new Page<>(page, size);
            IPage<Exhibition> result = exhibitionMapper.selectExhibitionPage(pageParam, isActive);
            return Result.success("获取展览列表成功", result);
        } catch (Exception e) {
            log.error("获取展览列表失败", e);
            return Result.error("获取展览列表失败");
        }
    }

    @Override
    public Result<Exhibition> getExhibitionById(Long id) {
        try {
            Exhibition exhibition = exhibitionMapper.selectById(id);
            if (exhibition == null) {
                return Result.error("展览不存在");
            }
            return Result.success("获取展览详情成功", exhibition);
        } catch (Exception e) {
            log.error("获取展览详情失败", e);
            return Result.error("获取展览详情失败");
        }
    }

    @Override
    public Result<List<Exhibition>> getActiveExhibitions() {
        try {
            List<Exhibition> exhibitions = exhibitionMapper.selectActiveExhibitions();
            return Result.success("获取活跃展览成功", exhibitions);
        } catch (Exception e) {
            log.error("获取活跃展览失败", e);
            return Result.error("获取活跃展览失败");
        }
    }

    @Override
    public Result<List<Exhibition>> getPermanentExhibitions() {
        try {
            List<Exhibition> exhibitions = exhibitionMapper.selectPermanentExhibitions();
            return Result.success("获取常设展览成功", exhibitions);
        } catch (Exception e) {
            log.error("获取常设展览失败", e);
            return Result.error("获取常设展览失败");
        }
    }

    @Override
    public Result<List<Exhibition>> getTemporaryExhibitions() {
        try {
            List<Exhibition> exhibitions = exhibitionMapper.selectTemporaryExhibitions();
            return Result.success("获取临时展览成功", exhibitions);
        } catch (Exception e) {
            log.error("获取临时展览失败", e);
            return Result.error("获取临时展览失败");
        }
    }

    @Override
    public Result<List<Exhibition>> searchExhibitions(String keyword) {
        try {
            List<Exhibition> exhibitions = exhibitionMapper.searchExhibitions(keyword);
            return Result.success("搜索展览成功", exhibitions);
        } catch (Exception e) {
            log.error("搜索展览失败", e);
            return Result.error("搜索展览失败");
        }
    }

    @Override
    public Result<List<Exhibition>> getFeaturedExhibitions(Integer limit) {
        try {
            QueryWrapper<Exhibition> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("is_active", true);
            queryWrapper.orderByDesc("start_date");
            queryWrapper.last("LIMIT " + (limit != null ? limit : 6));
            
            List<Exhibition> exhibitions = exhibitionMapper.selectList(queryWrapper);
            return Result.success("获取精选展览成功", exhibitions);
        } catch (Exception e) {
            log.error("获取精选展览失败", e);
            return Result.error("获取精选展览失败");
        }
    }

    @Override
    public Result<Exhibition> addExhibition(ExhibitionRequest request) {
        try {
            Exhibition exhibition = new Exhibition();
            BeanUtils.copyProperties(request, exhibition);
            exhibition.setCreatedAt(LocalDateTime.now());
            exhibition.setUpdatedAt(LocalDateTime.now());
            
            int result = exhibitionMapper.insert(exhibition);
            if (result > 0) {
                return Result.success("新增展览成功", exhibition);
            } else {
                return Result.error("新增展览失败");
            }
        } catch (Exception e) {
            log.error("新增展览失败", e);
            return Result.error("新增展览失败: " + e.getMessage());
        }
    }

    @Override
    public Result<Exhibition> updateExhibition(Long id, ExhibitionRequest request) {
        try {
            Exhibition existingExhibition = exhibitionMapper.selectById(id);
            if (existingExhibition == null) {
                return Result.error("展览不存在");
            }
            
            BeanUtils.copyProperties(request, existingExhibition);
            existingExhibition.setUpdatedAt(LocalDateTime.now());
            
            int result = exhibitionMapper.updateById(existingExhibition);
            if (result > 0) {
                return Result.success("更新展览成功", existingExhibition);
            } else {
                return Result.error("更新展览失败");
            }
        } catch (Exception e) {
            log.error("更新展览失败", e);
            return Result.error("更新展览失败: " + e.getMessage());
        }
    }

    @Override
    public Result<Void> deleteExhibition(Long id) {
        try {
            Exhibition existingExhibition = exhibitionMapper.selectById(id);
            if (existingExhibition == null) {
                return Result.error("展览不存在");
            }
            
            int result = exhibitionMapper.deleteById(id);
            if (result > 0) {
                return Result.success("删除展览成功", null);
            } else {
                return Result.error("删除展览失败");
            }
        } catch (Exception e) {
            log.error("删除展览失败", e);
            return Result.error("删除展览失败: " + e.getMessage());
        }
    }
} 