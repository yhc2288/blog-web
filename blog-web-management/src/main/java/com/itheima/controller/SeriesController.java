package com.itheima.controller;

import com.itheima.anno.Log;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.pojo.Series;
import com.itheima.pojo.SeriesQueryParam;
import com.itheima.service.SeriesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 合集（系列）接口
 * 游客端：/series/**        无需登录
 * 管理端：/admin/series/**   需要登录
 */
@Slf4j
@RestController
@Tag(name = "合集", description = "合集（系列）管理（游客端浏览 + 管理端 CRUD）")
public class SeriesController {

    @Autowired
    private SeriesService seriesService;

    // ==================== 游客端 ====================

    /**
     * 合集列表（可按分类筛选），管理端下拉选择也复用此接口
     */
    @Operation(summary = "查询合集列表", description = "游客端；可选 categoryId 按分类筛选，返回合集及已发布文章数")
    @GetMapping("/series")
    public Result list(@RequestParam(required = false) Integer categoryId) {
        log.info("查询合集列表：categoryId={}", categoryId);
        List<Series> seriesList = seriesService.listPublished(categoryId);
        return Result.success(seriesList);
    }

    /**
     * 合集详情，含按章节顺序排列的已发布文章
     */
    @Operation(summary = "合集详情", description = "游客端；返回合集信息与合集下按连载顺序排列的已发布文章")
    @GetMapping("/series/{id}")
    public Result detail(@PathVariable Integer id) {
        log.info("查询合集详情：{}", id);
        Series series = seriesService.getDetailWithArticles(id);
        if (series == null) {
            return Result.error("合集不存在");
        }
        return Result.success(series);
    }

    // ==================== 管理端 ====================

    /**
     * 后台合集分页查询
     */
    @Operation(summary = "后台合集分页查询", description = "管理端，支持 keyword（名称模糊）、categoryId 筛选")
    @GetMapping("/admin/series")
    public Result page(SeriesQueryParam seriesQueryParam) {
        log.info("后台合集分页查询：{}", seriesQueryParam);
        PageResult<Series> pageResult = seriesService.page(seriesQueryParam);
        return Result.success(pageResult);
    }

    /**
     * 后台合集详情（编辑回显）
     */
    @Operation(summary = "后台合集详情（编辑回显）", description = "管理端，返回合集完整信息")
    @GetMapping("/admin/series/{id}")
    public Result getById(@PathVariable Integer id) {
        log.info("后台查询合集 id：{}", id);
        return Result.success(seriesService.getById(id));
    }

    /**
     * 新增合集
     */
    @Log
    @Operation(summary = "新增合集", description = "管理端；需传入 name，可选 description、coverImage、categoryId、sortOrder")
    @PostMapping("/admin/series")
    public Result save(@RequestBody Series series) {
        log.info("新增合集：{}", series.getName());
        seriesService.add(series);
        return Result.success();
    }

    /**
     * 修改合集（也用于列表页调整排序，只传 id + sortOrder 即可）
     */
    @Log
    @Operation(summary = "修改合集", description = "管理端；按 id 更新合集信息，只传 id + sortOrder 时即调整排序")
    @PutMapping("/admin/series")
    public Result update(@RequestBody Series series) {
        log.info("修改合集：{}", series.getId());
        seriesService.update(series);
        return Result.success();
    }

    /**
     * 根据 id 删除合集
     */
    @Log
    @Operation(summary = "删除合集", description = "管理端；若合集下还有文章则不允许删除，需先移出文章")
    @DeleteMapping("/admin/series/{id}")
    public Result delete(@PathVariable Integer id) {
        log.info("删除合集 id：{}", id);
        seriesService.deleteById(id);
        return Result.success();
    }
}
