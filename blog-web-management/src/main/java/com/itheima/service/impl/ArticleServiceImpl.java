package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.ArticleLikeMapper;
import com.itheima.mapper.ArticleTagMapper;
import com.itheima.mapper.ArticleMapper;
import com.itheima.pojo.ArchiveVO;
import com.itheima.pojo.Article;
import com.itheima.pojo.ArticleLike;
import com.itheima.pojo.ArticleQueryParam;
import com.itheima.pojo.ArticleTag;
import com.itheima.pojo.PageResult;
import com.itheima.service.ArticleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ArticleServiceImpl implements ArticleService {

    @Autowired
    private ArticleMapper articleMapper;
    @Autowired
    private ArticleTagMapper articleTagMapper;
    @Autowired
    private ArticleLikeMapper articleLikeMapper;

    /**
     * 管理端分页查询（含草稿）
     */
    @Override
    public PageResult<Article> page(ArticleQueryParam articleQueryParam) {
        PageHelper.startPage(articleQueryParam.getPage(), articleQueryParam.getPageSize());
        List<Article> articleList = articleMapper.list(articleQueryParam);
        Page<Article> p = (Page<Article>) articleList;
        return new PageResult<>(p.getTotal(), p.getResult());
    }

    /**
     * 游客端分页查询（只查已发布）
     */
    @Override
    public PageResult<Article> pagePublished(ArticleQueryParam articleQueryParam) {
        PageHelper.startPage(articleQueryParam.getPage(), articleQueryParam.getPageSize());
        List<Article> articleList = articleMapper.listPublished(articleQueryParam);
        Page<Article> p = (Page<Article>) articleList;
        return new PageResult<>(p.getTotal(), p.getResult());
    }

    /**
     * 新增文章（事务：文章 + 标签关联）
     */
    @Transactional
    @Override
    public void save(Article article) {
        article.setCreateTime(LocalDateTime.now());
        article.setUpdateTime(LocalDateTime.now());
        articleMapper.insert(article);
        saveTags(article);
    }

    /**
     * 修改文章（事务：先删旧标签关联，再写新关联）
     */
    @Transactional
    @Override
    public void update(Article article) {
        article.setUpdateTime(LocalDateTime.now());
        articleMapper.update(article);
        articleTagMapper.deleteByArticleIds(List.of(article.getId()));
        saveTags(article);
    }

    /**
     * 批量删除文章（事务：级联删除标签关联）
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteByIds(List<Integer> ids) {
        articleTagMapper.deleteByArticleIds(ids);
        articleMapper.deleteByIds(ids);
    }

    /**
     * 管理端：根据 id 查询文章（含标签）
     */
    @Override
    public Article getById(Integer id) {
        return articleMapper.getById(id);
    }

    /**
     * 游客端：文章详情，浏览量 +1
     */
    @Override
    public Article getPublishedDetail(Integer id) {
        Article article = articleMapper.getPublishedById(id);
        if (article != null) {
            articleMapper.incrementViewCount(id);
        }
        return article;
    }

    /**
     * 把提交的标签 ID 组装成中间表行对象并批量保存
     */
    private void saveTags(Article article) {
        List<Integer> tagIds = article.getTagIds();
        if (!CollectionUtils.isEmpty(tagIds)) {
            List<ArticleTag> relList = tagIds.stream()
                    .map(tagId -> new ArticleTag(article.getId(), tagId))
                    .collect(Collectors.toList());
            articleTagMapper.insertBatch(relList);
        }
    }

    /**
     * 访客是否已点赞该文章
     */
    @Override
    public boolean isLiked(Integer articleId, String visitorIp) {
        return articleLikeMapper.existsLike(articleId, visitorIp);
    }

    /**
     * 点赞 / 取消点赞（toggle），事务确保记录与计数一致
     */
    @Transactional
    @Override
    public ToggleLikeResult toggleLike(Integer articleId, String visitorIp) {
        boolean alreadyLiked = articleLikeMapper.existsLike(articleId, visitorIp);
        if (alreadyLiked) {
            // 取消点赞：删记录 + like_count -1
            articleLikeMapper.deleteLike(articleId, visitorIp);
            articleMapper.decrementLikeCount(articleId);
        } else {
            // 点赞：加记录 + like_count +1
            articleLikeMapper.insertLike(new ArticleLike(articleId, visitorIp, LocalDateTime.now()));
            articleMapper.incrementLikeCount(articleId);
        }
        // 取最新计数返回
        Article a = articleMapper.getById(articleId);
        int count = (a != null && a.getLikeCount() != null) ? a.getLikeCount() : 0;
        return new ToggleLikeResult(count, !alreadyLiked);
    }

    /**
     * 已发布详情（浏览量+1）+ 附带访客是否已点赞
     */
    @Override
    public Article getPublishedDetailWithLike(Integer id, String visitorIp) {
        Article article = getPublishedDetail(id);
        if (article != null) {
            article.setLiked(isLiked(id, visitorIp));
        }
        return article;
    }

    @Override
    public List<ArchiveVO> archive() {
        return articleMapper.archive();
    }

    @Override
    public Article selectPrev(Integer currentId, Integer categoryId, LocalDateTime createTime) {
        return articleMapper.selectPrev(currentId, categoryId, createTime);
    }

    @Override
    public Article selectNext(Integer currentId, Integer categoryId, LocalDateTime createTime) {
        return articleMapper.selectNext(currentId, categoryId, createTime);
    }

    @Override
    public List<Article> selectRelated(Integer currentId, Integer categoryId, int limit) {
        return articleMapper.selectRelated(currentId, categoryId, limit);
    }
}
