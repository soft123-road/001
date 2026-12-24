package com.museum.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.museum.common.Result;
import com.museum.dto.CollectionRequest;
import com.museum.entity.Collection;
import com.museum.mapper.CollectionMapper;
import com.museum.service.CollectionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CollectionServiceImpl implements CollectionService {

    private final CollectionMapper collectionMapper;

    @Override
    public Result<IPage<Collection>> getCollections(Integer page, Integer size, String category, String search, String dynasty) {
        try {
            Page<Collection> pageParam = new Page<>(page, size);
            IPage<Collection> result = collectionMapper.selectCollectionPage(pageParam, category, search, dynasty);
            return Result.success("获取文物列表成功", result);
        } catch (Exception e) {
            log.error("获取文物列表失败", e);
            return Result.error("获取文物列表失败");
        }
    }

    @Override
    public Result<Collection> getCollectionById(Long id) {
        try {
            Collection collection = collectionMapper.selectById(id);
            if (collection == null) {
                return Result.error("文物不存在");
            }
            return Result.success("获取文物详情成功", collection);
        } catch (Exception e) {
            log.error("获取文物详情失败", e);
            return Result.error("获取文物详情失败");
        }
    }

    @Override
    public Result<List<String>> getCategories() {
        try {
            List<String> categories = collectionMapper.selectAllCategories();
            return Result.success("获取分类成功", categories);
        } catch (Exception e) {
            log.error("获取分类失败", e);
            return Result.error("获取分类失败");
        }
    }

    @Override
    public Result<List<String>> getDynasties() {
        try {
            List<String> dynasties = collectionMapper.selectAllDynasties();
            return Result.success("获取朝代成功", dynasties);
        } catch (Exception e) {
            log.error("获取朝代失败", e);
            return Result.error("获取朝代失败");
        }
    }

    @Override
    public Result<List<Collection>> getCollectionsByCategory(String category) {
        try {
            List<Collection> collections = collectionMapper.selectByCategory(category);
            return Result.success("获取分类文物成功", collections);
        } catch (Exception e) {
            log.error("获取分类文物失败", e);
            return Result.error("获取分类文物失败");
        }
    }

    @Override
    public Result<List<Collection>> searchCollections(String keyword) {
        try {
            if (!StringUtils.hasText(keyword)) {
                return Result.error("搜索关键词不能为空");
            }
            List<Collection> collections = collectionMapper.searchCollections(keyword);
            return Result.success("搜索文物成功", collections);
        } catch (Exception e) {
            log.error("搜索文物失败", e);
            return Result.error("搜索文物失败");
        }
    }

    @Override
    public Result<List<Collection>> getFeaturedCollections(Integer limit) {
        try {
            QueryWrapper<Collection> queryWrapper = new QueryWrapper<>();
            queryWrapper.orderByDesc("created_at");
            queryWrapper.last("LIMIT " + (limit != null ? limit : 8));
            
            List<Collection> collections = collectionMapper.selectList(queryWrapper);
            return Result.success("获取精选文物成功", collections);
        } catch (Exception e) {
            log.error("获取精选文物失败", e);
            return Result.error("获取精选文物失败");
        }
    }

    @Override
    public Result<Collection> addCollection(CollectionRequest request) {
        try {
            Collection collection = new Collection();
            BeanUtils.copyProperties(request, collection);
            
            // 为必需字段设置默认值
            if (collection.getSize() == null || collection.getSize().trim().isEmpty()) {
                collection.setSize("未知尺寸");
            }
            
            collection.setCreatedAt(LocalDateTime.now());
            collection.setUpdatedAt(LocalDateTime.now());
            
            int result = collectionMapper.insert(collection);
            if (result > 0) {
                return Result.success("新增文物成功", collection);
            } else {
                return Result.error("新增文物失败");
            }
        } catch (Exception e) {
            log.error("新增文物失败", e);
            return Result.error("新增文物失败");
        }
    }

    @Override
    public Result<Collection> updateCollection(Long id, CollectionRequest request) {
        try {
            Collection existingCollection = collectionMapper.selectById(id);
            if (existingCollection == null) {
                return Result.error("文物不存在");
            }
            
            BeanUtils.copyProperties(request, existingCollection);
            existingCollection.setUpdatedAt(LocalDateTime.now());
            
            int result = collectionMapper.updateById(existingCollection);
            if (result > 0) {
                return Result.success("更新文物成功", existingCollection);
            } else {
                return Result.error("更新文物失败");
            }
        } catch (Exception e) {
            log.error("更新文物失败", e);
            return Result.error("更新文物失败");
        }
    }

    @Override
    public Result<Void> deleteCollection(Long id) {
        try {
            Collection existingCollection = collectionMapper.selectById(id);
            if (existingCollection == null) {
                return Result.error("文物不存在");
            }
            
            int result = collectionMapper.deleteById(id);
            if (result > 0) {
                return Result.success("删除文物成功", null);
            } else {
                return Result.error("删除文物失败");
            }
        } catch (Exception e) {
            log.error("删除文物失败", e);
            return Result.error("删除文物失败");
        }
    }
} 