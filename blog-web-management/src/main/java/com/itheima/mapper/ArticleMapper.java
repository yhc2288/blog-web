package com.itheima.mapper;

import com.itheima.pojo.Article;
import com.itheima.pojo.ArticleQueryParam;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 文章 Mapper
 */
@Mapper
public interface ArticleMapper {

    /**
     * 管理端分页查询（含草稿）
     */
    List<Article> list(ArticleQueryParam articleQueryParam);

    /**
     * 游客端分页查询（只查已发布）
     */
    List<Article> listPublished(ArticleQueryParam articleQueryParam);

    /**
     * 新增文章，回填自增主键
     */
    @Options(useGeneratedKeys = true, keyProperty = "id")
    @Insert("insert into article(title, summary, cover_image, content, category_id, series_id, chapter_order, status, view_count, like_count, create_time, update_time) " +
            "values(#{title}, #{summary}, #{coverImage}, #{content}, #{categoryId}, #{seriesId}, #{chapterOrder}, #{status}, 0, 0, #{createTime}, #{updateTime})")
    void insert(Article article);

    /**
     * 修改文章
     */
    void update(Article article);

    /**
     * 批量删除文章
     */
    void deleteByIds(@Param("ids") List<Integer> ids);

    /**
     * 管理端：根据 id 查询文章（含标签）
     */
    Article getById(Integer id);

    /**
     * 游客端：根据 id 查询已发布文章（含标签）
     */
    Article getPublishedById(Integer id);

    /**
     * 浏览量 +1
     */
    void incrementViewCount(Integer id);

    /**
     * 点赞数 +1
     */
    int incrementLikeCount(Integer id);

    /**
     * 点赞数 -1（最低保持 0）
     */
    int decrementLikeCount(Integer id);

    /**
     * 归档统计：按年-月分组统计已发布文章数（供归档侧边栏用）
     */
    List<com.itheima.pojo.ArchiveVO> archive();

    /**
     * 上一篇（已发布、同分类、create_time < 当前文章，取最新一篇）
     */
    Article selectPrev(@Param("id") Integer id, @Param("categoryId") Integer categoryId, @Param("createTime") java.time.LocalDateTime createTime);

    /**
     * 下一篇（已发布、同分类、create_time > 当前文章，取最早一篇）
     */
    Article selectNext(@Param("id") Integer id, @Param("categoryId") Integer categoryId, @Param("createTime") java.time.LocalDateTime createTime);

    /**
     * 相关文章：同分类 + 排除自身（limit 5，按 create_time desc）
     */
    List<Article> selectRelated(@Param("id") Integer id, @Param("categoryId") Integer categoryId, @Param("limit") int limit);

    /**
     * 合集详情：合集下的已发布文章，按章节顺序（chapter_order）排列
     */
    List<Article> listPublishedBySeries(Integer seriesId);
}
