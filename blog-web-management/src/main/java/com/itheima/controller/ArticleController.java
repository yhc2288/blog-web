package com.itheima.controller;

import com.itheima.anno.Log;
import com.itheima.pojo.ArchiveVO;
import com.itheima.pojo.Article;
import com.itheima.pojo.ArticleQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.service.ArticleService;
import com.itheima.utils.IpUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 文章接口
 * 游客端：/articles/**        无需登录
 * 管理端：/admin/articles/**   需要登录
 */
@Slf4j
@RestController
@Tag(name = "文章", description = "文章管理（游客端浏览 + 管理端 CRUD）")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    // ==================== 游客端 ====================

    /**
     * 已发布文章分页列表
     */
    @Operation(summary = "分页查询已发布文章", description = "游客端；支持 keyword 全文搜索（title+content）、categoryId、tagId、时间范围筛选")
    @GetMapping("/articles")
    public Result pagePublished(ArticleQueryParam articleQueryParam) {
        log.info("游客端文章分页查询：{}", articleQueryParam);
        PageResult<Article> pageResult = articleService.pagePublished(articleQueryParam);
        return Result.success(pageResult);
    }

    /**
     * 文章详情（浏览量 +1，附带当前访客点赞状态）
     */
    @Operation(summary = "文章详情", description = "浏览量自动 +1，返回当前访客是否已点赞（liked 字段）")
    @GetMapping("/articles/{id}")
    public Result detail(@PathVariable Integer id, HttpServletRequest request) {
        String visitorIp = IpUtil.getClientIp(request);
        log.info("查询文章详情：{}, visitorIp={}", id, visitorIp);
        Article article = articleService.getPublishedDetailWithLike(id, visitorIp);
        if (article == null) {
            return Result.error("文章不存在或未发布");
        }
        return Result.success(article);
    }

    /**
     * 点赞 / 取消点赞（toggle），返回最新点赞数和当前是否已点赞
     */
    @Operation(summary = "点赞 / 取消点赞（toggle）", description = "游客端；同一 IP 对同一篇文章只能赞一次，再点即取消")
    @PostMapping("/articles/{id}/like")
    public Result toggleLike(@PathVariable Integer id, HttpServletRequest request) {
        String visitorIp = IpUtil.getClientIp(request);
        log.info("文章点赞 toggle：articleId={}, visitorIp={}", id, visitorIp);
        ArticleService.ToggleLikeResult r = articleService.toggleLike(id, visitorIp);
        Map<String, Object> data = new HashMap<>();
        data.put("likeCount", r.likeCount);
        data.put("liked", r.liked);
        return Result.success(data);
    }

    /**
     * 查询当前访客对该文章的点赞状态
     */
    @Operation(summary = "查询当前访客点赞状态", description = "游客端，返回当前访客对指定文章是否已点赞")
    @GetMapping("/articles/{id}/like-status")
    public Result likeStatus(@PathVariable Integer id, HttpServletRequest request) {
        String visitorIp = IpUtil.getClientIp(request);
        boolean liked = articleService.isLiked(id, visitorIp);
        Map<String, Object> data = new HashMap<>();
        data.put("liked", liked);
        return Result.success(data);
    }

    /**
     * 归档统计（按年-月分组的已发布文章数，供归档侧边栏渲染）
     */
    @Operation(summary = "归档统计", description = "游客端，按年-月分组返回已发布文章数，供归档侧边栏渲染")
    @GetMapping("/articles/archive")
    public Result archive() {
        log.info("归档统计查询");
        List<ArchiveVO> list = articleService.archive();
        return Result.success(list);
    }

    /**
     * 上一篇 / 下一篇 / 相关文章（详情页底部导航）
     */
    @Operation(summary = "上一篇 / 下一篇 / 相关文章", description = "游客端；上/下一篇基于同分类 + create_time 比较，相关文章为同分类其他文章（limit 5）")
    @GetMapping("/articles/{id}/navigation")
    public Result navigation(@PathVariable Integer id) {
        log.info("文章导航查询：id={}", id);
        Article current = articleService.getPublishedDetail(id);
        if (current == null) {
            return Result.error("文章不存在或未发布");
        }
        Map<String, Object> data = new HashMap<>();
        data.put("prev", articleService.selectPrev(id, current.getCategoryId(), current.getCreateTime()));
        data.put("next", articleService.selectNext(id, current.getCategoryId(), current.getCreateTime()));
        data.put("related", articleService.selectRelated(id, current.getCategoryId(), 5));
        return Result.success(data);
    }

    // ==================== 管理端 ====================

    /**
     * 后台文章分页（含草稿）
     */
    @Log
    @Operation(summary = "后台文章分页查询", description = "管理端，可查草稿和已发布，支持 keyword/categoryId/tagId/status/时间范围筛选")
    @GetMapping("/admin/articles")
    public Result page(ArticleQueryParam articleQueryParam) {
        log.info("后台文章分页查询：{}", articleQueryParam);
        PageResult<Article> pageResult = articleService.page(articleQueryParam);
        return Result.success(pageResult);
    }

    /**
     * 后台文章详情（编辑回显，含标签）
     */
    @Operation(summary = "后台文章详情（编辑回显）", description = "管理端，返回文章完整信息，包含关联的标签列表")
    @GetMapping("/admin/articles/{id}")
    public Result getById(@PathVariable Integer id) {
        log.info("后台查询文章 id：{}", id);
        Article article = articleService.getById(id);
        return Result.success(article);
    }

    /**
     * 新增文章
     */
    @Log
    @Operation(summary = "新增文章", description = "管理端；需同时传入 title、content、categoryId，可选 tags（标签 ID 列表）")
    @PostMapping("/admin/articles")
    public Result save(@RequestBody Article article) {
        log.info("新增文章：{}", article.getTitle());
        articleService.save(article);
        return Result.success();
    }

    /**
     * 修改文章
     */
    @Log
    @Operation(summary = "修改文章", description = "管理端；按 id 更新文章内容、分类、标签等")
    @PutMapping("/admin/articles")
    public Result update(@RequestBody Article article) {
        log.info("修改文章：{}", article.getId());
        articleService.update(article);
        return Result.success();
    }

    /**
     * 批量删除文章
     */
    @Log
    @Operation(summary = "批量删除文章", description = "管理端；传入文章 ID 列表，一次删除多篇")
    @DeleteMapping("/admin/articles")
    public Result delete(@RequestParam List<Integer> ids) {
        log.info("删除文章：{}", ids);
        articleService.deleteByIds(ids);
        return Result.success();
    }
}
