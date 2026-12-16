package com.itheima.pojo;

import lombok.Data;

/**
 * 评论分页/条件查询参数
 */
@Data
public class CommentQueryParam {
    private Integer page = 1;      // 页码
    private Integer pageSize = 10; // 每页条数
    private Integer articleId;     // 文章 ID
    private Integer status;        // 状态: 0 待审核, 1 已通过, 2 已拒绝
    private String nickname;       // 评论人昵称 (模糊匹配)
}
