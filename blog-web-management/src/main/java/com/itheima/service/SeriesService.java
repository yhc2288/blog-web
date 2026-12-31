package com.itheima.service;

import com.itheima.pojo.PageResult;
import com.itheima.pojo.Series;
import com.itheima.pojo.SeriesQueryParam;

import java.util.List;

public interface SeriesService {

    /*管理端：合集分页查询*/
    PageResult<Series> page(SeriesQueryParam seriesQueryParam);

    /*游客端：合集列表（可按分类筛选）*/
    List<Series> listPublished(Integer categoryId);

    /*游客端：合集详情，含按章节顺序排列的已发布文章*/
    Series getDetailWithArticles(Integer id);

    /*管理端：根据 id 查询合集（编辑回显）*/
    Series getById(Integer id);

    /*新增合集*/
    void add(Series series);

    /*修改合集*/
    void update(Series series);

    /*根据 id 删除合集*/
    void deleteById(Integer id);
}
