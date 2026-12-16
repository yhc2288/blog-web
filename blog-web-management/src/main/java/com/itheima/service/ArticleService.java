package com.itheima.service;

import com.itheima.pojo.ArchiveVO;
import com.itheima.pojo.Article;
import com.itheima.pojo.ArticleQueryParam;
import com.itheima.pojo.PageResult;

import java.util.List;

public interface ArticleService {

    /**
     * 管理端分页查询（含草稿）
     */
    PageResult<Article> page(ArticleQueryParam articleQueryParam);

    /**
     * 游客端分页查询（只查已发布）
     */
    PageResult<Article> pagePublished(ArticleQueryParam articleQueryParam);

    /**
     * 新增文章（同时保存标签关联）
     */
    void save(Article article);

    /**
     * 修改文章（同步更新标签关联）
     */
    void update(Article article);

    /**
     * 批量删除文章（级联删除标签关联）
     */
    void deleteByIds(List<Integer> ids);

    /**
     * 管理端：根据 id 查询文章（含标签）
     */
    Article getById(Integer id);

    /**
     * 游客端：文章详情，浏览量 +1（只查已发布）
     */
    Article getPublishedDetail(Integer id);

    /**
     * 访客是否已点赞该文章
     */
    boolean isLiked(Integer articleId, String visitorIp);

    /**
     * 点赞 / 取消点赞（toggle），返回操作后的点赞数和当前是否已点赞
     */
    ToggleLikeResult toggleLike(Integer articleId, String visitorIp);

    /**
     * 查询已发布详情 + 附带访客是否已点赞
     */
    Article getPublishedDetailWithLike(Integer id, String visitorIp);

    /**
     * 归档：按年-月分组统计已发布文章数（供归档侧边栏用）
     */
    List<ArchiveVO> archive();

    /**
     * 上一篇 / 下一篇 / 相关文章
     */
    Article selectPrev(Integer currentId, Integer categoryId, java.time.LocalDateTime createTime);
    Article selectNext(Integer currentId, Integer categoryId, java.time.LocalDateTime createTime);
    List<Article> selectRelated(Integer currentId, Integer categoryId, int limit);

    /**
     * 点赞接口返回 DTO（计数 + 是否点赞）
     */
    class ToggleLikeResult {
        public final int likeCount;
        public final boolean liked;
        public ToggleLikeResult(int likeCount, boolean liked) {
            this.likeCount = likeCount;
            this.liked = liked;
        }
    }
}
