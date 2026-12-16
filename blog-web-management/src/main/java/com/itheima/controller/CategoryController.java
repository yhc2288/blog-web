package com.itheima.controller;

import com.itheima.anno.Log;
import com.itheima.pojo.Category;
import com.itheima.pojo.Result;
import com.itheima.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/categories")
@RestController
@Tag(name = "分类", description = "分类管理（游客端可查，管理端增删改）")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    /**
     * 查询全部分类（游客端可见）
     */
    @Operation(summary = "查询全部分类", description = "游客端，返回所有分类列表")
    @GetMapping
    public Result list() {
        log.info("查询全部分类数据");
        List<Category> categoryList = categoryService.findAll();
        return Result.success(categoryList);
    }

    /**
     * 根据 id 删除分类（管理端）
     */
    @Log
    @Operation(summary = "删除分类", description = "管理端；若分类下还有文章则不允许删除，需先移除文章")
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable("id") Integer id) {
        log.info("删除分类 id：{}", id);
        categoryService.deleteById(id);
        return Result.success();
    }

    /**
     * 新增分类（管理端）
     */
    @Log
    @Operation(summary = "新增分类", description = "管理端")
    @PostMapping
    public Result add(@RequestBody Category category) {
        log.info("新增分类：{}", category);
        categoryService.add(category);
        return Result.success();
    }

    /**
     * 根据 id 查询分类
     */
    @Operation(summary = "根据 ID 查询分类", description = "编辑回显用")
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable("id") Integer id) {
        Category category = categoryService.getById(id);
        log.info("根据 id 查询分类：{}", category);
        return Result.success(category);
    }

    /**
     * 修改分类（管理端）
     */
    @Log
    @Operation(summary = "修改分类", description = "管理端")
    @PutMapping
    public Result update(@RequestBody Category category) {
        log.info("修改分类：{}", category);
        categoryService.update(category);
        return Result.success();
    }
}
