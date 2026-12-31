package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.exception.BusinessException;
import com.itheima.mapper.ArticleMapper;
import com.itheima.mapper.SeriesMapper;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Series;
import com.itheima.pojo.SeriesQueryParam;
import com.itheima.service.SeriesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SeriesServiceImpl implements SeriesService {

    @Autowired
    private SeriesMapper seriesMapper;
    @Autowired
    private ArticleMapper articleMapper;

    /**
     * 管理端分页查询（含草稿）
     */
    @Override
    public PageResult<Series> page(SeriesQueryParam seriesQueryParam) {
        PageHelper.startPage(seriesQueryParam.getPage(), seriesQueryParam.getPageSize());
        List<Series> seriesList = seriesMapper.list(seriesQueryParam);
        Page<Series> p = (Page<Series>) seriesList;
        return new PageResult<>(p.getTotal(), p.getResult());
    }

    /**
     * 游客端合集列表（可按分类筛选）
     */
    @Override
    public List<Series> listPublished(Integer categoryId) {
        return seriesMapper.listPublished(categoryId);
    }

    /**
     * 游客端合集详情：合集中只回显已发布文章，按章节顺序排列
     */
    @Override
    public Series getDetailWithArticles(Integer id) {
        Series series = seriesMapper.getById(id);
        if (series != null) {
            series.setArticles(articleMapper.listPublishedBySeries(id));
        }
        return series;
    }

    @Override
    public Series getById(Integer id) {
        return seriesMapper.getById(id);
    }

    @Override
    public void add(Series series) {
        series.setCreateTime(LocalDateTime.now());
        series.setUpdateTime(LocalDateTime.now());
        if (series.getSortOrder() == null) {
            series.setSortOrder(0);
        }
        seriesMapper.insert(series);
    }

    @Override
    public void update(Series series) {
        series.setUpdateTime(LocalDateTime.now());
        seriesMapper.update(series);
    }

    @Override
    public void deleteById(Integer id) {
        // 删除前先统计该合集下是否还有文章，避免文章失去连载归属后无法察觉
        Integer count = seriesMapper.countArticles(id);
        if (count != null && count >= 1) {
            throw new BusinessException("该合集下还有文章，不能直接删除！");
        }
        seriesMapper.deleteById(id);
    }
}
