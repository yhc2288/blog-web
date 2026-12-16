package com.itheima.mapper;

import com.itheima.pojo.Comment;
import com.itheima.pojo.CommentQueryParam;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 评论 Mapper
 */
@Mapper
public interface CommentMapper {

    /**
     * 管理端分页查询（关联文章标题回显）
     */
    List<Comment> list(CommentQueryParam commentQueryParam);

    /**
     * 游客端：查询某篇文章下已通过审核的评论
     */
    List<Comment> listApprovedByArticleId(@Param("articleId") Integer articleId);

    /**
     * 新增评论
     */
    void insert(Comment comment);

    /**
     * 审核评论（更新状态）
     */
    void updateStatus(Comment comment);

    /**
     * 根据 id 删除评论
     */
    void deleteById(Integer id);

    List<Comment> listForShow();
}
