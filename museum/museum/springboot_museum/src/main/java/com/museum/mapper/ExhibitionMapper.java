package com.museum.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.museum.entity.Exhibition;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ExhibitionMapper extends BaseMapper<Exhibition> {

    /**
     * 分页查询展览列表
     */
    IPage<Exhibition> selectExhibitionPage(Page<Exhibition> page, 
                                         @Param("isActive") Boolean isActive);

    /**
     * 获取活跃的展览
     */
    @Select("SELECT * FROM exhibitions WHERE is_active = 1 ORDER BY start_date DESC")
    List<Exhibition> selectActiveExhibitions();

    /**
     * 获取常设展览
     */
    @Select("SELECT * FROM exhibitions WHERE period = '常设展览' ORDER BY id")
    List<Exhibition> selectPermanentExhibitions();

    /**
     * 获取临时展览
     */
    @Select("SELECT * FROM exhibitions WHERE period = '临时展览' ORDER BY start_date DESC")
    List<Exhibition> selectTemporaryExhibitions();

    /**
     * 搜索展览
     */
    List<Exhibition> searchExhibitions(@Param("keyword") String keyword);
} 