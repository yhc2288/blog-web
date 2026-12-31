package com.itheima.mapper;

import com.itheima.pojo.Series;
import com.itheima.pojo.SeriesQueryParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 合集 Mapper
 */
@Mapper
public interface SeriesMapper {

    /**
     * 管理端分页查询（含文章数量）
     */
    List<Series> list(SeriesQueryParam seriesQueryParam);

    /**
     * 游客端合集列表：按分类筛选（可空），附已发布文章数
     */
    List<Series> listPublished(Integer categoryId);

    /**
     * 根据 id 查询合集（游客端 / 管理端共用，附已发布文章数）
     */
    Series getById(Integer id);

    /**
     * 新增合集，回填自增主键
     */
    void insert(Series series);

    /**
     * 修改合集
     */
    void update(Series series);

    /**
     * 根据 id 删除合集
     */
    void deleteById(Integer id);

    /**
     * 统计合集下的文章数量（含草稿）
     */
    Integer countArticles(Integer seriesId);
}
