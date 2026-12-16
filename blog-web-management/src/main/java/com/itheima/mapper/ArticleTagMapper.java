package com.itheima.mapper;

import com.itheima.pojo.ArticleTag;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 文章-标签 关联 Mapper
 */
@Mapper
public interface ArticleTagMapper {

    /**
     * 批量保存文章标签关联
     */
    void insertBatch(@Param("articleTagList") List<ArticleTag> articleTagList);

    /**
     * 根据文章 id 批量删除标签关联
     */
    void deleteByArticleIds(@Param("articleIds") List<Integer> articleIds);
}
