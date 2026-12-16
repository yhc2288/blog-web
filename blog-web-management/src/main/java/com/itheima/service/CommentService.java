package com.itheima.service;

import com.itheima.pojo.Comment;
import com.itheima.pojo.CommentQueryParam;
import com.itheima.pojo.PageResult;

import java.util.List;

public interface CommentService {

    /**
     * 管理端分页查询评论
     */
    PageResult<Comment> page(CommentQueryParam commentQueryParam);

    /**
     * 游客端：查询某篇文章下已通过审核的评论
     */
    List<Comment> listByArticleId(Integer articleId);

    /**
     * 游客发表评论（入库为待审核）
     */
    void add(Comment comment);

    /**
     * 审核评论（通过 / 拒绝）
     */
    void audit(Comment comment);

    /**
     * 根据 id 删除评论
     */
    void deleteById(Integer id);


    List<Comment> listForShow();
}
