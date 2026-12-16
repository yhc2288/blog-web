package com.itheima.controller;

import com.itheima.pojo.Comment;
import com.itheima.pojo.CommentQueryParam;
import com.itheima.pojo.Result;
import com.itheima.service.CommentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/comments")
@Tag(name = "评论", description = "评论管理（游客可提交/查已通过评论，管理端审核/删除/查看全部）")
public class CommentController {
    @Autowired
    private CommentService commentService;

    @Operation(summary = "查询文章已通过评论", description = "游客端，按文章 ID 返回审核通过的评论列表")
    @GetMapping("/list")
    public Result listByArticleId(@RequestParam Integer articleId) {
        log.info("获取评论列表");
        return Result.success(commentService.listByArticleId(articleId));
    }

    @Operation(summary = "分页查询全部评论", description = "管理端，可按文章、状态、时间筛选，返回所有评论（含待审核）")
    @GetMapping("/listAll")
    public Result page(CommentQueryParam commentQueryParam) {
        log.info("获取所有评论");
        return Result.success(commentService.page(commentQueryParam));
    }

    @Operation(summary = "提交评论", description = "游客端，提交后默认待审核，需管理员审核通过后才可见")
    @PostMapping("/add")
    public Result add(@RequestBody Comment comment) {
        log.info("添加评论：{}", comment);
        commentService.add(comment);
        return Result.success();
    }

    @Operation(summary = "审核评论", description = "管理端，设置 status=1 通过 / status=0 驳回")
    @PutMapping("/audit")
    public Result audit(@RequestBody Comment comment) {
        log.info("审核评论：{}", comment);
        commentService.audit(comment);
        return Result.success();
    }

    @Operation(summary = "删除评论", description = "管理端")
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        log.info("删除评论：{}", id);
        commentService.deleteById(id);
        return Result.success();
    }

}
