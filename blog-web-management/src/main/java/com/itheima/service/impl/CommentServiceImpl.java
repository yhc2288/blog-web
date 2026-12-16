package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.CommentMapper;
import com.itheima.pojo.Comment;
import com.itheima.pojo.CommentQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.service.CommentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentMapper commentMapper;

    /**
     * 管理端分页查询
     */
    @Override
    public PageResult<Comment> page(CommentQueryParam commentQueryParam) {
        PageHelper.startPage(commentQueryParam.getPage(), commentQueryParam.getPageSize());
        List<Comment> commentList = commentMapper.list(commentQueryParam);
        Page<Comment> p = (Page<Comment>) commentList;
        return new PageResult<>(p.getTotal(), p.getResult());
    }

    /**
     * 游客端：已通过审核的评论
     */
    @Override
    public List<Comment> listByArticleId(Integer articleId) {
        return commentMapper.listApprovedByArticleId(articleId);
    }

    /**
     * 发表评论：默认待审核（status = 0）
     */
    @Override
    public void add(Comment comment) {
        comment.setStatus(0);
        comment.setCreateTime(LocalDateTime.now());
        commentMapper.insert(comment);
    }

    /**
     * 审核评论：更新状态（1 通过 / 2 拒绝）
     */
    @Override
    public void audit(Comment comment) {
        commentMapper.updateStatus(comment);
    }

    /**
     * 删除评论
     */
    @Override
    public void deleteById(Integer id) {
        commentMapper.deleteById(id);
    }

    @Override
    public List<Comment> listForShow() {
        List<Comment> commentList = commentMapper.listForShow();
        return commentList;
    }




}
