package com.itheima.controller;

import com.itheima.anno.Log;
import com.itheima.pojo.Result;
import com.itheima.pojo.Tag;
import com.itheima.service.TagService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 标签接口
 * 游客端：GET /tags   无需登录
 * 管理端：/admin/tags  需要登录
 */
@Slf4j
@RestController
@io.swagger.v3.oas.annotations.tags.Tag(name = "标签", description = "标签管理（游客端只读，管理端 CRUD）")
public class TagController {

    @Autowired
    private TagService tagService;

    /**
     * 查询全部标签（游客端）
     */
    @Operation(summary = "查询全部标签", description = "游客端，返回所有标签列表，无需登录")
    @GetMapping("/tags")
    public Result list() {
        List<Tag> tagList = tagService.findAll();
        return Result.success(tagList);
    }

    /**
     * 新增标签（管理端）
     */
    @Log
    @Operation(summary = "新增标签", description = "管理端，需登录")
    @PostMapping("/admin/tags")
    public Result add(@RequestBody Tag tag) {
        log.info("新增标签：{}", tag.getName());
        tagService.add(tag);
        return Result.success();
    }

    /**
     * 修改标签（管理端）
     */
    @Log
    @Operation(summary = "修改标签", description = "管理端，需登录")
    @PutMapping("/admin/tags")
    public Result update(@RequestBody Tag tag) {
        log.info("修改标签：{}", tag.getId());
        tagService.update(tag);
        return Result.success();
    }

    /**
     * 删除标签（管理端）
     */
    @Log
    @Operation(summary = "删除标签", description = "管理端，需登录")
    @DeleteMapping("/admin/tags/{id}")
    public Result delete(@PathVariable Integer id) {
        log.info("删除标签：{}", id);
        tagService.deleteById(id);
        return Result.success();
    }
}
